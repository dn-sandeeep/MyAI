package com.sandeep.geminiapitesting


//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Search
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Job


@Composable
fun TinySearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSearchSubmit: () -> Job,
    modifier: Modifier = Modifier,
) {
    val requiredHeight = 50.dp
    val customBackgroundColor = Color(0xFF353ff2)
    val isQueryEmpty = value.isEmpty()

    Box(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth(1f)
                .height(requiredHeight)
                .align(Alignment.Center)
                .background(
                    color = if (isQueryEmpty) customBackgroundColor.copy(alpha = 1f) else customBackgroundColor.copy(alpha = .8f),
                    shape = RoundedCornerShape(percent = 50)
                )
                .padding(start = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 4.dp),

                textStyle = TextStyle(
                    color = Color.White,
                    fontSize = 18.sp
                ),
                singleLine = true,

                decorationBox = { innerTextField ->
                    Box(
                        contentAlignment = Alignment.CenterStart,
                        modifier = Modifier.padding(end = 4.dp)
                    ) {
                        if (isQueryEmpty) {
                            Text(
                                text = "Search...",
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 15.sp),
                                color = Color(0xFFFFFFFF).copy(alpha = 0.7f)
                            )
                        }
                        innerTextField()
                    }
                }
            )

            // 2. Submit Icon (Clickable)
            Icon(
                imageVector = if (isQueryEmpty) Icons.Filled.Search else Icons.Filled.ArrowForward,
                contentDescription = if (isQueryEmpty) "Search Icon" else "Submit Search",
                modifier = Modifier
                    .size(40.dp)
                    .clickable(enabled = !isQueryEmpty) {
                        if (!isQueryEmpty) {
                            onSearchSubmit()
                        }
                    }
                    .padding(2.dp, 2.dp, 18.dp, 2.dp)
                    .background(shape = RoundedCornerShape(percent = 30), color = customBackgroundColor),

                tint = Color(0xFFFFFFFF)
            )
        }
    }
}
