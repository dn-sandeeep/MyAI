package com.sandeep.geminiapitesting


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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


@Composable
fun TinySearchBar(
    value: String, // Make sure this parameter exists
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {

    var searchText by remember { mutableStateOf("") }
    val requiredHeight = 35.dp

    val customBackgroundColor = Color(0xFF912af7)

    Box(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth(1f)
                .height(requiredHeight)
                .align(Alignment.Center)
                .background(
                    color = if (searchText.isEmpty()) customBackgroundColor.copy(alpha = 0.9f) else customBackgroundColor.copy(
                        alpha = 1.0f
                    ),
                    shape = RoundedCornerShape(percent = 50)
                )
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Search Icon
            Icon(
                Icons.Filled.Search,
                contentDescription = "Search Icon",
                modifier = Modifier
                    .size(20.dp)
                    .padding(end = 6.dp), // Space after icon
                tint = Color(0xFFFFFFFF) // Dark gray tint
            )


            BasicTextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                    onValueChange(searchText)
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 4.dp),

                // Style for the typed text
                textStyle = TextStyle(
                    color = Color.White,
                    fontSize = 14.sp
                ),
                singleLine = true,

                decorationBox = { innerTextField ->
                    Box(contentAlignment = Alignment.CenterStart) {

                        if (searchText.isEmpty()) {
                            Text(

                                text = "Search...",
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp),
                                color = Color(0xFFFFFFFF)
                            )
                        }

                        innerTextField()
                    }
                }
            )
        }
    }
}
