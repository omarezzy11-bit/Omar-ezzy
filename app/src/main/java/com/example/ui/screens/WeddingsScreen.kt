package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.MockDataProvider
import com.example.model.*
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.components.MarsaSecondaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeddingsScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onSelectTab: (Int) -> Unit,
    onSelectVendor: (WeddingVendor?) -> Unit,
    onSubmitEnquiry: (WeddingVendor, String, String) -> Unit,
    onToggleChecklist: (String) -> Unit,
    onAddGuest: (String, String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = listOf("نظرة عامة", "دليل الموردين", "الميزانية", "المهام", "الضيوف")
    var selectedCategoryFilter by remember { mutableStateOf<WeddingVendorCategory?>(null) }
    var showGuestDialog by remember { mutableStateOf(false) }
    var newGuestName by remember { mutableStateOf("") }
    var newGuestSide by remember { mutableStateOf("أهل العروس") }
    var newGuestCount by remember { mutableStateOf(2) }

    val filteredVendors = remember(selectedCategoryFilter) {
        if (selectedCategoryFilter == null) {
            MockDataProvider.weddingVendors
        } else {
            MockDataProvider.weddingVendors.filter { it.category == selectedCategoryFilter }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "منظومة تجهيز الأعراس 💍",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "مخطط زفاف ذكي وشامل لليلة العمر",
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
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MarsaLightGray)
        ) {
            // Horizontal Navigation Scrollable Tabs
            ScrollableTabRow(
                selectedTabIndex = uiState.weddingActiveTab,
                containerColor = MarsaWhite,
                contentColor = ServiceWeddings,
                edgePadding = 16.dp
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = uiState.weddingActiveTab == index,
                        onClick = { onSelectTab(index) },
                        text = {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (uiState.weddingActiveTab == index) FontWeight.Bold else FontWeight.Medium,
                                    color = if (uiState.weddingActiveTab == index) ServiceWeddings else TextSecondary
                                )
                            )
                        }
                    )
                }
            }

            // Tab Content
            when (uiState.weddingActiveTab) {
                0 -> WeddingOverviewTab(
                    bride = uiState.brideProfile,
                    checklist = uiState.weddingChecklist,
                    onGoToVendors = { onSelectTab(1) },
                    onGoToBudget = { onSelectTab(2) }
                )
                1 -> WeddingVendorsTab(
                    vendors = filteredVendors,
                    selectedCategory = selectedCategoryFilter,
                    onCategoryChange = { selectedCategoryFilter = it },
                    onSelectVendor = onSelectVendor
                )
                2 -> WeddingBudgetTab(
                    bride = uiState.brideProfile,
                    budgetItems = uiState.weddingBudgetItems
                )
                3 -> WeddingChecklistTab(
                    checklist = uiState.weddingChecklist,
                    onToggle = onToggleChecklist
                )
                4 -> WeddingGuestsTab(
                    guests = uiState.weddingGuests,
                    onOpenAddGuest = { showGuestDialog = true }
                )
            }
        }
    }

    // Vendor Details & Enquiry Sheet
    if (uiState.selectedWeddingVendor != null) {
        val vendor = uiState.selectedWeddingVendor
        var selectedPackage by remember { mutableStateOf(vendor.packages.firstOrNull()?.title ?: "الباقة الأساسية") }
        var enquiryNotes by remember { mutableStateOf("") }

        ModalBottomSheet(
            onDismissRequest = { onSelectVendor(null) },
            containerColor = MarsaWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = vendor.name,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
                Text(
                    text = "${vendor.category.titleArabic} • ${vendor.city}",
                    style = MaterialTheme.typography.bodyMedium.copy(color = ServiceWeddings, fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = vendor.description,
                    style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, lineHeight = 18.sp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "اختر باقة المناسبة:",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(modifier = Modifier.height(8.dp))

                vendor.packages.forEach { pkg ->
                    val isSelected = selectedPackage == pkg.title
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { selectedPackage = pkg.title },
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(0xFFFFF0F3) else MarsaLightGray
                        ),
                        border = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, ServiceWeddings) else null
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = pkg.title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                                Text(text = "%,.0f ر.ي".format(pkg.price), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = ServiceWeddings))
                            }
                            pkg.features.forEach { feat ->
                                Text(text = "• $feat", style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = enquiryNotes,
                    onValueChange = { enquiryNotes = it },
                    label = { Text("ملاحظات إضافية وتاريخ المناسبة المحدد") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                MarsaPrimaryButton(
                    text = "إرسال طلب الحجز والاستفسار",
                    onClick = {
                        onSubmitEnquiry(vendor, selectedPackage, enquiryNotes)
                        onSelectVendor(null)
                    },
                    backgroundColor = ServiceWeddings
                )
            }
        }
    }

    // Add Guest Dialog
    if (showGuestDialog) {
        AlertDialog(
            onDismissRequest = { showGuestDialog = false },
            title = { Text("إضافة ضيف لقائمة المدعوين", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)) },
            text = {
                Column {
                    OutlinedTextField(
                        value = newGuestName,
                        onValueChange = { newGuestName = it },
                        label = { Text("اسم الضيف أو العائلة") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newGuestSide,
                        onValueChange = { newGuestSide = it },
                        label = { Text("الطرف (أهل العروس / أهل العريس)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                MarsaPrimaryButton(
                    text = "حفظ الضيف",
                    onClick = {
                        if (newGuestName.isNotBlank()) {
                            onAddGuest(newGuestName, newGuestSide, newGuestCount)
                            newGuestName = ""
                            showGuestDialog = false
                        }
                    },
                    backgroundColor = ServiceWeddings
                )
            }
        )
    }
}

@Composable
fun WeddingOverviewTab(
    bride: BrideProfile,
    checklist: List<WeddingChecklistItem>,
    onGoToVendors: () -> Unit,
    onGoToBudget: () -> Unit
) {
    val completedTasksCount = checklist.count { it.isCompleted }
    val progress = completedTasksCount.toFloat() / checklist.size.coerceAtLeast(1)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hero Image Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_wedding_hero_1786982840590),
                        contentDescription = "خدمات الأعراس والأفراح",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        MarsaNavy.copy(alpha = 0.85f),
                                        MarsaNavy.copy(alpha = 0.95f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Surface(
                            color = ServiceWeddings,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "مخطط الزفاف الذكي المتكامل",
                                color = MarsaWhite,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "كل ما يلزم ليلة العمر في مكان واحد",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MarsaWhite
                            )
                        )
                        Text(
                            text = "قاعات فخمة، أحدث الفساتين، تصوير سينمائي، كوش وبوفيهات VIP",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MarsaAqua,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }
        }

        // Countdown Hero Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = ServiceWeddings)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "العد التنازلي لليلة العمر ✨",
                        style = MaterialTheme.typography.titleMedium.copy(color = MarsaWhite, fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "${bride.daysRemaining}",
                        style = MaterialTheme.typography.headlineLarge.copy(color = MarsaWhite, fontWeight = FontWeight.Black, fontSize = 48.sp)
                    )
                    Text(
                        text = "يوماً متبقياً • موعد الزفاف: ${bride.eventDate}",
                        style = MaterialTheme.typography.bodyMedium.copy(color = MarsaWhite.copy(alpha = 0.9f))
                    )
                }
            }
        }

        // Budget Summary Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onGoToBudget() },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "متابعة الميزانية العامة", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Text(text = "عرض التفاصيل ←", style = MaterialTheme.typography.labelSmall.copy(color = ServiceWeddings, fontWeight = FontWeight.Bold))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = (bride.spentBudget / bride.totalBudget).toFloat(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = ServiceWeddings,
                        trackColor = Color(0xFFFFD6DC)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("المصروف حتى الآن", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            Text("%,.0f ر.ي".format(bride.spentBudget), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = ServiceWeddings))
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("الميزانية الكلية", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            Text("%,.0f ر.ي".format(bride.totalBudget), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        }
                    }
                }
            }
        }

        // Quick Actions Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onGoToVendors() },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0F3))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Icon(imageVector = Icons.Default.Storefront, contentDescription = null, tint = ServiceWeddings)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("حجز الموردين", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = ServiceWeddings))
                        Text("قاعات، فساتين، تصوير", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, fontSize = 10.sp))
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { /* checklist */ },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F8F6))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Icon(imageVector = Icons.Default.Checklist, contentDescription = null, tint = MarsaPetroleum)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("المهام ($completedTasksCount/${checklist.size})", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Text("إنجاز جدول التجهيز", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, fontSize = 10.sp))
                    }
                }
            }
        }
    }
}

