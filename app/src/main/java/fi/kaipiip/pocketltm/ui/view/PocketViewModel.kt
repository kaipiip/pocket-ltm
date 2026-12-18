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
package fi.kaipiip.pocketltm.ui.view

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import fi.kaipiip.pocketltm.database.PocketDatabase
import fi.kaipiip.pocketltm.database.PocketRepository
import fi.kaipiip.pocketltm.model.ListItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/**
 * ViewModel for Android application.
 * Call's PocketRepository's functions to access database.
 * */
class PocketViewModel(
    application: Application
): AndroidViewModel(application)
{
    private val repository: PocketRepository
    val allItems : Flow<List<ListItem>>

    init {
        val dao = PocketDatabase.getDatabase(application).getShoppingListDao()
        repository = PocketRepository(dao)
        allItems = repository.allItems
    }

    fun upsertItem(item: ListItem) = viewModelScope.launch(Dispatchers.IO){
        repository.upsertItem(item)
    }

    fun deleteItem(item: ListItem) = viewModelScope.launch(Dispatchers.IO){
        repository.deleteItem(item)
    }

    fun updateItem(item: ListItem) = viewModelScope.launch(Dispatchers.IO){
        repository.updateItem(item)
    }
}