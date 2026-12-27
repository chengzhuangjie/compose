package com.czj.compose.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.czj.compose.ui.theme.AppTheme
import top.yukonga.miuix.kmp.basic.LinearProgressIndicator

@Composable
fun LoadState() {
    Box(modifier = Modifier.fillMaxSize()) {
        LinearProgressIndicator(progress = null,
            modifier = Modifier.align(Alignment.Center)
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
