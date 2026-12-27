package com.czj.compose.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.glass.GlassNavigationBar
import top.yukonga.miuix.kmp.glass.GlassNavigationItem
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Contacts
import top.yukonga.miuix.kmp.icon.symbol.HomeScreen
import top.yukonga.miuix.kmp.icon.symbol.Settings
import top.yukonga.miuix.kmp.symbol.SymbolWeights
import top.yukonga.miuix.kmp.symbol.toImageVector

@Composable
fun BaseBottomBar(
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val weight = SymbolWeights.Regular
    // 这里只定义按钮的外观。哪个页面正在显示，由 MainScene 统一管理。
    val items = listOf(
        GlassNavigationItem(icon = MiuixIcons.Symbol.HomeScreen.toImageVector(weight), label = "首页"),
        GlassNavigationItem(icon = MiuixIcons.Symbol.Contacts.toImageVector(weight), label = "联系人"),
        GlassNavigationItem(icon = MiuixIcons.Symbol.Settings.toImageVector(weight), label = "设置"),
        GlassNavigationItem(icon = MiuixIcons.Symbol.Contacts.toImageVector(weight), label = "我的")
    )
    GlassNavigationBar(
        items = items,
        selectedIndex = selectedIndex,
        // 用户点击时，导航栏把按钮下标传给 MainScene 的 onSelect。
        onSelect = { index -> onSelect(index) },
        modifier = modifier.padding(horizontal = 10.dp),
        backdrop = null
    )
}
