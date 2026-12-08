package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ServiceType
import com.example.ui.theme.*

@Composable
fun ServiceGrid(
    onServiceClick: (ServiceType) -> Unit,
    modifier: Modifier = Modifier
) {
    val services = listOf(
        ServiceType.SHOPPING,
        ServiceType.FOOD,
        ServiceType.RIDES,
        ServiceType.HOTELS,
        ServiceType.WEDDINGS,
        ServiceType.WHOLESALE,
        ServiceType.USED,
        ServiceType.DELIVERY
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        // Grid with 4 columns x 2 rows
        for (row in 0 until 2) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (col in 0 until 4) {
                    val index = row * 4 + col
                    if (index < services.size) {
                        val service = services[index]
                        ServiceItemCard(
                            service = service,
                            onClick = { onServiceClick(service) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ServiceItemCard(
    service: ServiceType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .aspectRatio(0.88f)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor.copy(alpha = 0.7f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Icon container with service-specific accent tint
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(service.accentColor.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = getServiceIcon(service),
                    contentDescription = service.titleArabic,
                    tint = service.accentColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = service.titleArabic,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = TextPrimary
                ),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = when (service) {
                    ServiceType.SHOPPING -> "متاجر"
                    ServiceType.FOOD -> "مطاعم"
                    ServiceType.RIDES -> "مشاوير"
                    ServiceType.HOTELS -> "إقامة"
                    ServiceType.WEDDINGS -> "مناسبات"
                    ServiceType.WHOLESALE -> "B2B"
                    ServiceType.USED -> "مبوبة"
                    ServiceType.DELIVERY -> "طرود"
                    else -> ""
                },
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 10.sp,
                    color = TextMuted
                ),
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

fun getServiceIcon(service: ServiceType): ImageVector {
    return when (service) {
        ServiceType.SHOPPING -> Icons.Default.ShoppingBag
        ServiceType.FOOD -> Icons.Default.Restaurant
        ServiceType.RIDES -> Icons.Default.DirectionsCar
        ServiceType.HOTELS -> Icons.Default.Hotel
        ServiceType.WEDDINGS -> Icons.Default.Celebration
        ServiceType.WHOLESALE -> Icons.Default.Inventory2
        ServiceType.USED -> Icons.Default.Autorenew
        ServiceType.DELIVERY -> Icons.Default.TwoWheeler
        ServiceType.WALLET -> Icons.Default.AccountBalanceWallet
    }
}
