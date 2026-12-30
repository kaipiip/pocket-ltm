package fi.kaipiip.pocketltm

import fi.kaipiip.pocketltm.data.database.PocketDao
import fi.kaipiip.pocketltm.model.SortType
import fi.kaipiip.pocketltm.model.item.ListItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FakePocketDao : PocketDao {

    private val items = mutableListOf<ListItem>()

    override suspend fun upsertListItem(listItem: ListItem) {
        items.add(listItem)
    }

    override fun getListItemsSortedById(): Flow<List<ListItem>> {
        return flow { emit(items.sortedBy { it.id }) }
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

    override suspend fun deleteListItem(listItem: ListItem) {
        items.remove(listItem)
    }

    override suspend fun deleteAllListItems() {
        items.removeAll { true }
    }

    fun sortItems(sortType: SortType){
        when(sortType){
            SortType.COMPLETION -> items.sortBy { it.completion }
            SortType.TITLE -> items.sortBy { it.title }
            SortType.ID -> items.sortBy { it.id }
        }
    }
}