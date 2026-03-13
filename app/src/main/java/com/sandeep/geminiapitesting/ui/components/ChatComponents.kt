package com.sandeep.geminiapitesting.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sandeep.geminiapitesting.data.model.ChatMessage
import dev.jeziellago.compose.markdowntext.MarkdownText

@Composable
fun ChatBubble(message: ChatMessage) {
    val horizontalAlignment = if (message.isUser) Alignment.End else Alignment.Start
    val textColor = Color.White
    val aiResponseTextSize = 18.sp

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = horizontalAlignment
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(if (message.isUser) 0.8f else 1f)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            contentAlignment = if (message.isUser) Alignment.TopEnd else Alignment.TopStart
        ) {
            if (message.isUser) {
                Text(
                    text = message.text,
                    color = textColor,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            } else {
                MarkdownText(
                    markdown = message.text,
                    style = TextStyle(
                        fontSize = aiResponseTextSize,
                        color = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth(),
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
