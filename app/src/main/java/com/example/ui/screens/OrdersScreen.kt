package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.OrderStatus
import com.example.model.ServiceType
import com.example.model.UnifiedOrder
import com.example.state.MarsaUiState
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.OrderStatusBadge
import com.example.ui.components.ServiceBadge
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onOrderClick: (UnifiedOrder) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf<ServiceType?>(null) }

    val filteredOrders = remember(selectedFilter, uiState.orders) {
        if (selectedFilter == null) {
            uiState.orders
        } else {
            uiState.orders.filter { it.serviceType == selectedFilter }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "سجل الطلبات والحجوزات الموحد",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "متابعة شاملة لجميع معاملاتك عبر منصة مرسى",
                            style = MaterialTheme.typography.bodySmall.copy(color = MarsaAqua, fontSize = 11.sp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MarsaNavy)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MarsaLightGray)
        ) {
            // Service Filter Chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedFilter == null,
                        onClick = { selectedFilter = null },
                        label = { Text("جميع الطلبات (${uiState.orders.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MarsaNavy,
                            selectedLabelColor = MarsaWhite
                        )
                    )
                }
                items(ServiceType.values().toList()) { service ->
                    val count = uiState.orders.count { it.serviceType == service }
                    FilterChip(
                        selected = selectedFilter == service,
                        onClick = { selectedFilter = service },
                        label = { Text("${service.titleArabic} ($count)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MarsaNavy,
                            selectedLabelColor = MarsaWhite
                        )
                    )
                }
            }

            // Orders list
            if (filteredOrders.isEmpty()) {
                EmptyStateCard(
                    title = "لا توجد طلبات في هذا القسم",
                    description = "ابدأ بطلب أي خدمة من منصة مرسى وستظهر كافة تفاصيلها هنا",
                    icon = Icons.Default.ReceiptLong
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredOrders) { order ->
                        UnifiedOrderCard(
                            order = order,
                            onClick = { onOrderClick(order) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun UnifiedOrderCard(
    order: UnifiedOrder,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ServiceBadge(serviceType = order.serviceType)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = order.trackingCode,
                        style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                    )
                }
                OrderStatusBadge(status = order.status)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = order.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
            )

            Text(
                text = "المزود: ${order.providerName} • ${order.date}",
                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "📦 ${order.itemsSummary}",
                style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("الإجمالي الكلي", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                    Text(
                        text = "%,.0f ر.ي".format(order.totalAmount),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFE8F8F6)
                ) {
                    Text(
                        text = "تتبع الطلب ←",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MarsaPetroleum,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}
