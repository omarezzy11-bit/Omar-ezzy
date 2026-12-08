package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ActiveRide
import com.example.model.RideClass
import com.example.model.RideStatus
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.components.MarsaSecondaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RidesScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onSelectRideClass: (RideClass) -> Unit,
    onRequestRide: (String, String) -> Unit,
    onCancelRide: () -> Unit,
    onChatWithDriver: () -> Unit,
    modifier: Modifier = Modifier
) {
    var pickupText by remember { mutableStateOf(uiState.ridePickupText) }
    var dropoffText by remember { mutableStateOf(uiState.rideDropoffText) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "مشاوير مرسى",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "سيارات مريحة وسائقون معتمدون",
                            style = MaterialTheme.typography.bodySmall.copy(color = MarsaAqua, fontSize = 11.sp)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "رجوع", tint = MarsaWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MarsaNavy)
            )
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // 1. Simulated Live Interactive Map Canvas
            SimulatedMapCanvas(
                modifier = Modifier.fillMaxSize(),
                hasActiveDriver = uiState.activeRide?.driver != null
            )

            // 2. Overlay Bottom Panel: Ride Booking or Active Ride Tracking
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .background(MarsaWhite)
                    .padding(20.dp)
            ) {
                if (uiState.activeRide == null && !uiState.isSearchingRide) {
                    // Ride Booking Controls
                    Text(
                        text = "اختر وجهة المشوار",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Location inputs
                    OutlinedTextField(
                        value = pickupText,
                        onValueChange = { pickupText = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("نقطة الانطلاق") },
                        leadingIcon = { Icon(imageVector = Icons.Default.TripOrigin, contentDescription = null, tint = MarsaTurquoise) },
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = dropoffText,
                        onValueChange = { dropoffText = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("الوجهة المقصودة") },
                        leadingIcon = { Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = StateError) },
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "فئة وسيلة النقل",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Ride Class horizontal choices
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(RideClass.values().toList()) { rClass ->
                            val isSelected = rClass == uiState.selectedRideClass
                            val estimatedPrice = rClass.baseFare + (rClass.ratePerKm * 6.5)

                            Card(
                                modifier = Modifier
                                    .width(130.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onSelectRideClass(rClass) },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) Color(0xFFE8F8F6) else MarsaLightGray
                                ),
                                border = if (isSelected) androidx.compose.foundation.BorderStroke(1.5.dp, MarsaTurquoise) else null
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Icon(
                                        imageVector = when(rClass) {
                                            RideClass.SCOOTER -> Icons.Default.TwoWheeler
                                            RideClass.CARGO -> Icons.Default.LocalShipping
                                            else -> Icons.Default.DirectionsCar
                                        },
                                        contentDescription = null,
                                        tint = if (isSelected) MarsaPetroleum else TextSecondary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(text = rClass.titleArabic, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = if (isSelected) MarsaNavy else TextPrimary))
                                    Text(text = "%,.0f ر.ي".format(estimatedPrice), style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = MarsaPetroleum))
                                    Text(text = rClass.capacity, style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, color = TextMuted))
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    MarsaPrimaryButton(
                        text = "طلب الكابتن الآن (%,.0f ر.ي)".format(uiState.selectedRideClass.baseFare + (uiState.selectedRideClass.ratePerKm * 6.5)),
                        onClick = { onRequestRide(pickupText, dropoffText) },
                        icon = Icons.Default.DirectionsCar,
                        backgroundColor = MarsaNavy
                    )
                } else if (uiState.isSearchingRide) {
                    // Searching Radar Screen
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator(color = MarsaTurquoise, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "جاري البحث عن أقرب كابتن متاح...",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                        )
                        Text(
                            text = "نطاق البحث: 2 كم حول موقعك",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        MarsaSecondaryButton(
                            text = "إلغاء الطلب",
                            onClick = onCancelRide
                        )
                    }
                } else if (uiState.activeRide != null) {
                    // Active Ride Tracking Panel
                    val ride = uiState.activeRide
                    val driver = ride.driver

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = ride.status.titleArabic,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaTurquoise)
                            )
                            Text(
                                text = "الوصول المتوقع: ${driver?.etaMinutes ?: 4} دقائق",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFE8F8F6)
                        ) {
                            Text(
                                text = "%,.0f ر.ي".format(ride.estimatedFare),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    if (driver != null) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MarsaLightGray)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(MarsaPetroleum),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = MarsaWhite)
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = driver.name, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "${driver.carModel} • ${driver.carColor}", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                                    Text(text = "لوحة: ${driver.plateNumber}", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    IconButton(
                                        onClick = onChatWithDriver,
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(CircleShape)
                                            .background(MarsaTurquoise)
                                    ) {
                                        Icon(imageVector = Icons.Default.Chat, contentDescription = "محادثة", tint = MarsaNavy, modifier = Modifier.size(18.dp))
                                    }
                                    IconButton(
                                        onClick = { /* phone call */ },
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(CircleShape)
                                            .background(MarsaNavy)
                                    ) {
                                        Icon(imageVector = Icons.Default.Phone, contentDescription = "اتصال", tint = MarsaWhite, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onCancelRide,
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFEE2E2))
                        ) {
                            Text("إلغاء المشوار", color = StateError, fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = { /* SOS trigger */ },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = StateError)
                        ) {
                            Icon(imageVector = Icons.Default.Shield, contentDescription = null, tint = MarsaWhite, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("طوارئ SOS", color = MarsaWhite, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SimulatedMapCanvas(
    modifier: Modifier = Modifier,
    hasActiveDriver: Boolean = false
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 18f,
        targetValue = 36f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseRadius"
    )

    Canvas(modifier = modifier.background(Color(0xFFE9ECEF))) {
        val w = size.width
        val h = size.height

        // Draw simulated roads and city grid lines
        drawLine(
            color = Color(0xFFCED4DA),
            start = Offset(0f, h * 0.35f),
            end = Offset(w, h * 0.35f),
            strokeWidth = 24f
        )
        drawLine(
            color = Color(0xFFCED4DA),
            start = Offset(0f, h * 0.55f),
            end = Offset(w, h * 0.55f),
            strokeWidth = 32f
        )
        drawLine(
            color = Color(0xFFCED4DA),
            start = Offset(w * 0.45f, 0f),
            end = Offset(w * 0.45f, h),
            strokeWidth = 28f
        )
        drawLine(
            color = Color(0xFFCED4DA),
            start = Offset(w * 0.8f, 0f),
            end = Offset(w * 0.8f, h),
            strokeWidth = 20f
        )

        // Route path between pickup & dropoff
        val pickupOffset = Offset(w * 0.35f, h * 0.42f)
        val dropoffOffset = Offset(w * 0.75f, h * 0.28f)

        drawLine(
            color = MarsaTurquoise,
            start = pickupOffset,
            end = dropoffOffset,
            strokeWidth = 8f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 15f), 0f)
        )

        // Pickup point with pulsing radar circle
        drawCircle(
            color = MarsaTurquoise.copy(alpha = 0.3f),
            radius = pulseRadius,
            center = pickupOffset
        )
        drawCircle(
            color = MarsaPetroleum,
            radius = 12f,
            center = pickupOffset
        )

        // Dropoff destination pin
        drawCircle(
            color = StateError,
            radius = 14f,
            center = dropoffOffset
        )

        // Driver car icon if active
        if (hasActiveDriver) {
            val driverOffset = Offset(w * 0.48f, h * 0.37f)
            drawCircle(
                color = MarsaNavy,
                radius = 16f,
                center = driverOffset
            )
            drawCircle(
                color = MarsaAqua,
                radius = 6f,
                center = driverOffset
            )
        }
    }
}
