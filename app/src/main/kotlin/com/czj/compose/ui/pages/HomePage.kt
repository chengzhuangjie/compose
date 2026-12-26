package com.czj.compose.ui.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.czj.compose.ui.components.LoadState
import com.czj.compose.ui.theme.AppTheme
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.SmallTopAppBar
import top.yukonga.miuix.kmp.basic.Text

@Composable
fun HomePage() {

    // 初始化ViewModel并监听值变化进行ui变化
    val viewModel : HomeViewModel = viewModel()
    val content = viewModel.content.collectAsStateWithLifecycle()

    // 一次性副作用
    LaunchedEffect(Unit) {
        viewModel.start()
    }

    Scaffold(
        topBar = {
            SmallTopAppBar("首页")
        },
        content = {
            if (content.value.equals("Hello")) {
                LoadState()
            }else {
                Column(modifier = Modifier.fillMaxSize().padding(it)) {
                    Text(text = content.value)
                }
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
