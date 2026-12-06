package fi.kaipiip.pocketltm.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import fi.kaipiip.pocketltm.ui.view.PocketLTMHomeUIState

@Composable
fun PocketLTMApp (
    pocketLTMHomeUIState: PocketLTMHomeUIState
){
    PocketLTMAppContent(
        pocketLTMHomeUIState = pocketLTMHomeUIState
    )
}

@Composable
fun PocketLTMAppContent(
    modifier: Modifier = Modifier,
    pocketLTMHomeUIState: PocketLTMHomeUIState
){
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {

    }

}