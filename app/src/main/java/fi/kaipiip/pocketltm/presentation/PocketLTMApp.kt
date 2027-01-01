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
package fi.kaipiip.pocketltm.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fitOutside
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.WindowInsetsRulers
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import fi.kaipiip.pocketltm.model.item.ItemEvent
import fi.kaipiip.pocketltm.model.item.ItemState
import fi.kaipiip.pocketltm.ui.ShoppingListScreen

@Composable
fun PocketLTMApp (
    state: ItemState,
    onEvent: (ItemEvent) -> Unit
){
    PocketLTMAppContent(pocketLTMUIState = state, onEvent = onEvent)
}

@Composable
fun PocketLTMAppContent(
    pocketLTMUIState: ItemState,
    onEvent: (ItemEvent) -> Unit
){
    CompositionLocalProvider(
        // Evens font scaling across devices
        LocalDensity provides Density(
            LocalDensity.current.density,
            1f
        )
    ){
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            Scaffold() { innerPadding ->
                /*Top color bar*/
                Box(
                    modifier = Modifier
                        .fitOutside(WindowInsetsRulers.SafeDrawing.current)
                        .background(MaterialTheme.colorScheme.secondary)
                )
                /*The rest of Home screen*/
                ShoppingListScreen(
                    state = pocketLTMUIState,
                    onEvent = onEvent,
                    innerPadding = innerPadding
                )
            }
        }
    }
}