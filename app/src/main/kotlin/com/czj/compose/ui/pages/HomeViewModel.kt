package com.czj.compose.ui.pages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val _content = MutableStateFlow("Hello")
    val content : StateFlow<String> = _content.asStateFlow()

    fun start() {
        viewModelScope.launch {
            delay(2000)
            _content.value = "Word"
        }
    }
}
