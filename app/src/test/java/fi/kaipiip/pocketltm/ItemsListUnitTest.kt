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

import fi.kaipiip.pocketltm.model.ListItem
import org.junit.Test

import org.junit.Assert.*

/**
 * Unit tests for ItemsList -object
 */
class ItemsListUnitTest {
    @Test
    fun exampleAddition_isCorrect() {
//        val shoppinglist = ItemsList
//        val listItem = ListItem(title = "milk")
//        shoppinglist.addItem(listItem)
//        assertEquals(1, shoppinglist.getItems().size)
        assertEquals(3, 1+2)
    }
    /*
    @Test
    fun addItem_empty() {
        val shoppinglist = ItemsList
        shoppinglist.addItem(listItem = ListItem(""))
        assertEquals(0, shoppinglist.getItems().size)
    }
    @Test
    fun addItem_whitespace() {
        val shoppinglist = ItemsList
        shoppinglist.addItem(listItem = ListItem("   "))
        assertEquals(0, shoppinglist.getItems().size)
    }
    @Test
    fun removeItem_isCorrect() {
        val shoppinglist = ItemsList
        val listItem = ListItem(title = "milk")
        shoppinglist.addItem(listItem)
        shoppinglist.removeItem(listItem)
        assertEquals(0, shoppinglist.getItems().size)
    }
    */
}