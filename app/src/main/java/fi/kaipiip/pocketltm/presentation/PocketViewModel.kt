// MIT License
//
// Copyright (c) 2026 Kaisa Reini
//
// Permission is hereby granted, free of charge, to any person obtaining a copy
// of this software and associated documentation files (the "Software"), to deal
// in the Software without restriction, including without limitation the rights
// to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
// copies of the Software, and to permit persons to whom the Software is
// furnished to do so, subject to the following conditions:
//
// The above copyright notice and this permission notice shall be included in all
// copies or substantial portions of the Software.
//
// THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
// IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
// FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
// AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
// LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
// OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
// SOFTWARE.
package fi.kaipiip.pocketltm.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fi.kaipiip.pocketltm.data.repository.PocketListItemRepository
import fi.kaipiip.pocketltm.model.*
import fi.kaipiip.pocketltm.model.item.ItemEvent
import fi.kaipiip.pocketltm.model.item.ItemState
import fi.kaipiip.pocketltm.model.item.ListItem
import fi.kaipiip.pocketltm.model.validation.ValidateTitle
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * ViewModel for Android application.
 * Calls repository functions to access database.
 * @param repository PocketListItemRepository which is used to call Dao functions
 * */
@OptIn(ExperimentalCoroutinesApi::class)
class PocketViewModel(
    private val repository: PocketListItemRepository,
    private val validateTitle: ValidateTitle = ValidateTitle()
): ViewModel()
{
    // Initializing state
    private val _sortType = MutableStateFlow(SortType.ID)
    private val _items = _sortType
        .flatMapLatest { sortType ->
            when(sortType) {
                SortType.ID -> repository.getListItems()
                SortType.TITLE -> repository.getListItemsSortedByTitle()
                SortType.COMPLETION -> repository.getListItemsSortedByCompletion()
            }
        }
        .stateIn(viewModelScope,
            SharingStarted.WhileSubscribed(),
            emptyList()
        )

    private val _state = MutableStateFlow(ItemState())
    val state = combine(_state, _sortType, _items) {state, sortType, items ->
        state.copy(
            items = items,
            sortType = sortType
        )
    }.stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        ItemState()
    )

    // Event handlers
    fun onEvent(event: ItemEvent){
        when(event) {
            ItemEvent.SaveItem -> {
                validateTitle()
                if(state.value.titleError != null){
                    // Reset text field and don't execute SaveItem -event further
                    _state.update { it.copy(
                        title = ""
                    ) }
                    return
                }

                val title = state.value.title.trim()
                val completion = state.value.completion

                val item = ListItem(
                    title = title,
                    completion = completion
                )
                viewModelScope.launch {
                    repository.upsertListItem(item)
                }
                validateTitle() // reset error message
                _state.update { it.copy(
                    title = "",
                    completion = false
                ) }
            }
            is ItemEvent.DeleteItem -> {
                viewModelScope.launch {
                    repository.deleteListItem(event.item)
                }
            }
            is ItemEvent.SetTitle -> {
                _state.update { it.copy(
                    title = event.title
                )}
            }
            is ItemEvent.SetCompletion -> {
                _state.update { it.copy(
                    completion = event.completion
                )}
            }
            is ItemEvent.UpdateCompletion -> {
                viewModelScope.launch {
                    repository.updateListItemCompletion(
                        id = event.item.id,
                        completion = event.completion
                    )
                }
            }
            is ItemEvent.SortItems -> {
                _sortType.value = event.sortType
            }
            is ItemEvent.DeleteAllItems -> {
                viewModelScope.launch {
                    repository.deleteAllListItems()
                }
            }
        }
    }

    private fun validateTitle(){
        val titleResult = validateTitle.execute(state.value.title)
        _state.update {
            it.copy(titleError = titleResult.errorMessage)
        }
    }
}