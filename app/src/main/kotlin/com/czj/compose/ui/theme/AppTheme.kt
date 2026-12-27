package com.czj.compose.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import com.czj.compose.Accent
import com.czj.compose.ThemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.darkColorScheme
import top.yukonga.miuix.kmp.theme.lightColorScheme

// 这是 ThemeMode 的扩展函数。调用 settings.mode.isDark() 时，this 就是当前模式。
// 只有选择“跟随系统”时，才需要读取系统的深色模式。
@Composable
fun ThemeMode.isDark() = when (this) {
    ThemeMode.SYSTEM -> isSystemInDarkTheme()
    ThemeMode.LIGHT -> false
    ThemeMode.DARK -> true
}

@Composable
fun AppTheme(
    dark: Boolean = isSystemInDarkTheme(),
    accent: Accent = Accent.BLUE,
    content: @Composable () -> Unit
) {
    // 先选出主题色在当前模式下的色值，再用它替换 Miuix 调色板里的主色。
    val color = accent.color(dark)
    val colors = if (dark) {
        darkColorScheme(primary = color, primaryVariant = color)
    } else {
        lightColorScheme(primary = color, primaryVariant = color)
    }
    // content 是调用 AppTheme 时花括号里的界面，里面的组件可以读取这套颜色。
    MiuixTheme(colors = colors, content = content)
}
