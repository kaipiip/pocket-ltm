package fi.kaipiip.pocketltm

import fi.kaipiip.pocketltm.model.ItemsList
import fi.kaipiip.pocketltm.model.ListItem
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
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