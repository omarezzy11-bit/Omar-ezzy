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
import com.example.model.AdCondition
import com.example.model.UsedAd
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsedScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onSelectAd: (UsedAd?) -> Unit,
    onPostAd: (String, String, Double, AdCondition, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showPostAdSheet by remember { mutableStateOf(false) }
    var selectedAdDetail by remember { mutableStateOf<UsedAd?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("الكل") }

    // Post Ad States
    var adTitle by remember { mutableStateOf("") }
    var adCategory by remember { mutableStateOf("سيارات ومركبات") }
    var adPrice by remember { mutableStateOf("") }
    var adCondition by remember { mutableStateOf(AdCondition.LIKE_NEW) }
    var adCity by remember { mutableStateOf("صنعاء - حدة") }
    var adDesc by remember { mutableStateOf("") }

    val categories = listOf("الكل", "سيارات ومركبات", "هواتف وأجهزة ذكية", "أثاث وديكور منزلي", "كمبيوتر ولابتوب", "ألعاب وإلكترونيات", "عقارات وإيجارات")

    val filteredAds = remember(uiState.usedAds, searchQuery, selectedCategory) {
        uiState.usedAds.filter { ad ->
            val matchesCat = selectedCategory == "الكل" || ad.category == selectedCategory
            val matchesSearch = searchQuery.isBlank() || ad.title.contains(searchQuery, ignoreCase = true) || ad.description.contains(searchQuery, ignoreCase = true)
            matchesCat && matchesSearch
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "سوق المستعمل والإعلانات المبوبة",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite)
                        )
                        Text(
                            text = "بيع واشترِ بكل أمان مع حماية مرسى للمشتريات",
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
                    Button(
                        onClick = { showPostAdSheet = true },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MarsaTurquoise),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .testTag("add_used_ad_button")
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = MarsaNavy, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("أضف إعلانك", color = MarsaNavy, fontWeight = FontWeight.Bold, fontSize = 11.sp)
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
            // Hero Image Banner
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
                            painter = painterResource(id = R.drawable.img_used_hero_1786982782177),
                            contentDescription = "سوق المستعمل",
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
                                color = ServiceUsed,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "حماية المشتري المعتمدة",
                                    color = MarsaWhite,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "اعثر على أفضل الصفقات والسلع المضمونة",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MarsaWhite
                                )
                            )
                            Text(
                                text = "فحص ومعاينة قبل الدفع + تواصل فوري مباشر مع البائعين",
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
                        .testTag("used_search_input"),
                    placeholder = { Text("ابحث في المستعمل: سيارة، آيفون، كنب، لابتوب...", fontSize = 13.sp) },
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

            // Ads Count Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "الإعلانات المتاحة (${filteredAds.size})",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                    )
                    Text(
                        text = "مرتبة حسب الأحدث",
                        style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                    )
                }
            }

            // Ads List
            items(filteredAds) { ad ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { selectedAdDetail = ad },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        if (ad.imageRes != null) {
                            Image(
                                painter = painterResource(id = ad.imageRes),
                                contentDescription = ad.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }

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
                                        text = ad.condition.titleArabic,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                        style = MaterialTheme.typography.labelSmall.copy(color = ServiceUsed, fontWeight = FontWeight.Bold)
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = MarsaLightGray
                                ) {
                                    Text(
                                        text = ad.category,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                        style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary)
                                    )
                                }
                            }
                            Text(text = ad.publishDate, style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = ad.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = ad.description,
                            style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Features row if present
                        if (ad.features.isNotEmpty()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                ad.features.take(3).forEach { feat ->
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = Color(0xFFF8FAFC)
                                    ) {
                                        Text(
                                            text = "• $feat",
                                            style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary, fontSize = 10.sp),
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                        }

                        Divider(color = BorderColor, thickness = 0.5.dp)
                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "%,.0f ر.ي".format(ad.price),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = ServiceUsed)
                                )
                                if (ad.isNegotiable) {
                                    Text("قابل للتفاوض البسيط", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted, fontSize = 10.sp))
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = TextMuted, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(2.dp))
                                Text(text = ad.city, style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            }
                        }
                    }
                }
            }
        }
    }

    // Ad Detail Bottom Sheet
    selectedAdDetail?.let { ad ->
        ModalBottomSheet(
            onDismissRequest = { selectedAdDetail = null },
            containerColor = MarsaWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                if (ad.imageRes != null) {
                    Image(
                        painter = painterResource(id = ad.imageRes),
                        contentDescription = ad.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFF0FDF4)
                    ) {
                        Text(
                            text = ad.condition.titleArabic,
                            color = ServiceUsed,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "%,.0f ر.ي".format(ad.price),
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = ServiceUsed)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = ad.title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = MarsaTurquoise, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(ad.locationDetail.ifEmpty { ad.city }, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Visibility, contentDescription = null, tint = TextMuted, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("${ad.viewCount} مشاهدة", style = MaterialTheme.typography.bodySmall.copy(color = TextMuted))
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text("تفاصيل السلعة والمواصفات:", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = ad.description,
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextPrimary, lineHeight = 22.sp)
                )

                if (ad.features.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("المميزات والملحقات:", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                    Spacer(modifier = Modifier.height(6.dp))
                    ad.features.forEach { feat ->
                        Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = ServiceUsed, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(feat, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Seller Card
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
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = MarsaNavy,
                                modifier = Modifier.size(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = MarsaWhite)
                                }
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(ad.seller.name, fontWeight = FontWeight.Bold, color = MarsaNavy, fontSize = 13.sp)
                                    if (ad.seller.verified) {
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Icon(imageVector = Icons.Default.Verified, contentDescription = "موثق", tint = MarsaTurquoise, modifier = Modifier.size(14.dp))
                                    }
                                }
                                Text("★ ${ad.seller.rating} • ${ad.seller.soldItemsCount} سلعة مباعة", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                            }
                        }
                        Text(ad.seller.phone, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            selectedAdDetail = null
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ServiceUsed),
                        modifier = Modifier.weight(1f).height(46.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Phone, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("اتصال بالبائع", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = {
                            selectedAdDetail = null
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).height(46.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Chat, contentDescription = null, tint = MarsaNavy)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("مراسلة آمنة", color = MarsaNavy, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    // Post Ad Bottom Sheet
    if (showPostAdSheet) {
        ModalBottomSheet(
            onDismissRequest = { showPostAdSheet = false },
            containerColor = MarsaWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text("نشر إعلان جديد في سوق المستعمل", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                Text("تواصل مباشرة مع آلاف المشترين في مدينتك بدون وسيط", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = adTitle,
                    onValueChange = { adTitle = it },
                    label = { Text("عنوان الإعلان بدقة") },
                    placeholder = { Text("مثال: تويوتا كورولا 2020 فحص وكالة") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = adPrice,
                    onValueChange = { adPrice = it },
                    label = { Text("السعر المطلوب (ريال يمني)") },
                    placeholder = { Text("مثال: 450000") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = adCity,
                    onValueChange = { adCity = it },
                    label = { Text("المدينة والحي") },
                    placeholder = { Text("صنعاء - حدة") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = adDesc,
                    onValueChange = { adDesc = it },
                    label = { Text("وصف السلعة، الملحقات، وسبب البيع") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    shape = RoundedCornerShape(10.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))

                MarsaPrimaryButton(
                    text = "نشر الإعلان مجاناً",
                    onClick = {
                        val priceNum = adPrice.toDoubleOrNull() ?: 0.0
                        if (adTitle.isNotBlank() && priceNum > 0) {
                            onPostAd(adTitle, adCategory, priceNum, adCondition, adCity, adDesc)
                            showPostAdSheet = false
                            adTitle = ""
                            adPrice = ""
                            adDesc = ""
                        }
                    },
                    backgroundColor = ServiceUsed,
                    modifier = Modifier.testTag("submit_used_ad_button")
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
