package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

data class NavigationTabItem(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val badgeCount: Int = 0
)

@Composable
fun MarsaBottomBar(
    currentScreen: String,
    onTabSelected: (String) -> Unit,
    ordersCount: Int = 0,
    chatUnreadCount: Int = 1,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        NavigationTabItem("home", "الرئيسية", Icons.Filled.Home, Icons.Outlined.Home),
        NavigationTabItem("orders", "طلباتي", Icons.Filled.ReceiptLong, Icons.Outlined.ReceiptLong, badgeCount = ordersCount),
        NavigationTabItem("wallet", "المحفظة", Icons.Filled.AccountBalanceWallet, Icons.Outlined.AccountBalanceWallet),
        NavigationTabItem("chat", "المحادثات", Icons.Filled.ChatBubble, Icons.Outlined.ChatBubbleOutline, badgeCount = chatUnreadCount),
        NavigationTabItem("profile", "حسابي", Icons.Filled.Person, Icons.Outlined.Person)
    )

    NavigationBar(
        modifier = modifier
            .fillMaxWidth()
            .shadow(12.dp, shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
            .navigationBarsPadding(),
        containerColor = MarsaWhite,
        tonalElevation = 8.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        items.forEach { item ->
            val isSelected = currentScreen == item.route

            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabSelected(item.route) },
                icon = {
                    BadgedBox(
                        badge = {
                            if (item.badgeCount > 0) {
                                Badge(
                                    containerColor = MarsaTurquoise,
                                    contentColor = MarsaNavy
                                ) {
                                    Text(
                                        text = item.badgeCount.toString(),
                                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp)
                                    )
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.title,
                            tint = if (isSelected) MarsaNavy else TextMuted
                        )
                    }
                },
                label = {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 11.sp,
                            color = if (isSelected) MarsaNavy else TextMuted
                        )
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MarsaNavy,
                    selectedTextColor = MarsaNavy,
                    unselectedIconColor = TextMuted,
                    unselectedTextColor = TextMuted,
                    indicatorColor = Color(0xFFE8F8F6)
                )
            )
        }
    }
}
