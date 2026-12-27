package com.czj.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.core.view.WindowCompat
import com.czj.compose.ui.pages.MainScene
import com.czj.compose.ui.theme.AppTheme
import com.czj.compose.ui.theme.isDark

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 打开本应用私有的设置文件。读写时使用同一个文件名。
        val prefs = getSharedPreferences("app_settings", MODE_PRIVATE)
        setContent {
            // ① 首次进入时读取设置。remember 在重组时复用这个状态对象。
            // mutableStateOf 让 Compose 跟踪哪些界面读了设置。
            // by 让我们直接读写 settings，省去每次写 settings.value。
            var settings by remember {
                mutableStateOf(AppSettings.load(prefs))
            }

            // ② 根据用户选择和系统外观，判断当前应该使用哪套颜色。
            val dark = settings.mode.isDark()
            // SideEffect 在组合成功提交后执行，用来同步 Compose 之外的系统栏。
            // 浅色背景需要深色图标，所以这里传入 !dark。
            SideEffect {
                val bars = WindowCompat.getInsetsController(window, window.decorView)
                bars.isAppearanceLightStatusBars = !dark
                bars.isAppearanceLightNavigationBars = !dark
            }

            // ③ 把当前设置传给子页面。沿着 MainScene 可以找到 SettingsPage。
            AppTheme(dark = dark, accent = settings.accent) {
                MainScene(settings) { updated ->
                    // ④ 用户点选新颜色后，设置页通过 onChange 把新设置传回这里。
                    // 赋值会让读取了该状态的界面按需重组，主题色随之改变。
                    settings = updated

                    // remember 只在当前组合中保留状态，下次启动要靠本地文件恢复。
                    updated.save(prefs)
                }
            }
        }
    }
}
