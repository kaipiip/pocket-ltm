package fi.kaipiip.pocketltm.ui.view

import androidx.lifecycle.ViewModel
import fi.kaipiip.pocketltm.model.ItemsList
import fi.kaipiip.pocketltm.model.ListItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PocketLTMHomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PocketLTMHomeUIState(loading = true))
    val uiState: StateFlow<PocketLTMHomeUIState> = _uiState

    init {
        initList()
    }

    private fun initList(){
        val list = ItemsList.getItems()
    }

}
data class PocketLTMHomeUIState(
    val list: List<ListItem> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null
)