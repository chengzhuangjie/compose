package com.czj.compose.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.czj.compose.ui.components.BaseBottomBar
import com.czj.compose.ui.components.LoadState
import com.czj.compose.ui.pages.HomePage
import com.czj.compose.ui.theme.AppTheme
import com.sd.lib.kmp.compose_tab_container.TabContainer
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun MainScene() {
    var selectedTab by remember { mutableStateOf("home") }

    Box(modifier = Modifier.fillMaxSize().background(MiuixTheme.colorScheme.surface)) {
        TabContainer(
            selectedTab = selectedTab,
            modifier = Modifier
            .fillMaxSize()
        ) {
            Tab(tab = "home", eager = false) { HomePage() }
            Tab(tab = "profile", eager = false) {LoadState()}
            Tab(tab = "settings", eager = false) {}
            Tab(tab = "mine", eager = false) {}
        }

        BaseBottomBar(
            selectedIndex = when (selectedTab) {
                "home" -> 0
                "profile" -> 1
                "settings" -> 2
                "mine" -> 3
                else -> 0
            },
            onSelect = { index ->
                selectedTab = when (index) {
                    0 -> "home"
                    1 -> "profile"
                    2 -> "settings"
                    3 -> "mine"
                    else -> "home"
                }
            },
            modifier = Modifier
            .align(Alignment.BottomCenter))
    }
}

@Preview(showBackground = true)
@Composable
fun MainScenePreview() {
    AppTheme { MainScene() }
}
