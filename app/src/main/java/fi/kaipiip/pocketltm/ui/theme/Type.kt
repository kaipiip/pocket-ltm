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

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import fi.kaipiip.pocketltm.R

val codeFamily = FontFamily(
    Font(R.font.code_light, FontWeight.Light),
    Font(R.font.code_light_italic, FontWeight.Light,
        FontStyle.Italic),
    Font(R.font.code_regular, FontWeight.Normal),
    Font(R.font.code_italic, FontWeight.Normal,
        FontStyle.Italic),
    Font(R.font.code_medium, FontWeight.Medium),
    Font(R.font.code_medium_italic, FontWeight.Medium,
        FontStyle.Italic),
    Font(R.font.code_bold_semi, FontWeight.SemiBold),
    Font(R.font.code_bold_semi_italic, FontWeight.SemiBold,
        FontStyle.Italic),
    Font(R.font.code_bold, FontWeight.Bold),
    Font(R.font.code_bold_italic, FontWeight.Bold,
        FontStyle.Italic),
    Font(R.font.code_bold_extra, FontWeight.ExtraBold),
    Font(R.font.code_bold_extra_italic, FontWeight.ExtraBold,
        FontStyle.Italic),
)
val staatlichesFamily = FontFamily(
    Font(R.font.staatliches_regular, FontWeight.Normal)
)
val boldonseFamily = FontFamily(
    Font(R.font.boldonse_regular, FontWeight.Normal)
)

val Typography = Typography(
    titleLarge = TextStyle(
        fontFamily = boldonseFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 3.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = codeFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.5.sp
    ),
    labelLarge = TextStyle(
        fontFamily = staatlichesFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 2.sp
    ),
    labelSmall = TextStyle(
        fontFamily = staatlichesFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 22.sp,
        letterSpacing = 2.sp
    )
)