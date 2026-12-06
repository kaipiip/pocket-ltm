package fi.kaipiip.pocketltm.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PocketLTMHomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PocketLTMHomeUIState(loading = true))
    val uiState: StateFlow<PocketLTMHomeUIState> = _uiState

//  TO DO: init {
//      initList()
//  }
//  Eli ostoslistan/muiden listojen lataaminen käyttöön

}