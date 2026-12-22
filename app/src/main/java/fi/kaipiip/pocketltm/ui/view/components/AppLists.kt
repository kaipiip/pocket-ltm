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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxColors
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import fi.kaipiip.pocketltm.R
import fi.kaipiip.pocketltm.model.ItemEvent
import fi.kaipiip.pocketltm.model.ItemState
import fi.kaipiip.pocketltm.model.ListItem

/**
 * Composes shopping list to main view
 * @param state ListItem state
 * @param onEvent Event handler
 * */
@Composable
fun ShoppingList(
    state: ItemState,
    onEvent: (ItemEvent) -> Unit
) {
    val listSize = 15 // Amount of rows visible on screen
    val listHeight = listSize * 31 // LazyColumn size
    val foldedHeight = 11 * 27 //TODO(Opening keyboard shrinks column so, that top of list stays visible)

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .height(listHeight.dp)
            .padding(0.dp, 0.dp, 0.dp, 5.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ){
        items(state.items){ item ->
            CreateItemRow(item, onEvent)
        }
        // Fill empty space with empty rows for visual context
        if(state.items.size < listSize){
            items(listSize - state.items.size){
                Row(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.primaryContainer)
                        .height(28.dp)
                        .fillMaxWidth()
                ){}
            }
        }
    }
}

/**
 * Composes one row for a ListItem to LazyColumn. Each row has
 * a checkbox and item's title(String).
 * @param item ListItem
 * @param onEvent Event handler
 * */
@Composable
private fun CreateItemRow(
    item: ListItem,
    onEvent: (ItemEvent) -> Unit
){
    // Variable and values for row content changes
    var selected by remember { mutableStateOf(false) }
    var bgColor: Color
    var fontColor: Color
    var decoration = TextDecoration.None
    var fontStyle = FontStyle.Normal

    if(selected) {
        bgColor = MaterialTheme.colorScheme.tertiary
        fontColor = MaterialTheme.colorScheme.onTertiary
    } else if (item.completion){
        decoration = TextDecoration.LineThrough
        bgColor = MaterialTheme.colorScheme.surfaceVariant
        fontColor = MaterialTheme.colorScheme.onSurfaceVariant
        fontStyle = FontStyle.Italic
    } else {
        decoration = TextDecoration.None
        bgColor = MaterialTheme.colorScheme.primaryContainer
        fontColor = MaterialTheme.colorScheme.onPrimaryContainer
        fontStyle = FontStyle.Normal
    }
    if (item.completion && selected){
        decoration = TextDecoration.LineThrough
        bgColor = MaterialTheme.colorScheme.tertiary
        fontColor = MaterialTheme.colorScheme.onTertiary
        fontStyle = FontStyle.Italic
    }

    Row(
        modifier = Modifier
            .background(bgColor)
            .height(28.dp)
            .fillMaxWidth()
            .selectable(selected = false, enabled = true, onClick = {
                selected = !selected
            }),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    )
    {
        Row(
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Checkbox(
                checked = item.completion,
                onCheckedChange = { checked ->
                    onEvent(ItemEvent.UpdateCompletion(item = item, completion = checked))
                },
                colors = CheckboxDefaults.colors(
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
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyLarge,
                color = fontColor,
                textDecoration = decoration,
                fontStyle = fontStyle
            )
        }
        if(selected){
            IconButton(
                onClick = {
                    onEvent(ItemEvent.DeleteItem(item))
                },
                modifier = Modifier.size(30.dp),
                colors = IconButtonColors(
                    Color.Transparent,
                    MaterialTheme.colorScheme.onTertiary,
                    Color.Transparent,
                    Color.Transparent
                    )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.delete_x_icon),
                    contentDescription = "Remove item"
                )
            }
        }
    }
}