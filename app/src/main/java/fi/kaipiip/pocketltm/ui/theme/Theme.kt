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
package fi.kaipiip.pocketltm.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = C30,
    primaryContainer = C50,
    onPrimary = C100,
    onPrimaryContainer = C20,
    secondary = C20,
    secondaryContainer = C30,
    onSecondary = C90,
    onSecondaryContainer = C70,
    tertiary = C60,
    tertiaryContainer = C50,
    onTertiary = C20,
    onTertiaryContainer = C20,
    error = Err30,
    errorContainer = Err50,
    onError = PureWhite,
    onErrorContainer = C20,
    outline = C90,
    background = C30,
    onBackground = C100,
    surface = C50,
    onSurface = C100,
    surfaceVariant = C55,
    onSurfaceVariant = C70
)

private val LightColorScheme = lightColorScheme(
    primary = C60,
    primaryContainer = C100,
    onPrimary = C100,
    onPrimaryContainer = C20,
    secondary = C40,
    secondaryContainer = C80,
    onSecondary = C100,
    onSecondaryContainer = C20,
    tertiary = C30,
    tertiaryContainer = C100,
    onTertiary = C100,
    onTertiaryContainer = C60,
    error = Err30,
    errorContainer = Err50,
    onError = PureWhite,
    onErrorContainer = C20,
    outline = C20,
    background = C60,
    onBackground = C20,
    surface = C100,
    onSurface = C20,
    surfaceVariant = C90,
    onSurfaceVariant = C30
)

@Composable
fun PocketLTMTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (!darkTheme){
        LightColorScheme
    } else {
        DarkColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
        shapes = Shapes
    )
}