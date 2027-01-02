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
package fi.kaipiip.pocketltm.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.maxLengthReject
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import fi.kaipiip.pocketltm.R
import fi.kaipiip.pocketltm.model.item.ItemEvent
import fi.kaipiip.pocketltm.model.item.ItemState
import kotlinx.coroutines.flow.collectLatest

/**
 * Creates OutlinedTextField with parameter String as label.
 * Text input creates new ListItem and adds it to PocketDatabase
 * @param initialLabel String used as text field's label
 * */
@Composable
fun AddTextField(
    modifier: Modifier = Modifier,
    state: ItemState,
    onEvent: (ItemEvent) -> Unit,
    initialLabel: String = "",
){

    Row(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(align = Alignment.CenterVertically)
            .clip(MaterialTheme.shapes.extraSmall)
            .border(border = BorderStroke(5.dp, MaterialTheme.colorScheme.secondary))
            .background(MaterialTheme.colorScheme.secondary),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val label = state.titleError ?: initialLabel
        val textFieldState = rememberTextFieldState("")

        LaunchedEffect(textFieldState) {
            snapshotFlow { textFieldState.text.toString() }.collectLatest {
                onEvent(ItemEvent.SetTitle(it))
            }
        }

        OutlinedTextField(
            isError = state.titleError != null,
            state = textFieldState,
            inputTransformation = InputTransformation.maxLengthReject(100),
            label = {
                Text(label, fontStyle = FontStyle.Italic)
            },
            labelPosition = TextFieldLabelPosition.Inside(),
            lineLimits = TextFieldLineLimits.SingleLine,
            modifier = Modifier
                .weight(3f),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                unfocusedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                unfocusedTextColor = MaterialTheme.colorScheme.onTertiaryContainer,
                unfocusedBorderColor = MaterialTheme.colorScheme.onTertiaryContainer,
                focusedBorderColor = MaterialTheme.colorScheme.onTertiaryContainer,
                focusedLabelColor = MaterialTheme.colorScheme.onPrimary,
                unfocusedLabelColor = MaterialTheme.colorScheme.onTertiaryContainer,
                errorContainerColor = MaterialTheme.colorScheme.errorContainer,
                errorLabelColor = MaterialTheme.colorScheme.onErrorContainer,
                errorTextColor = MaterialTheme.colorScheme.onErrorContainer,
                errorBorderColor = MaterialTheme.colorScheme.onErrorContainer
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.ShortMessage,
                imeAction = ImeAction.Done
            ),
            onKeyboardAction = {
                onEvent(ItemEvent.SaveItem)
                textFieldState.clearText()
            }
        )
        IconButton(
            modifier = Modifier
                .weight(1f)
                .size(30.dp),
            colors = IconButtonColors(
                MaterialTheme.colorScheme.secondary,
                MaterialTheme.colorScheme.onSecondary,
                MaterialTheme.colorScheme.secondaryContainer,
                MaterialTheme.colorScheme.onSecondaryContainer
            ),
            onClick = {
                onEvent(ItemEvent.SaveItem)
                textFieldState.clearText()
            }
        ) {
            Icon(
                painter = painterResource(id = R.drawable.add_icon),
                contentDescription = "Add item"
            )
        }
    }
}
