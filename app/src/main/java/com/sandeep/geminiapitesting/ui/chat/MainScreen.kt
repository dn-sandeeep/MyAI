package com.sandeep.geminiapitesting.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sandeep.geminiapitesting.ui.components.*
import kotlinx.coroutines.launch

@Composable
fun MainScreen(viewModel: ChatViewModel = viewModel()) {
    val chatHistory by viewModel.chatHistory.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val listState = rememberLazyListState()
    var inputText by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    val onSubmit = {
        if (inputText.isNotBlank()) {
            scope.launch {
                viewModel.postRequest(inputText)
                inputText = ""
            }
        }
    }

    LaunchedEffect(chatHistory.size) {
        if (chatHistory.isNotEmpty()) {
            listState.animateScrollToItem(chatHistory.lastIndex)
        }
    }

    Scaffold(
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp, vertical = 25.dp)
                    .imePadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TinySearchBar(
                    value = inputText,
                    onValueChange = { inputText = it },
                    onSearchSubmit = onSubmit,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp),
            state = listState
        ) {
            item {
                ModelSpinner(viewModel)
                Spacer(modifier = Modifier.height(16.dp))
            }
            items(chatHistory, key = { it.id }) { message ->
                ChatBubble(message = message)
            }
            if (isLoading) {
                item {
                    ThinkingLoader()
                }
            }
        }
    }
}
