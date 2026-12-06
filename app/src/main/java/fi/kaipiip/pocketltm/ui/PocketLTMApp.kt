package fi.kaipiip.pocketltm.ui

import androidx.compose.runtime.Composable

@Composable
fun PocketLTMApp (
    pocketLTMHomeUIState: PocketLTMHomeUIState
){
    PocketLTMAppContent(
        pocketLTMHomeUIState = pocketLTMHomeUIState
    )
}