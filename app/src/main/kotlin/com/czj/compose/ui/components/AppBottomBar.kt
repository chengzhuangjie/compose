package com.czj.compose.ui.components

import androidx.compose.runtime.Composable
import top.yukonga.miuix.kmp.basic.NavigationBar
import top.yukonga.miuix.kmp.basic.NavigationBarItem
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Contacts
import top.yukonga.miuix.kmp.icon.symbol.HomeScreen
import top.yukonga.miuix.kmp.icon.symbol.Settings
import top.yukonga.miuix.kmp.symbol.SymbolWeights
import top.yukonga.miuix.kmp.symbol.toImageVector

@Composable
fun AppBottomBar(
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    val items = listOf("首页", "我的", "设置")
    val icons = listOf(
        MiuixIcons.Symbol.HomeScreen.toImageVector(SymbolWeights.Regular),
        MiuixIcons.Symbol.Contacts.toImageVector(SymbolWeights.Regular),
        MiuixIcons.Symbol.Settings.toImageVector(SymbolWeights.Regular)
    )

    NavigationBar(showDivider = true) {
        items.forEachIndexed { index, label ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { onSelect(index) },
                icon = icons[index],
                label = label,
                enabled = true
            )
        }
    }
}
