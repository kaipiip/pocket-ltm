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
    primary = C10,
    primaryContainer = C20,
    onPrimary = C80,
    onPrimaryContainer = C80,
    secondary = C20,
    secondaryContainer = Accent,
    onSecondary = Accent,
    onSecondaryContainer = C10,
    tertiary = C30,
    tertiaryContainer = C20,
    onTertiary = C100,
    onTertiaryContainer = C50,
    errorContainer = C20,
    error = Err30,
    onErrorContainer = Err50,
    onError = C80
)

private val LightColorScheme = lightColorScheme(
    primary = C80,
    primaryContainer = C100,
    onPrimary = C40,
    onPrimaryContainer = C10,
    secondary = C50,
    secondaryContainer = Accent,
    onSecondary = C10,
    onSecondaryContainer = C10,
    tertiary = C30,
    tertiaryContainer = C100,
    onTertiary = C80,
    onTertiaryContainer = C50,
    errorContainer = C100,
    error = Err30,
    onErrorContainer = Err50,
    onError = C100
)

@Composable
fun PocketLTMTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}