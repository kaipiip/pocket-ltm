package fi.kaipiip.pocketltm.ui

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fi.kaipiip.pocketltm.ui.theme.PocketLTMTheme
import fi.kaipiip.pocketltm.ui.view.PocketLTMHomeUIState
import fi.kaipiip.pocketltm.ui.view.PocketLTMHomeViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: PocketLTMHomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            PocketLTMTheme {
                PocketLTMApp(
                    pocketLTMHomeUIState = uiState
                )
            }
        }
    }
}

@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "DefaultPreviewDark"
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "DefaultPreviewLight"
)
@Composable
fun PocketLTMAppPreview() {
    PocketLTMTheme {
        PocketLTMApp(
            pocketLTMHomeUIState = PocketLTMHomeUIState()
        )
    }
}