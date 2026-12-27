package com.czj.compose.ui.pages

import android.view.HapticFeedbackConstants
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.tooling.preview.Preview
import com.czj.compose.AppSettings
import com.czj.compose.ui.components.BaseBottomBar
import com.czj.compose.ui.components.LoadState
import com.czj.compose.ui.theme.AppTheme
import com.sd.lib.kmp.compose_tab_container.TabContainer
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun MainScene(settings: AppSettings, onChange: (AppSettings) -> Unit) {
    // rememberSaveable 可在屏幕旋转、Activity 重建时恢复当前标签。
    var selectedTab by rememberSaveable { mutableStateOf("home") }
    // 顺序与 BaseBottomBar 的按钮一致。下标从 0 开始，第三项设置对应 2。
    val tabs = remember { listOf("home", "profile", "settings", "mine") }
    val view = LocalView.current
    // 即使标签容器保留了之前的内容函数，执行它时也能读到最新设置。
    val currentSettings by rememberUpdatedState(settings)

    Box(modifier = Modifier.fillMaxSize().background(MiuixTheme.colorScheme.surface)) {
        TabContainer(selectedTab = selectedTab, modifier = Modifier.fillMaxSize()) {
            Tab(tab = "home", eager = false) { HomePage() }
            Tab(tab = "profile", eager = false) { LoadState() }
            Tab(tab = "settings", eager = false) {
                // 设置传给页面，页面的修改通过同一个回调传回 MainActivity。
                SettingsPage(settings = currentSettings, onChange = onChange)
            }
            Tab(tab = "mine", eager = false) {}
        }
        BaseBottomBar(
            selectedIndex = tabs.indexOf(selectedTab),
            onSelect = { index ->
                val nextTab = tabs[index]
                // 重复点击当前标签时不振动。系统也会检查设备的触感反馈设置。
                if (selectedTab != nextTab && settings.tabHaptics) {
                    view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                }
                selectedTab = nextTab
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScenePreview() {
    AppTheme { MainScene(AppSettings()) {} }
}
