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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.WholesaleProduct
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WholesaleScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onSubmitRFQ: (String, Int, Double, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showRFQDialog by remember { mutableStateOf(false) }
    var selectedProductForOrder by remember { mutableStateOf<WholesaleProduct?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("الكل") }

    var rfqProductName by remember { mutableStateOf("") }
    var rfqQty by remember { mutableStateOf(100) }
    var rfqBudget by remember { mutableStateOf(2500000.0) }
    var rfqNotes by remember { mutableStateOf("") }

    val categories = listOf("الكل", "مواد غذائية أساسية", "إلكترونيات وإكسسوارات", "منظفات ومستلزمات منزلية", "مستلزمات مطاعم وتعبئة", "قرطاسية ومستلزمات مكتبية")

    val filteredProducts = remember(uiState.wholesaleProducts, searchQuery, selectedCategory) {
        uiState.wholesaleProducts.filter { product ->
            val matchesCategory = selectedCategory == "الكل" || product.category == selectedCategory
            val matchesSearch = searchQuery.isBlank() || product.name.contains(searchQuery, ignoreCase = true) || product.supplierName.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "سوق الجملة والتجارة B2B",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "أسعار تفضيلية للمحلات والمشاريع وشحن طبليات",
                            style = MaterialTheme.typography.bodySmall.copy(color = MarsaAqua, fontSize = 11.sp)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "رجوع", tint = MarsaWhite)
                    }
                },
                actions = {
                    IconButton(onClick = { showRFQDialog = true }) {
                        Icon(imageVector = Icons.Default.RequestQuote, contentDescription = "طلب تسعير", tint = MarsaAqua)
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
            // Hero Image Banner with Gradient & Overlay
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_wholesale_hero_1786982767905),
                            contentDescription = "سوق الجملة والتجارة",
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
                                color = ServiceWholesale,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "أسعار المصانع والموردين المباشرين",
                                    color = MarsaWhite,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "وفّر حتى 35% عند الشراء بالكميات والطبليات",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MarsaWhite
                                )
                            )
                            Text(
                                text = "عقود توريد دورية + توصيل بالشاحنات والدينا إلى باب المستودع",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MarsaAqua,
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }
                }
            }

            // Search Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("wholesale_search_input"),
                    placeholder = { Text("ابحث عن بضاعة، مورد، أو صنف تجاري...", fontSize = 13.sp) },
                    leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = MarsaNavy) },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(imageVector = Icons.Default.Close, contentDescription = "مسح", tint = TextMuted)
                            }
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MarsaWhite,
                        unfocusedContainerColor = MarsaWhite,
                        focusedBorderColor = MarsaTurquoise,
                        unfocusedBorderColor = BorderColor
                    ),
                    singleLine = true
                )
            }

            // Category Filter Pills
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(horizontal = 2.dp)
                ) {
                    items(categories) { cat ->
                        val isSelected = cat == selectedCategory
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat, fontSize = 12.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MarsaNavy,
                                selectedLabelColor = MarsaWhite,
                                containerColor = MarsaWhite,
                                labelColor = TextSecondary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = isSelected,
                                borderColor = if (isSelected) MarsaNavy else BorderColor
                            ),
                            shape = RoundedCornerShape(20.dp)
                        )
                    }
                }
            }

            // RFQ Action Banner
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FDF4)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFA7F3D0))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.RequestQuote, contentDescription = null, tint = ServiceWholesale, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "طلب تسعير خاص (RFQ)",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = ServiceWholesale)
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "حدد كميتك ومواصفاتك واحصل على عروض تنافسية من كبار الموردين",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, fontSize = 11.sp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = { showRFQDialog = true },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ServiceWholesale),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text("طلب تسعير", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }
                }
            }

            // Products Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "عروض الجملة المتاحة (${filteredProducts.size})",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                    )
                    Text(
                        text = "شحن مباشر مع بوليصة رسمية",
                        style = MaterialTheme.typography.labelSmall.copy(color = ServiceWholesale, fontWeight = FontWeight.SemiBold)
                    )
                }
            }

            // Products List
            items(filteredProducts) { prod ->
                WholesaleProductCard(
                    product = prod,
                    onOrderClick = { selectedProductForOrder = prod }
                )
            }
        }
    }

    // RFQ Generator Dialog
    if (showRFQDialog) {
        AlertDialog(
            onDismissRequest = { showRFQDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.RequestQuote, contentDescription = null, tint = ServiceWholesale)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("طلب عرض أسعار جملة (RFQ)", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "أدخل بيانات البضاعة المطلوبة وسيتم إشعار الموردين المعتمدين فوراً.",
                        style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                    )
                    OutlinedTextField(
                        value = rfqProductName,
                        onValueChange = { rfqProductName = it },
                        label = { Text("اسم البضاعة / المادة المطلوبة") },
                        placeholder = { Text("مثال: زيت نباتي 1.5 لتر 50 كرتون") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                    OutlinedTextField(
                        value = if (rfqQty == 0) "" else rfqQty.toString(),
                        onValueChange = { rfqQty = it.toIntOrNull() ?: 0 },
                        label = { Text("الكمية التقديرية (كرتون / طبلية)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                    OutlinedTextField(
                        value = rfqNotes,
                        onValueChange = { rfqNotes = it },
                        label = { Text("شروط الاستلام أو التوصيل") },
                        placeholder = { Text("مثال: التوصيل إلى مستودعنا في مذبح مع تفريغ") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            },
            confirmButton = {
                MarsaPrimaryButton(
                    text = "إرسال للموردين",
                    onClick = {
                        if (rfqProductName.isNotBlank()) {
                            onSubmitRFQ(rfqProductName, if (rfqQty > 0) rfqQty else 100, rfqBudget, rfqNotes)
                            showRFQDialog = false
                        }
                    },
                    backgroundColor = ServiceWholesale
                )
            },
            dismissButton = {
                TextButton(onClick = { showRFQDialog = false }) {
                    Text("إلغاء", color = TextSecondary)
                }
            }
        )
    }

    // Wholesale Order Bottom Sheet
    selectedProductForOrder?.let { product ->
        ModalBottomSheet(
            onDismissRequest = { selectedProductForOrder = null },
            containerColor = MarsaWhite
        ) {
            var selectedTierIndex by remember { mutableStateOf(0) }
            val currentTier = product.tiers.getOrNull(selectedTierIndex) ?: product.tiers.first()

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                if (product.imageRes != null) {
                    Image(
                        painter = painterResource(id = product.imageRes),
                        contentDescription = product.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = product.name,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                        )
                        Text(
                            text = "المورد: ${product.supplierName} • ${product.origin}",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFF0FDF4)
                    ) {
                        Text(
                            text = "متوفر: ${product.inStockQuantity} وحدة",
                            color = ServiceWholesale,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "اختر شريحة الكمية المطلوبة:",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = TextPrimary)
                )
                Spacer(modifier = Modifier.height(8.dp))

                product.tiers.forEachIndexed { index, tier ->
                    val isTierSelected = index == selectedTierIndex
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selectedTierIndex = index },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isTierSelected) Color(0xFFECFDF5) else MarsaLightGray,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isTierSelected) ServiceWholesale else Color.Transparent
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = tier.unitType,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = if (isTierSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = MarsaNavy
                                    )
                                )
                                Text(
                                    text = "الحد الأدنى: ${tier.minQuantity} وحدة",
                                    style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "%,.0f ر.ي".format(tier.pricePerUnit),
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = ServiceWholesale
                                    )
                                )
                                Text(
                                    text = "للوحدة الواحدة",
                                    style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Summary Row
                val estimatedTotal = currentTier.minQuantity * currentTier.pricePerUnit
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaLightGray)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("الإجمالي التقديري للدفعة:", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            Text(
                                text = "%,.0f ر.ي".format(estimatedTotal),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = ServiceWholesale)
                            )
                        }
                        Text(
                            text = "شحن خلال: ${product.deliveryDays}",
                            style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary, fontWeight = FontWeight.Medium)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                MarsaPrimaryButton(
                    text = "تأكيد طلب الشحنة بالجملة",
                    onClick = {
                        selectedProductForOrder = null
                    },
                    backgroundColor = ServiceWholesale,
                    modifier = Modifier.testTag("confirm_wholesale_order_button")
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun WholesaleProductCard(
    product: WholesaleProduct,
    onOrderClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            if (product.imageRes != null) {
                Image(
                    painter = painterResource(id = product.imageRes),
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            // Badges & SKU Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFF0FDF4)
                    ) {
                        Text(
                            text = product.category,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            style = MaterialTheme.typography.labelSmall.copy(color = ServiceWholesale, fontWeight = FontWeight.Bold)
                        )
                    }
                    product.badge?.let { badge ->
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFFFEF3C7)
                        ) {
                            Text(
                                text = badge,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFFB45309), fontWeight = FontWeight.Bold)
                            )
                        }
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(text = "${product.rating}", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.name,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = "المورد: ${product.supplierName} • المنشأ: ${product.origin}",
                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "شرائح أسعار الكميات:", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = TextPrimary))
            Spacer(modifier = Modifier.height(4.dp))

            product.tiers.forEach { tier ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = MarsaLightGray
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "${tier.unitType} (حد أدنى ${tier.minQuantity})", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp))
                        Text(text = "%,.0f ر.ي / وحدة".format(tier.pricePerUnit), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = ServiceWholesale, fontSize = 12.sp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "المتوفر: ${product.inStockQuantity} وحدة", style = MaterialTheme.typography.labelSmall.copy(color = StateSuccess, fontWeight = FontWeight.Bold))
                    Text(text = "التوصيل: ${product.deliveryDays}", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                }
                Button(
                    onClick = onOrderClick,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ServiceWholesale),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Icon(imageVector = Icons.Default.Inventory2, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("طلب دفعة تجارية", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }
    }
}
