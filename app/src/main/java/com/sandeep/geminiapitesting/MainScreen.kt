package com.sandeep.geminiapitesting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import kotlinx.coroutines.launch

@Composable
fun MainScreen(apiService: ApiService = viewModel()) {

    val chatHistory  by apiService.chatHistory.collectAsState(initial = emptyList())
    val isLoading by apiService.isLoading.collectAsState(initial = false)
    val listState = rememberLazyListState()
    var inputText by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val onSubmit ={
        scope.launch {
            apiService.postRequest(inputText)
            inputText = ""
        }
    }
    LaunchedEffect(chatHistory.size){
        if (chatHistory.isNotEmpty()){
            val scrollIndex = if (isLoading) chatHistory.size else chatHistory.lastIndex
            listState.animateScrollToItem(scrollIndex)
        }
    }
    Scaffold(
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp, vertical = 25.dp)
                    .imePadding(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                TinySearchBar(
                    value = inputText,
                    onValueChange = { text: String ->
                        inputText = text
                    },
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
            reverseLayout = false,
            state = listState
        ) {
            item {
                ModelSpinner(apiService)
                Spacer(modifier = Modifier.height(16.dp))
            }
            items(chatHistory , key = {it.id}){ message ->
                ChatBubble(message = message)
            }
            if (isLoading){
                item {
                    ThinkingLoader()
                }

            }
        }
    }
}