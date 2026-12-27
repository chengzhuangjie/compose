package com.czj.compose.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.czj.compose.Accent
import com.czj.compose.AppSettings
import com.czj.compose.R
import com.czj.compose.ThemeMode
import com.czj.compose.ui.theme.isDark
import top.yukonga.miuix.kmp.basic.*

// settings 是当前设置。onChange 是一个函数，接收一份新设置，不需要返回结果。
// 本页负责展示和响应点击。更新状态、保存到手机的代码在 MainActivity 中。
@Composable
fun SettingsPage(settings: AppSettings, onChange: (AppSettings) -> Unit) {
    Scaffold(topBar = { SmallTopAppBar("设置") }) { insets ->
        // insets 是 Scaffold 给内容预留的边距，避免第一行被标题栏挡住。
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(insets)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            DisplayModeSection(settings.mode) { mode ->
                onChange(settings.copy(mode = mode))
            }

            AccentSection(settings.accent, settings.mode.isDark()) { accent ->
                // 例如点击“朱红”，这里的 accent 就是 Accent.RED。
                // copy 只换主题色，原来的显示模式和振动开关保持不变。
                val newSettings = settings.copy(accent = accent)
                onChange(newSettings)
            }

            HapticsSection(settings.tabHaptics) { enabled ->
                onChange(settings.copy(tabHaptics = enabled))
            }

            AboutSection()
            // 给悬浮导航栏留出滚动空间。
            Spacer(Modifier.navigationBarsPadding().height(112.dp))
        }
    }
}

// private 表示这个函数只在当前文件里使用。
@Composable
private fun DisplayModeSection(current: ThemeMode, onSelect: (ThemeMode) -> Unit) {
    SmallTitle("显示模式")
    Card(modifier = Modifier.fillMaxWidth().selectableGroup()) {
        for (mode in ThemeMode.entries) {
            val selected = current == mode
            // 整行都能点击，所以右侧单选按钮只显示状态，不再单独处理点击。
            BasicComponent(
                title = mode.label,
                modifier = Modifier.selectable(selected, role = Role.RadioButton) {
                    onSelect(mode)
                },
                endActions = { RadioButton(selected = selected, onClick = null) }
            )
        }
    }
}

@Composable
private fun AccentSection(current: Accent, dark: Boolean, onSelect: (Accent) -> Unit) {
    SmallTitle("主题色 · " + current.label)
    Card(modifier = Modifier.fillMaxWidth()) {
        // selectableGroup 让无障碍服务知道，三行颜色属于同一组单选项。
        Column(Modifier.selectableGroup()) {
            // chunked(4) 按顺序每四个分一组。外层循环画行，内层循环画色块。
            for (row in Accent.entries.chunked(4)) {
                Row(Modifier.fillMaxWidth()) {
                    for (accent in row) {
                        AccentOption(
                            accent = accent,
                            dark = dark,
                            selected = accent == current,
                            // 同一行中每个色块的权重相同，平分可用宽度。
                            modifier = Modifier.weight(1f),
                            onClick = { onSelect(accent) }
                        )
                    }
                }
            }
        }
    }
}

// 一个选项只负责画自己的圆点和名称。是否选中由上层传入，避免多个色块同时选中。
@Composable
private fun AccentOption(
    accent: Accent,
    dark: Boolean,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Column(
        // selectable 放在 padding 前面，圆点周围的留白也可以点击。
        modifier = modifier
            .selectable(selected, role = Role.RadioButton, onClick = onClick)
            .padding(vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Box 允许子组件叠放。选中时，在彩色圆点中央再画一个小白圆。
        Box(
            modifier = Modifier.size(34.dp).background(accent.color(dark), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            if (selected) {
                Box(Modifier.size(14.dp).background(Color.White, CircleShape))
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(accent.label)
    }
}

@Composable
private fun HapticsSection(enabled: Boolean, onToggle: (Boolean) -> Unit) {
    SmallTitle("交互")
    Card(modifier = Modifier.fillMaxWidth()) {
        // toggleable 把切换后的布尔值传给 onToggle，实际振动发生在 MainScene。
        BasicComponent(
            title = "切换标签时振动",
            summary = "遵循系统触感反馈设置",
            modifier = Modifier.toggleable(enabled, role = Role.Switch, onValueChange = onToggle),
            endActions = { Switch(checked = enabled, onCheckedChange = null) }
        )
    }
}

@Composable
private fun AboutSection() {
    // 从已安装的应用信息读取版本号，升级版本时不用手动修改页面文字。
    val context = LocalContext.current
    val version = remember(context) {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName.orEmpty()
    }
    SmallTitle("关于")
    Card(modifier = Modifier.fillMaxWidth()) {
        BasicComponent(title = stringResource(R.string.app_name), summary = "版本 " + version)
    }
}
