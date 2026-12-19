package fi.kaipiip.pocketltm.model

sealed interface ItemEvent {
    object SaveItem: ItemEvent
    data class SetTitle(val title: String): ItemEvent
    data class SetCompletion(val completion: Boolean): ItemEvent
    data class SortItems(val sortType: SortType): ItemEvent
    data class DeleteItem(val item: ListItem): ItemEvent
    data class UpdateCompletion(val item: ListItem, val completion: Boolean): ItemEvent
}