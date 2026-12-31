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

import app.cash.turbine.test
import fi.kaipiip.pocketltm.fakes.FakePocketListItemRepository
import fi.kaipiip.pocketltm.model.SortType
import fi.kaipiip.pocketltm.presentation.PocketViewModel
import fi.kaipiip.pocketltm.model.item.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestWatcher
import org.junit.runner.Description

/**
 * Test dispatcher for local JVM unit tests
 * */
@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    val dispatcher: TestDispatcher = StandardTestDispatcher()
) : TestWatcher(){
    override fun starting(description: Description) {
        Dispatchers.setMain(dispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}

/**
 * Unit tests for app home screen ViewModel
 * */
@OptIn(ExperimentalCoroutinesApi::class)
class PocketViewModelUnitTests {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()
    private lateinit var repo: FakePocketListItemRepository
    private lateinit var viewModel: PocketViewModel

    private lateinit var item0: ListItem
    private lateinit var item1: ListItem

    @Before
    fun setUp(){
        repo = FakePocketListItemRepository()
        viewModel = PocketViewModel(repo)

        item0 = ListItem(
            title = "apple",
            completion = true,
            id = 0
        )
        item1 = ListItem(
            title = "cucumber",
            id = 1
        )
    }

    @Test
    fun `SetTitle updates item state`() = runTest {
        viewModel.state.test {
            val initialState = awaitItem()
            assertEquals("",  initialState.title)

            viewModel.onEvent(
                ItemEvent.SetTitle("apple")
            )

            val updatedState = awaitItem()
            assertEquals("apple", updatedState.title)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `SetCompletion updates item state`() = runTest {
        viewModel.state.test {
            val initialState = awaitItem()
            assertEquals(false,  initialState.completion)

            viewModel.onEvent(
                ItemEvent.SetCompletion(true)
            )

            val updatedState = awaitItem()
            assertTrue(updatedState.completion)

            cancelAndIgnoreRemainingEvents()
        }
    }


    @Test
    fun `SaveItem increases list size correctly with one item`() = runTest {

        viewModel.state.test {
            var state = awaitItem()
            assertEquals(emptyList<ListItem>(), state.items)

            // Set title, because empty title will save the item
            viewModel.onEvent(ItemEvent.SetTitle("apple"))
            runCurrent()
            // Save
            viewModel.onEvent(ItemEvent.SaveItem)
            advanceUntilIdle()

            // Wait for state to update completely
            while(state.items.isEmpty()){
                state = awaitItem()
            }

            // State title and completion resets after saving item
            assertEquals("", state.title)
            assertEquals(false, state.completion)
            assertEquals(1, state.items.size)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `SaveItem with incorrect empty input for title`() = runTest {
        viewModel.state.test {
            val state = awaitItem()
            assertEquals(emptyList<ListItem>(), state.items)

            // Set title, because empty title will save the item
            viewModel.onEvent(ItemEvent.SetTitle(""))
            runCurrent()
            // Save
            viewModel.onEvent(ItemEvent.SaveItem)
            advanceUntilIdle()


            // State title and completion resets after saving item
            assertEquals("", state.title)
            assertEquals(false, state.completion)
            assertTrue(state.items.isEmpty())

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `SaveItem with incorrect whitespace input for title`() = runTest {
        viewModel.state.test {
            val state = awaitItem()
            assertEquals(emptyList<ListItem>(), state.items)

            // Set title, because empty title will save the item
            viewModel.onEvent(ItemEvent.SetTitle("      "))
            runCurrent()
            // Save
            viewModel.onEvent(ItemEvent.SaveItem)
            advanceUntilIdle()


            // State title and completion resets after saving item
            assertEquals("", state.title)
            assertEquals(false, state.completion)
            assertTrue(state.items.isEmpty())

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `Remove item correctly`() = runTest {
        viewModel.state.test {
            repo.upsertListItem(item0)
            repo.upsertListItem(item1)

            var initialState = awaitItem()
            while (initialState.items.size != 2){
                initialState = awaitItem()
            }
            assertEquals(2, initialState.items.size)

            viewModel.onEvent(ItemEvent.DeleteItem(item0))
            val state = awaitItem()
            advanceUntilIdle()

            assertEquals(1, state.items.size)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `Delete All items on list correctly`() = runTest {
        viewModel.state.test {
            repo.upsertListItem(item0)
            repo.upsertListItem(item1)

            var initialState = awaitItem()
            while (initialState.items.size != 2){
                initialState = awaitItem()
            }
            assertEquals(2, initialState.items.size)

            viewModel.onEvent(ItemEvent.DeleteAllItems)
            val state = awaitItem()
            advanceUntilIdle()

            assertTrue(state.items.isEmpty())

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `Update ListItem completion change correctly`() = runTest {
        viewModel.state.test {
            repo.upsertListItem(item0)
            repo.upsertListItem(item1)

            var initialState = awaitItem()
            while (initialState.items.size != 2){
                initialState = awaitItem()
            }
            assertEquals(2, initialState.items.size)
            viewModel.onEvent(ItemEvent.UpdateCompletion(item1, true))
            advanceUntilIdle()

            assertTrue(item1.completion)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `Update state sortType correctly`() = runTest {
        viewModel.state.test {
            var state = awaitItem()
            assertEquals(SortType.ID, state.sortType)

            // Change to title
            viewModel.onEvent(ItemEvent.SortItems(SortType.TITLE))
            advanceUntilIdle()

            state = awaitItem()
            assertEquals(SortType.TITLE, state.sortType)

            // Change to completion
            viewModel.onEvent(ItemEvent.SortItems(SortType.COMPLETION))
            advanceUntilIdle()

            state = awaitItem()
            assertEquals(SortType.COMPLETION, state.sortType)

            // Change back to id
            viewModel.onEvent(ItemEvent.SortItems(SortType.ID))
            advanceUntilIdle()

            state = awaitItem()
            assertEquals(SortType.ID, state.sortType)
        }
    }
}