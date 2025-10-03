package com.sandeep.geminiapitesting


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.sandeep.geminiapitesting.ui.theme.GeminiAPITestingTheme
import dev.jeziellago.compose.markdowntext.MarkdownText

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        WindowCompat.setDecorFitsSystemWindows(window, false)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeminiAPITestingTheme() {
                MainScreen()

            }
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
        Button(
            onClick = { expanded = true },
            modifier = Modifier
                .height(37.dp)
                .padding(top = 2.dp)

        ) {
            Text(selectedModel)
        }
        DropdownMenu(
            modifier = Modifier
                .background(
                    color = Color(0xFF912af7),

                    ),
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

@Composable
fun ChatBubble(message: ChatMessage) {
    val horizontalAlignment = if (message.isUser) Alignment.End else Alignment.Start

    val userPurple = Color.Transparent
    val aiGray = Color.Transparent
    val bubbleColor = if (message.isUser) userPurple else aiGray

    val textColor = if (message.isUser) Color.White else Color.White
    val aiResponseTextSize = 18.sp

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = horizontalAlignment
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = if (message.isUser) 0.dp else 15.dp)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            contentAlignment = if (message.isUser) Alignment.TopEnd else Alignment.TopStart

        ) {
            if (message.isUser) {
                Text(
                    text = message.text,
                    color = textColor,
                    modifier = Modifier
                        .fillMaxWidth(if (message.isUser) 0.7f else 1f)
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                )

            } else {

                MarkdownText(
                    markdown = message.text,
                    style = TextStyle(
                        fontSize = aiResponseTextSize,
                        color = Color.White // सुनिश्चित करें कि color white ही रहे
                    ),
                    modifier = Modifier
                        .fillMaxWidth(),
                    color = textColor
                )

            }
        }
    }
}

@Composable
fun ThinkingLoader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                strokeWidth = 3.dp,
                color = Color(0xFF912af7)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Thinking.........",
                style = MaterialTheme.typography.titleMedium,
                color = Color.Gray
            )
        }
    }
}