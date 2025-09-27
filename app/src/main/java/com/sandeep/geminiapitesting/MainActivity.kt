package com.sandeep.geminiapitesting

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sandeep.geminiapitesting.ui.theme.GeminiAPITestingTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeminiAPITestingTheme {
                MainScreen()

            }
        }
    }
}
@Composable
fun MainScreen(apiService: ApiService = viewModel()) {

    val response by apiService.responseText.collectAsState(initial = "")

    var inputText by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp)
            .background(MaterialTheme.colorScheme.background)

    ) {
        item {
            ModelSpinner(apiService)
        }
        item {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(15.dp),
                value = inputText,
                onValueChange = { text: String ->
                    inputText = text
                },
                label = { Text("Input Text") }
            )
        }

        item {
            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        scope.launch {
                            apiService.postRequest(inputText)
                        }
                    },
                    modifier = Modifier.padding(top = 16.dp)

                ) {
                    Text(text = "Search")
                }
            }
        }
        item {

            Text(text = response)
        }
    }
}

@Composable
fun ModelSpinner(apiService: ApiService) {
    val models = listOf("gemini-2.0-flash", "gemini-2.5-flash")

    var expanded by remember { mutableStateOf(false) }
    var selectedModel by remember { mutableStateOf(models[0]) }

    // Update ApiService
    apiService.selectedModel = selectedModel

    Column {
        Button(onClick = { expanded = true }) {
            Text(selectedModel)
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            models.forEach { model ->
                DropdownMenuItem(
                    text = { Text(model) },
                    onClick = {
                        selectedModel = model
                        apiService.selectedModel = model
                        expanded = false
                    }
                )
            }
        }
    }
}


