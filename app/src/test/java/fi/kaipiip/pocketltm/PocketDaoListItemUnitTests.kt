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

import fi.kaipiip.pocketltm.data.repository.FakeItemRepository
import fi.kaipiip.pocketltm.model.FakeItemStateFlow
import fi.kaipiip.pocketltm.model.item.ItemEvent
import fi.kaipiip.pocketltm.model.item.ListItem
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

/**
 * Unit Tests for ListItems with ItemEvents
 * */
class PocketDaoListItemUnitTests
{
    private lateinit var fakeRepository: FakeItemRepository
    private lateinit var fakeState: FakeItemStateFlow

    @Before
    fun setUp(){
        fakeRepository = FakeItemRepository()
        fakeState = FakeItemStateFlow(fakeRepository)

        val itemsOnList = mutableListOf<ListItem>()
        val apple = ListItem(
            title = "apple",
            id = 0
        )
        itemsOnList.add(apple)
        val banana = ListItem(
            title = "banana",
            id = 1
        )
        itemsOnList.add(banana)
        val cucumber = ListItem(
            title = "cucumber",
            id = 2
        )
        itemsOnList.add(cucumber)

        runBlocking {
            itemsOnList.forEach{ fakeRepository.upsertListItem(it)}
        }
    }

    @Test
    fun `Adding ListItem to list correctly increases list size`() = runBlocking {
        fakeState.setStateForTitle("milk")
        fakeState.onStateEvent(ItemEvent.SaveItem, id = 3)

        assertEquals(4, fakeRepository.getListItems().first().size)
    }

    @Test
    fun `Adding item to list creates ListItem correctly`() = runBlocking {
        fakeState.setStateForTitle("milk")
        fakeState.onStateEvent(ItemEvent.SaveItem, id = 3)

        val createdItem = fakeRepository.getListItems().first().find { it.id == 3 }
        assertEquals(ListItem("milk", false, 3), createdItem)
    }
}