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
import com.example.model.AppRole
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriverPortalScreen(
    uiState: MarsaUiState,
    onToggleOnline: () -> Unit,
    onAcceptRide: () -> Unit,
    onSwitchRole: (AppRole) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "بوابة الكابتن والمندوب | MARSA Captain",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "الكابتن: محمد ناصر (تويوتا كورولا ص 48921)",
                            style = MaterialTheme.typography.bodySmall.copy(color = MarsaAqua, fontSize = 11.sp)
                        )
                    }
                },
                actions = {
                    TextButton(onClick = { onSwitchRole(AppRole.CUSTOMER) }) {
                        Text("واجهة العميل", color = MarsaAqua, fontWeight = FontWeight.Bold)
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
            // Online/Offline Status Switch
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (uiState.isDriverOnline) Color(0xFFDCFCE7) else Color(0xFFFEE2E2)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(if (uiState.isDriverOnline) StateSuccess else StateError)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = if (uiState.isDriverOnline) "أنت متصل الآن ومستعد لاستقبال المشاوير" else "أنت غير متصل حالياً",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                                )
                                Text(
                                    text = if (uiState.isDriverOnline) "يتم استقبال طلبات التوصيل والنقل تلقائياً" else "انقر للاتصال واستقبال الطلبات",
                                    style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                                )
                            }
                        }
                        Switch(
                            checked = uiState.isDriverOnline,
                            onCheckedChange = { onToggleOnline() },
                            colors = SwitchDefaults.colors(checkedThumbColor = MarsaWhite, checkedTrackColor = StateSuccess)
                        )
                    }
                }
            }

            // Daily Earnings Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaNavy)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("أرباحك اليوم الصافية", style = MaterialTheme.typography.bodySmall.copy(color = MarsaLightGray))
                        Text(
                            text = "%,.0f ر.ي".format(uiState.driverTodayEarnings),
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("الرحلات المكتملة: ${uiState.driverCompletedTrips} مشوار", style = MaterialTheme.typography.bodyMedium.copy(color = MarsaAqua, fontWeight = FontWeight.Bold))
                            Text("معدل القبول: 98%", style = MaterialTheme.typography.bodyMedium.copy(color = StateSuccess, fontWeight = FontWeight.Bold))
                        }
                    }
                }
            }

            // Incoming Dispatch Request Card
            item {
                Text(
                    text = "طلب مشوار جديد وارد 🚖",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MarsaTurquoise)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("مشوار سيارة خاصة (VIP)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                            Text("الأجرة: 2,400 ر.ي", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = StateSuccess))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("📍 نقطة الانطلاق: حدة - جوار حديقة النصر (على بعد 1.2 كم)", style = MaterialTheme.typography.bodySmall.copy(color = TextPrimary))
                        Text("🎯 الوجهة: السبعين - برج النخبة المالي (المسافة: 8.4 كم)", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = onAcceptRide,
                                modifier = Modifier.weight(1f).height(44.dp),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MarsaTurquoise)
                            ) {
                                Text("قبول المشوار والتوجه للعميل", color = MarsaNavy, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
