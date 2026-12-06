package fi.kaipiip.pocketltm.ui

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fi.kaipiip.pocketltm.ui.theme.C20
import fi.kaipiip.pocketltm.ui.theme.PocketLTMTheme

class MainActivity : ComponentActivity() {

    private val viewModel: PocketLTMHomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsState()
            PocketLTMTheme {
                PocketLTMApp(
                    pocketLTMHomeUIState = uiState
                )
                var item by remember {
                    mutableStateOf("")
                }
                var shoppinglist by remember {
                    mutableStateOf(listOf<String>())
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(20.dp)
                        .background(color = C20)
                ) { }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp)
                    ) {
                        items(shoppinglist){ currentItem ->
                            Text(text = currentItem)
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp, 0.dp)
                    ) {
                        OutlinedTextField(
                            value = item,
                            onValueChange = { text ->
                                item = text
                            }
                        )
                        Button(onClick = {
                            if(item.isNotBlank()){
                                shoppinglist = shoppinglist + item
                            }
                        }) {
                            Text(text = "Add")
                        }
                    }
                }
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
fun PocketLTMappPreview() {
    PocketLTMTheme {
        PocketLTMApp(
            PocketLTMHomeUIState = PocketLTMHomeUIState()
        )
    }
}