@Composable
fun WeddingVendorsTab(
    vendors: List<WeddingVendor>,
    selectedCategory: WeddingVendorCategory?,
    onCategoryChange: (WeddingVendorCategory?) -> Unit,
    onSelectVendor: (WeddingVendor) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Category Chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                item {
                    FilterChip(
                        selected = selectedCategory == null,
                        onClick = { onCategoryChange(null) },
                        label = { Text("جميع الخدمات") }
                    )
                }
                items(WeddingVendorCategory.values().toList()) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { onCategoryChange(cat) },
                        label = { Text(cat.titleArabic) }
                    )
                }
            }
        }

        items(vendors) { vendor ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelectVendor(vendor) },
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
                        Text(text = vendor.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = StateWarning, modifier = Modifier.size(15.dp))
                            Text(text = "${vendor.rating}", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
                        }
                    }
                    Text(text = "${vendor.category.titleArabic} • ${vendor.city}", style = MaterialTheme.typography.bodySmall.copy(color = ServiceWeddings, fontWeight = FontWeight.Bold))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = vendor.description, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary), maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "تبدأ الباقات من %,.0f ر.ي".format(vendor.priceStartingFrom), style = MaterialTheme.typography.labelMedium.copy(color = MarsaNavy, fontWeight = FontWeight.Bold))
                        Text(text = "استعراض الباقات ←", style = MaterialTheme.typography.labelSmall.copy(color = ServiceWeddings, fontWeight = FontWeight.Bold))
                    }
                }
            }
        }
    }
}

