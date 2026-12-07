package fi.kaipiip.pocketltm

import fi.kaipiip.pocketltm.model.ItemsList
import fi.kaipiip.pocketltm.model.ListItem
import org.junit.Test

import org.junit.Assert.*

/**
 * Unit tests for ItemsList -object
 */
class ItemsListUnitTest {
    @Test
    fun addItem_isCorrect() {
        val shoppinglist = ItemsList
        val listItem = ListItem(title = "milk")
        shoppinglist.addItem(listItem)
        assertEquals(1, shoppinglist.getItems().size)
    }
}