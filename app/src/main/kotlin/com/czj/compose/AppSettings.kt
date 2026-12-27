package com.czj.compose

import android.content.SharedPreferences
import androidx.compose.ui.graphics.Color

// enum class 把可选值列出来，显示模式只能从下面三项中选一项。
// label 是页面上的中文，name 是保存到手机的名称，例如 DARK。
enum class ThemeMode(val label: String) {
    SYSTEM("跟随系统"),
    LIGHT("浅色"),
    DARK("深色")
}

// 每种主题色都有浅色和深色两个版本。0xFF246BE5 中，FF 表示完全不透明，
// 后面的 24、6B、E5 分别表示红、绿、蓝三个通道的数值。
enum class Accent(val label: String, val light: Color, val dark: Color) {
    BLUE("蓝色", Color(0xFF246BE5), Color(0xFF498AFF)),
    GREEN("青绿", Color(0xFF00856E), Color(0xFF18A88E)),
    PURPLE("紫色", Color(0xFF7751CE), Color(0xFF9975ED)),
    ROSE("玫红", Color(0xFFC33869), Color(0xFFE55A88)),
    RED("朱红", Color(0xFFCF3434), Color(0xFFF45B55)),
    ORANGE("橙色", Color(0xFFC45907), Color(0xFFEF8235)),
    GOLD("琥珀", Color(0xFFA77100), Color(0xFFD9A32A)),
    LEAF("草绿", Color(0xFF47832A), Color(0xFF76B54E)),
    CYAN("湖蓝", Color(0xFF007E9F), Color(0xFF20A8CE)),
    INDIGO("靛蓝", Color(0xFF494BBF), Color(0xFF7D83EF)),
    COCOA("咖啡", Color(0xFF895B43), Color(0xFFBE8C70)),
    SLATE("岩灰", Color(0xFF576778), Color(0xFF8F9FB0));

    fun color(isDark: Boolean) = if (isDark) dark else light
}

// 一份设置包含三个值。AppSettings() 使用下面的默认值。
// data class 自动生成 copy()，可以只替换一个值，同时保留另外两个。
data class AppSettings(
    val mode: ThemeMode = ThemeMode.SYSTEM,
    val accent: Accent = Accent.BLUE,
    val tabHaptics: Boolean = false
) {
    fun save(prefs: SharedPreferences) {
        // 三项一起提交。apply() 立即更新内存，随后异步写入本地文件。
        prefs.edit()
            .putString("mode", mode.name)
            .putString("accent", accent.name)
            .putBoolean("tab_haptics", tabHaptics)
            .apply()
    }

    // 有了 companion object，启动时可以直接调用 AppSettings.load(prefs)。
    companion object {
        fun load(prefs: SharedPreferences): AppSettings {
            val defaults = AppSettings()
            val values = prefs.all

            // entries 包含所有选项。find 会逐个查找，没找到就返回 null。
            // 按名称匹配，所以调整颜色的显示顺序不会改变用户原来的选择。
            val savedMode = ThemeMode.entries.find { mode ->
                mode.name == values["mode"]
            }
            val savedAccent = Accent.entries.find { accent ->
                accent.name == values["accent"]
            }

            // as? 是安全类型转换。值缺失或类型不对时，结果为 null。
            val savedHaptics = values["tab_haptics"] as? Boolean

            // ?: 表示左边为 null 时使用右边的默认值，首次启动就会走这里。
            return AppSettings(
                mode = savedMode ?: defaults.mode,
                accent = savedAccent ?: defaults.accent,
                tabHaptics = savedHaptics ?: defaults.tabHaptics
            )
        }
    }
}
