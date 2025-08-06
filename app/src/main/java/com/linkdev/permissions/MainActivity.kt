package com.linkdev.permissions

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.linkdev.permissions.ui.LocationScreen
import com.linkdev.permissions.ui.profilepicture.ProfilePictureScreen
import com.linkdev.permissions.ui.profilepicture.ProfileScreenViewModel
import com.linkdev.permissions.ui.theme.PermissionsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PermissionsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    val viewModel: ProfileScreenViewModel = viewModel()
                    val state = viewModel.uiState.collectAsState()
                    ProfilePictureScreen(
                        state = state.value,
                        onEvent = viewModel::onEvent
                    )
                    //LocationScreen()
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PermissionsTheme {
        Greeting("Android")
    }
}