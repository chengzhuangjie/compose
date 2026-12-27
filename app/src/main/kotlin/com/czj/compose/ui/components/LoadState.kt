package com.czj.compose.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.czj.compose.ui.theme.AppTheme
import top.yukonga.miuix.kmp.basic.CircularProgressIndicator
import top.yukonga.miuix.kmp.basic.LinearProgressIndicator

@Composable
fun LoadState() {
    Box(modifier = Modifier.fillMaxSize()) {
        CircularProgressIndicator(
            // progress = null,
            modifier = Modifier.align(Alignment.Center)
            , size = 50.dp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoadStatePreview() {
    AppTheme {
        LoadState()
    }
}
