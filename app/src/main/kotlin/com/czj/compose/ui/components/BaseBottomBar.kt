package com.czj.compose.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.glass.GlassNavigationBar
import top.yukonga.miuix.kmp.glass.GlassNavigationItem
import top.yukonga.miuix.kmp.icon.MiuixIcons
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
    val items = listOf(
        GlassNavigationItem(
            icon = MiuixIcons.Symbol.HomeScreen.toImageVector(SymbolWeights.Regular),
            label = "首页"
        ),
        GlassNavigationItem(
            icon = MiuixIcons.Symbol.Settings.toImageVector(SymbolWeights.Regular),
            label = "设置"
        ),
        GlassNavigationItem(
            icon = MiuixIcons.Symbol.Settings.toImageVector(SymbolWeights.Regular),
            label = "设置"
        ),
        GlassNavigationItem(
            icon = MiuixIcons.Symbol.Settings.toImageVector(SymbolWeights.Regular),
            label = "设置"
        )
    )

    GlassNavigationBar(
        items = items,
        selectedIndex = selectedIndex,
        onSelect = { onSelect(it) },
        modifier = modifier.padding(horizontal = 10.dp),
        backdrop = null  // 如果报类型错误，看下面
    )
}
