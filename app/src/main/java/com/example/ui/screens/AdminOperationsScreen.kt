package com.example.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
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
fun AdminOperationsScreen(
    uiState: MarsaUiState,
    onSwitchRole: (AppRole) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "مركز قيادة وتشغيل منصة مرسى | Operations Command",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "نظام المراقبة والتحكم المركزي للمدينة",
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
            // Master Metrics Grid
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaNavy)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("إجمالي حجم التداول التجاري اليوم (GMV)", style = MaterialTheme.typography.bodySmall.copy(color = MarsaLightGray))
                        Text(
                            text = "%,.0f ريال".format(uiState.adminMetrics.gmvTotal),
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("الطلبات النشطة الآن", style = MaterialTheme.typography.labelSmall.copy(color = MarsaLightGray.copy(alpha = 0.7f)))
                                Text("${uiState.adminMetrics.activeOrdersCount} طلب", style = MaterialTheme.typography.titleMedium.copy(color = MarsaAqua, fontWeight = FontWeight.Bold))
                            }
                            Column {
                                Text("السائقون المتصلون", style = MaterialTheme.typography.labelSmall.copy(color = MarsaLightGray.copy(alpha = 0.7f)))
                                Text("${uiState.adminMetrics.activeDriversOnline} كابتن", style = MaterialTheme.typography.titleMedium.copy(color = StateSuccess, fontWeight = FontWeight.Bold))
                            }
                            Column {
                                Text("التجار المعتمدون", style = MaterialTheme.typography.labelSmall.copy(color = MarsaLightGray.copy(alpha = 0.7f)))
                                Text("${uiState.adminMetrics.activeMerchants} شريك", style = MaterialTheme.typography.titleMedium.copy(color = MarsaWhite, fontWeight = FontWeight.Bold))
                            }
                        }
                    }
                }
            }

            // Live City Operations Radar
            item {
                Text(
                    text = "خريطة الأسطول والنشاط الميداني المباشر",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFF1E293B)),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val w = size.width
                                val h = size.height
                                drawCircle(color = MarsaTurquoise.copy(alpha = 0.2f), radius = w * 0.35f, center = Offset(w * 0.5f, h * 0.5f))
                                drawCircle(color = MarsaTurquoise.copy(alpha = 0.4f), radius = w * 0.2f, center = Offset(w * 0.5f, h * 0.5f))

                                // Draw simulated pins
                                drawCircle(color = MarsaAqua, radius = 8f, center = Offset(w * 0.35f, h * 0.4f))
                                drawCircle(color = StateSuccess, radius = 8f, center = Offset(w * 0.65f, h * 0.35f))
                                drawCircle(color = StateWarning, radius = 8f, center = Offset(w * 0.45f, h * 0.65f))
                                drawCircle(color = MarsaTurquoise, radius = 8f, center = Offset(w * 0.55f, h * 0.5f))
                            }
                            Text(
                                text = "🟢 صنعاء الكبرى - 5 مناطق تشغيل نشطة بالكامل",
                                style = MaterialTheme.typography.labelSmall.copy(color = MarsaWhite, fontWeight = FontWeight.Bold),
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(10.dp)
                            )
                        }
                    }
                }
            }

            // Zones Management
            item {
                Text(
                    text = "إدارة النطاقات الجغرافية والخدمات",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
            }

            listOf(
                Pair("منطقة حدة والمدينة الدبلوماسية", "جميع الخدمات مفعلة (8/8)"),
                Pair("منطقة السبعين والحي المالي", "جميع الخدمات مفعلة (8/8)"),
                Pair("منطقة صنعاء القديمة والحصبة", "المشاوير والتوصيل فقط مفعلة"),
                Pair("منطقة بني حشيش والمطار", "التوصيل والشحن B2B مفعلة")
            ).forEach { zone ->
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(text = zone.first, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                                Text(text = zone.second, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                            }
                            Switch(
                                checked = true,
                                onCheckedChange = {},
                                colors = SwitchDefaults.colors(checkedThumbColor = MarsaWhite, checkedTrackColor = MarsaTurquoise)
                            )
                        }
                    }
                }
            }
        }
    }
}