@Composable
fun WeddingBudgetTab(
    bride: BrideProfile,
    budgetItems: List<WeddingBudgetItem>
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(budgetItems) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = item.categoryName, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                        Text(text = "%,.0f / %,.0f ر.ي".format(item.spentAmount, item.allocatedAmount), style = MaterialTheme.typography.labelSmall.copy(color = MarsaNavy, fontWeight = FontWeight.Bold))
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = (item.spentAmount / item.allocatedAmount.coerceAtLeast(1.0)).toFloat().coerceIn(0f, 1f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(CircleShape),
                        color = ServiceWeddings,
                        trackColor = MarsaLightGray
                    )
                }
            }
        }
    }
}

@Composable
fun WeddingChecklistTab(
    checklist: List<WeddingChecklistItem>,
    onToggle: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(checklist) { task ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggle(task.id) },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = task.isCompleted,
                        onCheckedChange = { onToggle(task.id) },
                        colors = CheckboxDefaults.colors(checkedColor = ServiceWeddings)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = task.taskTitle,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                textDecoration = if (task.isCompleted) androidx.compose.ui.text.style.TextDecoration.LineThrough else null,
                                color = if (task.isCompleted) TextMuted else TextPrimary
                            )
                        )
                        Text(text = task.timelineText, style = MaterialTheme.typography.labelSmall.copy(color = ServiceWeddings))
                    }
                }
            }
        }
    }
}

@Composable
fun WeddingGuestsTab(
    guests: List<WeddingGuest>,
    onOpenAddGuest: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "قائمة المدعوين (${guests.size} عائلة)",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
                Button(
                    onClick = onOpenAddGuest,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ServiceWeddings)
                ) {
                    Icon(imageVector = Icons.Default.PersonAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("إضافة ضيف", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }

        items(guests) { guest ->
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
                        Text(text = guest.name, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                        Text(text = "${guest.side} • ${guest.companionCount} أفراد", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                    }
                    Surface(shape = RoundedCornerShape(6.dp), color = Color(0xFFE8F8F6)) {
                        Text(text = guest.rsvpStatus, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), style = MaterialTheme.typography.labelSmall.copy(color = MarsaPetroleum, fontWeight = FontWeight.Bold))
                    }
                }
            }
        }
    }
}
