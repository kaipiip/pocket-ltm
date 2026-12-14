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
package fi.kaipiip.pocketltm.ui.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fi.kaipiip.pocketltm.model.ItemsList

/**
 * Composes shopping list to main view
 * @modifier modifier passed to this function
 * @param list ItemsList of which's items are LazyColumn content
 * */
@Composable
fun SimpleListView(list: ItemsList) {
    var listSize = 20 // Amount of rows, empty/not empty on screen
    val listHeight = 20 * 27

    if(list.getItems().size - listSize > 0){
        listSize = list.getItems().size
    }

    val state = rememberLazyListState()
    LazyColumn(
        state = state,
        modifier = Modifier
            .fillMaxWidth()
            .height(listHeight.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ){
        items(listSize) {
            CreateItemRow(list, it)
        }
    }
}

/**
 * Composes one row for a ItemsList's item to LazyColumn. Each row has
 * columns for a checkbox and item's title(String). If ItemsList has less than
 * 20 items, function composes empty rows for visual context.
 * @modifier modifier
 * @param list ItemsList of which's item's row is being composed
 * @param index index of LazyColumn loop
 * */
@Composable
private fun CreateItemRow(list: ItemsList, index: Int){

    if(index < list.getItems().size){
        val item = list.getItem(index)
        Row(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .height(25.dp)
                .fillMaxWidth()
                .selectable(selected = false, enabled = true, onClick = {})
        )
        {
            var checked by remember { mutableStateOf(item.completion) }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { checked = it },
                    colors = CheckboxColors(
                        checkedCheckmarkColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        uncheckedCheckmarkColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        checkedBoxColor = MaterialTheme.colorScheme.secondaryContainer,
                        uncheckedBoxColor = MaterialTheme.colorScheme.secondaryContainer,
                        disabledCheckedBoxColor = MaterialTheme.colorScheme.secondaryContainer,
                        disabledUncheckedBoxColor = MaterialTheme.colorScheme.secondaryContainer,
                        disabledIndeterminateBoxColor = MaterialTheme.colorScheme.secondaryContainer,
                        checkedBorderColor = MaterialTheme.colorScheme.outline,
                        uncheckedBorderColor = MaterialTheme.colorScheme.outline,
                        disabledBorderColor = MaterialTheme.colorScheme.outline,
                        disabledUncheckedBorderColor = MaterialTheme.colorScheme.outline,
                        disabledIndeterminateBorderColor = MaterialTheme.colorScheme.outline
                    )
                )
            }
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = item.title,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    } else if (20 - index > 0 || list.getItems().isEmpty()){
        // Empty rows for visual context
        Row(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .height(25.dp)
                .fillMaxWidth()
        ){}
    }
}