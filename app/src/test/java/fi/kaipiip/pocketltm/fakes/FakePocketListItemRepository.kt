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
package fi.kaipiip.pocketltm.fakes

import fi.kaipiip.pocketltm.data.repository.PocketListItemRepository
import fi.kaipiip.pocketltm.model.item.ListItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import org.mockito.kotlin.find

/**
 * a Fake repository for ViewModel unit tests
 * */
class FakePocketListItemRepository : PocketListItemRepository {

    private val items = MutableStateFlow<List<ListItem>>(emptyList())

    override suspend fun upsertListItem(item: ListItem) {
        items.update { current ->
            current + item
        }
    }

    override suspend fun deleteListItem(item: ListItem) {
        items.update { current ->
            current - item
        }
    }

    override fun getListItems(): Flow<List<ListItem>> {
        items.update { current ->
            current.sortedBy { it.id }
        }
        return items
    }

    override suspend fun deleteAllListItems() {
        items.update { current ->
            emptyList()
        }
    }

    override fun getListItemsSortedByCompletion(): Flow<List<ListItem>> {
        items.update { current ->
            current.sortedBy { it.completion }
        }
        return items
    }

    override fun getListItemsSortedByTitle(): Flow<List<ListItem>> {
        items.update { current ->
            current.sortedBy { it.title }
        }
        return items
    }

    override suspend fun updateListItemCompletion(id: Int, completion: Boolean) {
        items.first()[id].completion = completion
    }
}