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
import com.example.model.LedgerEntry
import com.example.model.TransactionType
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.components.ServiceBadge
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onTopup: (Double, String) -> Unit,
    onTransfer: (Double, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isTopupOpen by remember { mutableStateOf(false) }
    var isTransferOpen by remember { mutableStateOf(false) }
    var topupAmountText by remember { mutableStateOf("25000") }
    var topupSource by remember { mutableStateOf("حوالة بنكية سريعة") }
    var transferAmountText by remember { mutableStateOf("5000") }
    var transferPhone by remember { mutableStateOf("771234567") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "محفظة مرسى الرقمية FinTech",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "نظام مدفوعات موحد وموثق لجميع الخدمات",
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
            // Main Balance Master Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaNavy),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("الرصيد الكلي المتاح", style = MaterialTheme.typography.bodySmall.copy(color = MarsaLightGray.copy(alpha = 0.8f)))
                            Surface(shape = RoundedCornerShape(8.dp), color = MarsaAqua.copy(alpha = 0.2f)) {
                                Text(
                                    text = "محفظة نشطة وموثقة ✓",
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    style = MaterialTheme.typography.labelSmall.copy(color = MarsaAqua, fontWeight = FontWeight.Bold)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "%,.0f ريال".format(uiState.walletSummary.availableBalance),
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontWeight = FontWeight.Black,
                                color = MarsaWhite,
                                fontSize = 32.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { isTopupOpen = true },
                                modifier = Modifier.weight(1f).height(44.dp),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MarsaTurquoise)
                            ) {
                                Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = MarsaNavy, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("إيداع وشحن", color = MarsaNavy, fontWeight = FontWeight.Bold)
                            }

                            Button(
                                onClick = { isTransferOpen = true },
                                modifier = Modifier.weight(1f).height(44.dp),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B2E5C))
                            ) {
                                Icon(imageVector = Icons.Default.Send, contentDescription = null, tint = MarsaWhite, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("تحويل مالي", color = MarsaWhite, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Stats Sub-bar (Cashback + Points)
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
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("كاش باك هذا الشهر", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            Text("%,.0f ر.ي".format(uiState.walletSummary.monthlyCashback), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = StateSuccess))
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("نقاط الولاء النشطة", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            Text("${uiState.currentUser.rewardPoints} نقطة", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaPetroleum))
                        }
                    }
                }
            }

            // Ledger Statement / Transaction History
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "كشف حساب العمليات (Ledger)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                    )
                    Text(
                        text = "${uiState.ledgerEntries.size} عملية",
                        style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                    )
                }
            }

            items(uiState.ledgerEntries) { entry ->
                LedgerEntryCard(entry = entry)
            }
        }
    }

    // Topup Bottom Sheet
    if (isTopupOpen) {
        ModalBottomSheet(
            onDismissRequest = { isTopupOpen = false },
            containerColor = MarsaWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text("شحن رصيد المحفظة", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = topupAmountText,
                    onValueChange = { topupAmountText = it },
                    label = { Text("المبلغ المراد شحنه (ريال)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))

                Text("اختر وسيلة الدفع:", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                Spacer(modifier = Modifier.height(6.dp))

                listOf("حوالة بنكية سريعة (الكريمي / ون كاش)", "بطاقة بنكية مدى / فيزا", "إيداع نقدي عبر وكيل مرسى").forEach { src ->
                    val isSelected = topupSource == src
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                            .clickable { topupSource = src },
                        shape = RoundedCornerShape(8.dp),
                        color = if (isSelected) Color(0xFFE8F8F6) else MarsaLightGray
                    ) {
                        Text(text = src, modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal))
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                MarsaPrimaryButton(
                    text = "تأكيد الإيداع الآن",
                    onClick = {
                        val amount = topupAmountText.toDoubleOrNull() ?: 0.0
                        if (amount > 0) {
                            onTopup(amount, topupSource)
                            isTopupOpen = false
                        }
                    },
                    backgroundColor = MarsaNavy
                )
            }
        }
    }

    // Transfer Bottom Sheet
    if (isTransferOpen) {
        ModalBottomSheet(
            onDismissRequest = { isTransferOpen = false },
            containerColor = MarsaWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text("تحويل مالي بين محافظ مرسى (P2P)", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = transferPhone,
                    onValueChange = { transferPhone = it },
                    label = { Text("رقم هاتف المستفيد في مرسى") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = transferAmountText,
                    onValueChange = { transferAmountText = it },
                    label = { Text("المبلغ المراد تحويله") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))

                MarsaPrimaryButton(
                    text = "تنفيذ التحويل الفوري",
                    onClick = {
                        val amount = transferAmountText.toDoubleOrNull() ?: 0.0
                        if (amount > 0 && transferPhone.isNotBlank()) {
                            onTransfer(amount, transferPhone)
                            isTransferOpen = false
                        }
                    },
                    backgroundColor = MarsaNavy
                )
            }
        }
    }
}

@Composable
fun LedgerEntryCard(
    entry: LedgerEntry,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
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
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (entry.type.isCredit) Color(0xFFDCFCE7) else Color(0xFFFEE2E2)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (entry.type.isCredit) Icons.Default.ArrowDownward else Icons.Default.ArrowUpward,
                        contentDescription = null,
                        tint = if (entry.type.isCredit) StateSuccess else StateError,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(text = entry.title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = TextPrimary))
                    Text(text = "${entry.timestamp} • مرجع: ${entry.transactionId}", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${if (entry.type.isCredit) "+" else "-"} %,.0f ر.ي".format(entry.amount),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (entry.type.isCredit) StateSuccess else TextPrimary
                    )
                )
                ServiceBadge(serviceType = entry.serviceType)
            }
        }
    }
}
