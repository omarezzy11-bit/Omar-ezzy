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
fun PartnerPortalScreen(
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
                            text = "بوابة الشركاء والتجار | MARSA Partner",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "متجر التكنولوجيا الذكية (نشط ومتصل)",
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
            // Stats Summary Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaNavy)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("مبيعات اليوم الإجمالية", style = MaterialTheme.typography.bodySmall.copy(color = MarsaLightGray))
                        Text(
                            text = "%,.0f ر.ي".format(uiState.partnerTodaySales),
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("الطلبات المنفذة: ${uiState.partnerOrdersCount} طلب", style = MaterialTheme.typography.bodyMedium.copy(color = MarsaAqua, fontWeight = FontWeight.Bold))
                            Text("تقييم المتجر: ★ 4.9", style = MaterialTheme.typography.bodyMedium.copy(color = StateWarning, fontWeight = FontWeight.Bold))
                        }
                    }
                }
            }

            // Incoming Live Orders Queue
            item {
                Text(
                    text = "الطلبات الواردة والتحضير الفوري",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("طلب رقم #ORD-8819", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                            Surface(shape = RoundedCornerShape(6.dp), color = Color(0xFFFEF3C7)) {
                                Text("جديد - بانتظار التجهيز", modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), style = MaterialTheme.typography.labelSmall.copy(color = StateWarning, fontWeight = FontWeight.Bold))
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("العميل: عمر الصبري • التوصيل إلى حدة", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                        Text("المنتجات: سماعة رأس Pro X (كحلي) + كابل شحن سريع", style = MaterialTheme.typography.bodySmall.copy(color = TextPrimary))
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { /* prepare */ },
                                modifier = Modifier.weight(1f).height(40.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MarsaTurquoise)
                            ) {
                                Text("تم تجهيز الطلب", color = MarsaNavy, fontWeight = FontWeight.Bold)
                            }
                            OutlinedButton(
                                onClick = { /* contact driver */ },
                                modifier = Modifier.weight(1f).height(40.dp),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("طلب مندوب استلام")
                            }
                        }
                    }
                }
            }

            // Quick Management Actions
            item {
                Text(
                    text = "إدارة المتجر والكتالوج",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Icon(imageVector = Icons.Default.AddBox, contentDescription = null, tint = MarsaPetroleum)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("إضافة منتج جديد", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                            Text("تحديث المخزون والأسعار", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, fontSize = 11.sp))
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Icon(imageVector = Icons.Default.AccountBalance, contentDescription = null, tint = StateSuccess)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("التسويات المالية", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                            Text("سحب الأرباح للحساب البنكي", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, fontSize = 11.sp))
                        }
                    }
                }
            }
        }
    }
}
