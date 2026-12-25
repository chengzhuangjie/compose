package com.czj.compose.ui.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.czj.compose.ui.theme.AppTheme
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.SmallTopAppBar

@Composable
fun HomePage() {
    Scaffold(
        topBar = {
            SmallTopAppBar("首页")
        },
        content = {
            Column(modifier = Modifier.fillMaxSize().padding(it)) {
                
            }
        }
    )

}

@Preview(showBackground = true)
@Composable
fun name() {
    AppTheme {
        HomePage()
    }
}
