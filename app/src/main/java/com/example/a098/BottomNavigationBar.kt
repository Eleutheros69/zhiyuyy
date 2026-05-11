package com.example.lanmusicplayer.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.lanmusicplayer.Screen

@Composable
fun BottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        tonalElevation = 8.dp,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        // 使用 Triple 而不是嵌套 Pair，解决解构问题
        val items = listOf(
            Triple(Screen.Discover, Icons.Default.Home, "发现"),
            Triple(Screen.Library, Icons.Default.LibraryMusic, "我的"),
            Triple(Screen.Devices, Icons.Default.Devices, "设备")
        )

        items.forEach { (screen, icon, label) ->
            val selected = currentRoute == screen.route
            val animatedColor by animateColorAsState(
                targetValue = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                label = "nav_color"
            )

            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(screen.route) },
                icon = {
                    Icon(
                        imageVector = icon,   // icon 是 ImageVector 类型
                        contentDescription = label,
                        tint = animatedColor
                    )
                },
                label = {
                    Text(
                        text = label,
                        color = animatedColor
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}