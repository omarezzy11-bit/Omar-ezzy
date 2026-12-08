package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.model.DeliveryPackageType
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeliveryScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onRequestDelivery: (String, String, DeliveryPackageType, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var pickupAddress by remember { mutableStateOf(uiState.deliveryPickup) }
    var dropoffAddress by remember { mutableStateOf(uiState.deliveryDropoff) }
    var selectedPackageType by remember { mutableStateOf(uiState.selectedDeliveryType) }
    var recipientName by remember { mutableStateOf("عبدالله الهتار") }
    var recipientPhone by remember { mutableStateOf("772345678") }

    val estimatedPrice = selectedPackageType.basePrice + (4.8 * 80.0)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "خدمة التوصيل السريع والطرود",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "إرسال واستلام أي طرد أو مستند خلال دقائق",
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
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MarsaLightGray),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Location points card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "عناوين الاستلام والتسليم", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = pickupAddress,
                            onValueChange = { pickupAddress = it },
                            label = { Text("عنوان الاستلام (من أين؟)") },
                            leadingIcon = { Icon(imageVector = Icons.Default.TripOrigin, contentDescription = null, tint = MarsaTurquoise) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = dropoffAddress,
                            onValueChange = { dropoffAddress = it },
                            label = { Text("عنوان التسليم (إلى أين؟)") },
                            leadingIcon = { Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = StateError) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )
                    }
                }
            }

            // Package Type Selection
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "نوع الشحنة أو الطرد", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Spacer(modifier = Modifier.height(10.dp))

                        DeliveryPackageType.values().forEach { pType ->
                            val isSelected = pType == selectedPackageType
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable { selectedPackageType = pType },
                                shape = RoundedCornerShape(10.dp),
                                color = if (isSelected) Color(0xFFE8F8F6) else MarsaLightGray,
                                border = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, MarsaTurquoise) else null
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        RadioButton(
                                            selected = isSelected,
                                            onClick = { selectedPackageType = pType },
                                            colors = RadioButtonDefaults.colors(selectedColor = MarsaTurquoise)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(text = pType.titleArabic, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                                    }
                                    Text(text = "تبدأ من %,.0f ر.ي".format(pType.basePrice), style = MaterialTheme.typography.labelMedium.copy(color = MarsaPetroleum, fontWeight = FontWeight.Bold))
                                }
                            }
                        }
                    }
                }
            }

            // Recipient Details
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "بيانات المستلم", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = recipientName,
                            onValueChange = { recipientName = it },
                            label = { Text("اسم الشخص المستلم") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = recipientPhone,
                            onValueChange = { recipientPhone = it },
                            label = { Text("رقم هاتف المستلم (لإرسال رمز OTP)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // Price Breakdown & Order
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F8F6))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("تكلفة التوصيل التقديرية (4.8 كم):", style = MaterialTheme.typography.bodyMedium)
                            Text("%,.0f ر.ي".format(estimatedPrice), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        MarsaPrimaryButton(
                            text = "طلب مندوب التوصيل الفوري",
                            onClick = {
                                onRequestDelivery(pickupAddress, dropoffAddress, selectedPackageType, recipientName, recipientPhone)
                            },
                            icon = Icons.Default.TwoWheeler,
                            backgroundColor = MarsaNavy
                        )
                    }
                }
            }
        }
    }
}
