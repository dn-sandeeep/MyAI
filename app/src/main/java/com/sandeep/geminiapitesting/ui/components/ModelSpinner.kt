package com.sandeep.geminiapitesting.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sandeep.geminiapitesting.ui.chat.ChatViewModel

@Composable
fun ModelSpinner(viewModel: ChatViewModel) {
    val models = listOf("gemini-2.0-flash", "gemini-1.5-flash")

    var expanded by remember { mutableStateOf(false) }
    var selectedModel by remember { mutableStateOf(viewModel.selectedModel) }

    Column {
        Button(
            onClick = { expanded = true },
            modifier = Modifier
                .height(37.dp)
                .padding(top = 2.dp)
        ) {
            Text(selectedModel)
        }
        DropdownMenu(
            modifier = Modifier.background(color = Color(0xFF912af7)),
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            models.forEach { model ->
                DropdownMenuItem(
                    text = { Text(model) },
                    onClick = {
                        selectedModel = model
                        viewModel.selectedModel = model
                        expanded = false
                    }
                )
            }
        }
    }
}
