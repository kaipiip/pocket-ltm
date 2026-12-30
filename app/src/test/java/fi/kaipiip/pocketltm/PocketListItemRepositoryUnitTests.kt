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

import fi.kaipiip.pocketltm.data.database.PocketDao
import fi.kaipiip.pocketltm.data.repository.PocketListItemRepository
import fi.kaipiip.pocketltm.data.repository.PocketListItemRepositoryImpl
import fi.kaipiip.pocketltm.model.item.ListItem
import io.mockk.mockk
import kotlinx.coroutines.flow.first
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
    private val mockPocketDao = FakePocketDao()
    private lateinit var repository: PocketListItemRepository

    @Before
    fun setUp(){
        repository = PocketListItemRepositoryImpl(mockPocketDao)
    }

    @Test
    fun `Upserting item increases list size correctly`() = runTest {
        val item = ListItem("apple")
        repository.upsertListItem(item)

        assertEquals(1, repository.getListItems().first().size)
    }
}