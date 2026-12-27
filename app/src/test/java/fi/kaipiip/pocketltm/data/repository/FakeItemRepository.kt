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
package fi.kaipiip.pocketltm.data.repository

import fi.kaipiip.pocketltm.model.SortType
import fi.kaipiip.pocketltm.model.item.ListItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Fake PocketListItemRepository for Unit Testing
 * */
class FakeItemRepository : PocketListItemRepository {
    private val items = mutableListOf<ListItem>()

    override suspend fun upsertListItem(item: ListItem) {
        items.add(item)
    }

    override suspend fun deleteListItem(item: ListItem) {
        items.remove(item)
    }

    override fun getListItems(): Flow<List<ListItem>> {
        return flow { emit(items.sortedBy { it.id }) }
    }

    override suspend fun deleteAllListItems() {
        items.removeAll { true }
    }

    override fun getListItemsSortedByCompletion(): Flow<List<ListItem>> {
        return flow { emit(items.sortedBy { it.completion }) }
    }

    override fun getListItemsSortedByTitle(): Flow<List<ListItem>> {
        return flow { emit(items.sortedBy { it.title }) }
    }

    override suspend fun updateListItemCompletion(id: Int, completion: Boolean) {
        val index = items.indexOf(items.find { it.id == id })
        items[index].completion = completion
    }

    fun sortItems(sortType: SortType){
        when(sortType){
            SortType.COMPLETION -> items.sortBy { it.completion }
            SortType.TITLE -> items.sortBy { it.title }
            SortType.ID -> items.sortBy { it.id }
        }
    }
}