package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.model.AppRole
import com.example.model.UserAddress
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    uiState: MarsaUiState,
    onRoleChange: (AppRole) -> Unit,
    onAddressClick: () -> Unit,
    onNavigateToSupport: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showRoleDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "الملف الشخصي وحسابي",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "عضوية مرسى الذهبية VIP",
                            style = MaterialTheme.typography.bodySmall.copy(color = MarsaAqua, fontSize = 11.sp)
                        )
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
            // User Header Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(MarsaNavy),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = MarsaWhite, modifier = Modifier.size(32.dp))
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = uiState.currentUser.name, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                            Text(text = uiState.currentUser.phone, style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                            Text(text = uiState.currentUser.email, style = MaterialTheme.typography.bodySmall.copy(color = TextMuted))
                        }
                    }
                }
            }

            // Role Switcher Card (Customer / Partner / Driver / Admin)
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showRoleDialog = true },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F8F6)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MarsaTurquoise)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.SwapHoriz, contentDescription = null, tint = MarsaPetroleum)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text("تبديل واجهة التطبيق والمسؤوليات", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                                Text("الوضع النشط حالياً: ${uiState.currentRole.titleArabic}", style = MaterialTheme.typography.bodySmall.copy(color = MarsaPetroleum, fontWeight = FontWeight.Bold))
                            }
                        }
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = MarsaPetroleum)
                    }
                }
            }

            // Loyalty Rewards Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaNavy)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("برنامج مكافآت مرسى ريواردز", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaWhite))
                            Surface(shape = RoundedCornerShape(8.dp), color = MarsaAqua.copy(alpha = 0.2f)) {
                                Text(
                                    text = uiState.currentUser.tier.titleArabic,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    style = MaterialTheme.typography.labelSmall.copy(color = MarsaAqua, fontWeight = FontWeight.Bold)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("النقاط المتراكمة: ${uiState.currentUser.rewardPoints} نقطة", style = MaterialTheme.typography.headlineSmall.copy(color = MarsaWhite, fontWeight = FontWeight.Bold))
                        Text(text = "ميزة العضوية: ${uiState.currentUser.tier.perk}", style = MaterialTheme.typography.bodySmall.copy(color = MarsaLightGray.copy(alpha = 0.8f)))
                    }
                }
            }

            // Address Management
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onAddressClick() },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = MarsaPetroleum)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text("العناوين المسجلة (${uiState.savedAddresses.size})", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                Text("${uiState.selectedAddress.title}: ${uiState.selectedAddress.district}", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                            }
                        }
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = TextMuted)
                    }
                }
            }

            // Support & Help Center
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToSupport() },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.HeadsetMic, contentDescription = null, tint = MarsaPetroleum)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text("مركز الدعم الفني والعناية بالعملاء", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                Text("مساعدة 24/7 وبلاغات التذاكر", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                            }
                        }
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = TextMuted)
                    }
                }
            }
        }
    }

    // Role Selection Dialog
    if (showRoleDialog) {
        AlertDialog(
            onDismissRequest = { showRoleDialog = false },
            title = { Text("اختر واجهة المنصة للتشغيل", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppRole.values().forEach { role ->
                        val isSelected = role == uiState.currentRole
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onRoleChange(role)
                                    showRoleDialog = false
                                },
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) Color(0xFFE8F8F6) else MarsaLightGray,
                            border = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, MarsaTurquoise) else null
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = when(role) {
                                        AppRole.CUSTOMER -> Icons.Default.Person
                                        AppRole.PARTNER -> Icons.Default.Storefront
                                        AppRole.DRIVER -> Icons.Default.DirectionsCar
                                        AppRole.ADMIN -> Icons.Default.AdminPanelSettings
                                    },
                                    contentDescription = null,
                                    tint = if (isSelected) MarsaPetroleum else TextSecondary
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(text = role.titleArabic, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                                    Text(
                                        text = when(role) {
                                            AppRole.CUSTOMER -> "تصفح وشراء وطلب كافة الخدمات"
                                            AppRole.PARTNER -> "لوحة تحكم التاجر وقبول الطلبات والمنتجات"
                                            AppRole.DRIVER -> "لوحة المندوب والكابتن واستقبال المشاوير"
                                            AppRole.ADMIN -> "مراقبة العمليات ومقاييس النظام الموحد"
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {}
        )
    }
}
