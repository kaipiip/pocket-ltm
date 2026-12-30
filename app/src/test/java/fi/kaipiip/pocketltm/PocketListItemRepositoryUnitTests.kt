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
package fi.kaipiip.pocketltm

import fi.kaipiip.pocketltm.data.repository.PocketListItemRepository
import fi.kaipiip.pocketltm.data.repository.PocketListItemRepositoryImpl
import fi.kaipiip.pocketltm.fakes.FakePocketDao
import fi.kaipiip.pocketltm.model.item.ListItem
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

/**
 * Unit Tests for ListItems with ItemEvents
 * */
@RunWith(JUnit4::class)
class PocketListItemRepositoryUnitTests
{
    private val fakePocketDao = FakePocketDao()
    private lateinit var repository: PocketListItemRepository
    private lateinit var item0: ListItem
    private lateinit var item3: ListItem

    @Before
    fun setUp(){
        repository = PocketListItemRepositoryImpl(fakePocketDao)
        item0 = ListItem("chocolate")
        item3 = ListItem(
            title ="banana",
            completion = true,
            id = 3
        )

        val itemsList = listOf(
            ListItem(
                title = "apple",
                id = 1
            ),
            ListItem(
                title = "cucumber",
                id = 2
            )
        )
        runBlocking {
            itemsList.forEach { item -> repository.upsertListItem(item) }
        }
    }

    @Test
    fun `Upserting item increases list size correctly`() = runTest {
        val item = item0
        repository.upsertListItem(item)

        assertEquals(3, repository.getListItems().first().size)
    }

    @Test
    fun `Upserted item has correct values`() = runTest {
        val item = item3
        repository.upsertListItem(item)

        val actualItem = repository.getListItems().first()[2]

        assertEquals(item.title, actualItem.title)
        assertEquals(item.completion, actualItem.completion)
        assertEquals(item.id, actualItem.id)
    }

    @Test
    fun `Upserted item with only title has correct values`() = runTest {
        val item = item0
        repository.upsertListItem(item)

        // getListItems() sorts list contents by id value, and default id is 0.
        // Because of this item0 has id = 0, so it will be the first item in the list.
        val actualItem = repository.getListItems().first()[0]
        // In app Room autogenerates id for each item.

        assertEquals(item.title, actualItem.title)
        assertEquals(false, actualItem.completion)
        assertEquals(0, actualItem.id)
    }

    @Test
    fun `Deleting item removes correct item`() = runTest {
        val itemToDelete = repository.getListItems().first()[0]
        repository.deleteListItem(itemToDelete)

        assertEquals(1, repository.getListItems().toList().size)
        assertEquals("apple", itemToDelete.title)
    }

    @Test
    fun `DeleteAll results in an empty list correctly`() = runTest {
        repository.deleteAllListItems()
        assertEquals(0, repository.getListItems().first().size)
    }

    @Test
    fun `GetListItems returns ListItems sorted by id asc correctly`() = runTest {
        repository.upsertListItem(item0)
        repository.upsertListItem(item3)

        val list = repository.getListItems().first()
        assertEquals(0, list[0].id)
        assertEquals(1, list[1].id)
        assertEquals(3, list[3].id)
    }

    @Test
    fun `GetListItemsSortedByCompletion returns ListItems sorted by completion asc correctly`() = runTest {
        repository.upsertListItem(item0)
        repository.upsertListItem(item3)

        val list = repository.getListItemsSortedByCompletion().first()
        assertEquals(false, list[0].completion)
        assertEquals(false, list[1].completion)
        assertEquals(true, list[3].completion)
    }

    @Test
    fun `GetListItemsSortedByTitle returns ListItems sorted by title asc correctly`() = runTest {
        repository.upsertListItem(item0)
        repository.upsertListItem(item3)

        val list = repository.getListItemsSortedByTitle().first()
        assertEquals("apple", list[0].title)
        assertEquals("banana", list[1].title)
        assertEquals("chocolate", list[2].title)
        assertEquals("cucumber", list[3].title)
    }

    @Test
    fun `ListItem completion value change updates correctly`() = runTest {
        val item = repository.getListItems().first()[0]

        repository.updateListItemCompletion(item.id, true)
        assertEquals(true, item.completion)
    }
}