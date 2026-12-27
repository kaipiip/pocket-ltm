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
package fi.kaipiip.pocketltm.model

import fi.kaipiip.pocketltm.data.repository.FakeItemRepository
import fi.kaipiip.pocketltm.model.item.ItemEvent
import fi.kaipiip.pocketltm.model.item.ItemState
import fi.kaipiip.pocketltm.model.item.ListItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FakeItemStateFlow(
    private val repository: FakeItemRepository
) {
    private val _state = MutableStateFlow(ItemState())
    private val state: StateFlow<ItemState> = _state.asStateFlow()

    fun setStateForTitle(newTitle: String){
        _state.update { it.copy(
            title = newTitle
        ) }
    }
    fun setStateForCompletion(newCompletion: Boolean){
        _state.update { it.copy(
            completion = newCompletion
        ) }
    }
    fun setStateForSortType(newSortType: SortType){
        _state.update { it.copy(
            sortType = newSortType
        ) }
    }
    fun setStateForTitleAndCompletion(newTitle: String, newCompletion: Boolean){
        _state.update { it.copy(
            title = newTitle,
            completion = newCompletion
        ) }
    }

    fun getCurrentState(): ItemState
    {
        return state.value
    }

    suspend fun onStateEvent(
        onEvent: ItemEvent,
        id: Int = 0
    ){
        when(onEvent) {
            ItemEvent.SaveItem -> {
                val title = state.value.title.trim()
                val completion = state.value.completion

                if(title.isBlank()){
                    return
                }
                val item = ListItem(
                    title = title,
                    completion = completion,
                    id = id
                )

                repository.upsertListItem(item)

                _state.update { it.copy(
                    title = "",
                    completion = false
                ) }
            }
            is ItemEvent.DeleteItem -> {
                repository.deleteListItem(onEvent.item)
            }
            is ItemEvent.SetTitle -> {
                _state.update { it.copy(
                    title = onEvent.title
                )}
            }
            is ItemEvent.SetCompletion -> {
                _state.update { it.copy(
                    completion = onEvent.completion
                )}
            }
            is ItemEvent.UpdateCompletion -> {
                repository.updateListItemCompletion(
                    id = onEvent.item.id,
                    completion = onEvent.completion
                )
            }
            is ItemEvent.SortItems -> {
                repository.sortItems(onEvent.sortType)
            }
            is ItemEvent.DeleteAllItems -> {
                repository.deleteAllListItems()
            }
        }
    }
}