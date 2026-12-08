package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var ticketSubject by remember { mutableStateOf("") }
    var ticketDetails by remember { mutableStateOf("") }
    var showSuccessDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "مركز العناية بالعملاء والدعم الفني",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "نحن هنا لخدمتك على مدار الساعة 24/7",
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
            // Quick contact cards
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
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(imageVector = Icons.Default.Phone, contentDescription = null, tint = MarsaPetroleum, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("الرقم المجاني الموحد", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            Text("800-MARSA", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(imageVector = Icons.Default.Chat, contentDescription = null, tint = MarsaTurquoise, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("محادثة فورية", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            Text("متصل الآن", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = StateSuccess))
                        }
                    }
                }
            }

            // Ticket Submission Form
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("فتح تذكرة بلاغ أو استفسار", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = ticketSubject,
                            onValueChange = { ticketSubject = it },
                            label = { Text("موضوع التذكرة / رقم الطلب المعني") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = ticketDetails,
                            onValueChange = { ticketDetails = it },
                            label = { Text("تفاصيل البلاغ أو المساعدة المطلوبة") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 4
                        )
                        Spacer(modifier = Modifier.height(14.dp))

                        MarsaPrimaryButton(
                            text = "إرسال التذكرة لفريق الدعم",
                            onClick = {
                                if (ticketSubject.isNotBlank()) {
                                    showSuccessDialog = true
                                }
                            },
                            backgroundColor = MarsaNavy
                        )
                    }
                }
            }

            // FAQ Items
            item {
                Text("الأسئلة الشائعة (FAQ)", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
            }

            listOf(
                Pair("كيف يتم شحن واسترداد رصيد محفظة مرسى؟", "يمكنك الشحن الفوري عبر البطاقات البنكية أو حوالات الكريمي ون كاش مع إمكانية استرداد المبالغ في أي وقت."),
                Pair("ما هو ضمان مرسى للمشتريات وسوق المستعمل؟", "نوفر نظام دفع آمن (Escrow) لا يتم فيه تحويل المبلغ للبائع إلا بعد معاينة السلعة وتأكيد سلامتها."),
                Pair("كيف يتم حجز قاعات الأعراس والموردين؟", "يمكنك دفع عربون الحجز مباشرة عبر التطبيق مع تأكيد فوري وحفظ جدول دفع الأقساط بدقة.")
            ).forEach { faq ->
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(text = faq.first, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = faq.second, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, lineHeight = 18.sp))
                        }
                    }
                }
            }
        }
    }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            title = { Text("تم استلام تذكرتك بنجاح ✓", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)) },
            text = { Text("رقم التذكرة: #TCK-9941. سيقوم فريق خدمة العملاء بالتواصل معك خلال 10 دقائق.") },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessDialog = false
                        ticketSubject = ""
                        ticketDetails = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarsaTurquoise)
                ) {
                    Text("حسناً", color = MarsaNavy, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}
