package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MockDataProvider
import com.example.model.*
import com.example.state.MarsaUiState
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    uiState: MarsaUiState,
    onNavigate: (String, ServiceType?) -> Unit,
    onProductClick: (Product) -> Unit,
    onRestaurantClick: (Restaurant) -> Unit,
    onHotelClick: (Hotel) -> Unit,
    onTopupClick: () -> Unit,
    onTransferClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MarsaLightGray),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // 1. Clean Minimalism Hero Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .clickable { onNavigate("weddings", ServiceType.WEDDINGS) },
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(MarsaPetroleum, MarsaNavy)
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MarsaTurquoise,
                            modifier = Modifier.padding(bottom = 10.dp)
                        ) {
                            Text(
                                text = "عرض خاص",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MarsaNavy
                                )
                            )
                        }

                        Text(
                            text = "نظم زفافك\nبلمسة واحدة",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.Black,
                                color = MarsaWhite,
                                lineHeight = 28.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "اكتشف باقات الأعراس الملكية وموردي المناسبات المعتمدين",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MarsaAqua,
                                fontSize = 12.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = { onNavigate("weddings", ServiceType.WEDDINGS) },
                            colors = ButtonDefaults.buttonColors(containerColor = MarsaWhite),
                            shape = RoundedCornerShape(20.dp),
                            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = "ابدأ التخطيط",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MarsaNavy
                                )
                            )
                        }
                    }
                }
            }
        }

        // 2. Active Order Tracker Card (Clean Minimalist)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .clickable { onNavigate("orders", null) },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MarsaLightGray),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Fastfood,
                                contentDescription = null,
                                tint = MarsaPetroleum,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "طلبك الأخير قيد التحضير",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                            )
                            Text(
                                text = "مطعم البركة • يصل خلال 15 دقيقة",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = TextMuted,
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE8F8F6)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "35%",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MarsaTurquoise,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }
        }

        // 3. The 8 Main Core Services Grid
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(top = 10.dp, bottom = 4.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "منظومة خدمات مرسى",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MarsaNavy
                            )
                        )
                        Text(
                            text = "8 خدمات متكاملة",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MarsaPetroleum,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                    ServiceGrid(
                        onServiceClick = { service ->
                            onNavigate(getScreenForService(service), service)
                        }
                    )
                }
            }
        }

        // 3. Quick Wallet & Rewards Card
        item {
            WalletQuickWidget(
                balance = uiState.walletSummary.availableBalance,
                points = uiState.currentUser.rewardPoints,
                tier = uiState.currentUser.tier,
                onWalletClick = { onNavigate("wallet", ServiceType.WALLET) },
                onTopupClick = onTopupClick,
                onTransferClick = onTransferClick
            )
        }

        // 4. Active Ride / Order live status (if active)
        if (uiState.activeRide != null) {
            item {
                ActiveRideHomeWidget(
                    ride = uiState.activeRide,
                    onClick = { onNavigate("rides", ServiceType.RIDES) }
                )
            }
        }

        // 5. Wedding Planner Smart Teaser Card
        item {
            WeddingPlannerHomeWidget(
                bride = uiState.brideProfile,
                onClick = { onNavigate("weddings", ServiceType.WEDDINGS) }
            )
        }

        // 6. Flash Deals & Shopping Section
        item {
            SectionHeader(
                title = "عروض التسوق الخاطفة ⚡",
                subtitle = "منتجات مختارة بأقوى الخصومات",
                actionText = "عرض المتجر",
                onActionClick = { onNavigate("shopping", ServiceType.SHOPPING) }
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(MockDataProvider.products) { product ->
                    ProductHomeCard(
                        product = product,
                        onClick = { onProductClick(product) }
                    )
                }
            }
        }

        // 7. Top Restaurants Nearby Section
        item {
            Spacer(modifier = Modifier.height(8.dp))
            SectionHeader(
                title = "مطاعم مميزة بالقرب منك 🍔",
                subtitle = "توصيل ساخن وسريع حتى بابك",
                actionText = "جميع المطاعم",
                onActionClick = { onNavigate("food", ServiceType.FOOD) }
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(MockDataProvider.restaurants) { restaurant ->
                    RestaurantHomeCard(
                        restaurant = restaurant,
                        onClick = { onRestaurantClick(restaurant) }
                    )
                }
            }
        }

        // 8. Hotels & Accommodation Highlights
        item {
            Spacer(modifier = Modifier.height(8.dp))
            SectionHeader(
                title = "فنادق وإقامات فاخرة 🏨",
                subtitle = "احجز غرفتك بأفضل الأسعار مع تأكيد فوري",
                actionText = "استكشف الفنادق",
                onActionClick = { onNavigate("hotels", ServiceType.HOTELS) }
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MockDataProvider.hotels.forEach { hotel ->
                    HotelHomeCard(
                        hotel = hotel,
                        onClick = { onHotelClick(hotel) }
                    )
                }
            }
        }

        // 9. Wholesale & Used Cross-Sell Banner
        item {
            Spacer(modifier = Modifier.height(12.dp))
            CrossSellDualBanner(
                onWholesaleClick = { onNavigate("wholesale", ServiceType.WHOLESALE) },
                onUsedClick = { onNavigate("used", ServiceType.USED) }
            )
        }
    }
}

// -------------------------------------------------------------
// Home Sub-Components
// -------------------------------------------------------------

@Composable
fun PromoBannerCard(
    banner: PromoBanner,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(290.dp)
            .height(130.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = banner.backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MarsaWhite.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = banner.discountText,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MarsaWhite,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                    ServiceBadge(banner.serviceType)
                }

                Column {
                    Text(
                        text = banner.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MarsaWhite
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = banner.description,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MarsaWhite.copy(alpha = 0.85f),
                            fontSize = 11.sp
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "كود: ${banner.code}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MarsaAqua,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = "استكشف الآن ←",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MarsaWhite,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun WalletQuickWidget(
    balance: Double,
    points: Int,
    tier: RewardTier,
    onWalletClick: () -> Unit,
    onTopupClick: () -> Unit,
    onTransferClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaNavy),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AccountBalanceWallet,
                        contentDescription = null,
                        tint = MarsaAqua,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "محفظة مرسى الموحدة",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = MarsaLightGray,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MarsaAqua.copy(alpha = 0.2f),
                    modifier = Modifier.clickable { onWalletClick() }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${tier.titleArabic} • $points نقطة",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MarsaAqua,
                                fontWeight = FontWeight.Bold
                            )
                        )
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
                    Text(
                        text = "الرصيد المتاح",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MarsaLightGray.copy(alpha = 0.7f),
                            fontSize = 11.sp
                        )
                    )
                    Text(
                        text = "%,.0f ريال".format(balance),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MarsaWhite,
                            fontSize = 22.sp
                        )
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onTopupClick,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MarsaTurquoise),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = MarsaNavy, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("إيداع", color = MarsaNavy, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }

                    Button(
                        onClick = onTransferClick,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B2E5C)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Send, contentDescription = null, tint = MarsaWhite, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("تحويل", color = MarsaWhite, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun ActiveRideHomeWidget(
    ride: ActiveRide,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F8F6)),
        border = androidx.compose.foundation.BorderStroke(1.dp, MarsaTurquoise)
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
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(MarsaTurquoise),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.DirectionsCar, contentDescription = null, tint = MarsaNavy)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "مشوار نشط • ${ride.status.titleArabic}",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MarsaNavy
                        )
                    )
                    Text(
                        text = "إلى: ${ride.dropoffLocation}",
                        style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = MarsaPetroleum)
        }
    }
}

@Composable
fun WeddingPlannerHomeWidget(
    bride: BrideProfile,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF5F5)),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFD6DC))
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
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(ServiceWeddings),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Celebration, contentDescription = null, tint = MarsaWhite)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "منظومة تجهيز الأعراس 💍",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = ServiceWeddings
                        )
                    )
                    Text(
                        text = "بقي ${bride.daysRemaining} يومًا على المناسبة • ${bride.guestsCount} ضيف",
                        style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                    )
                }
            }
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = ServiceWeddings.copy(alpha = 0.15f)
            ) {
                Text(
                    text = "مخطط الزفاف",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = ServiceWeddings,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

@Composable
fun ProductHomeCard(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(170.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(105.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MarsaLightGray),
                contentAlignment = Alignment.Center
            ) {
                if (product.imageRes != null) {
                    Image(
                        painter = painterResource(id = product.imageRes),
                        contentDescription = product.name,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.ShoppingBag,
                        contentDescription = null,
                        modifier = Modifier.size(36.dp),
                        tint = MarsaPetroleum.copy(alpha = 0.6f)
                    )
                }
                if (product.isFlashDeal) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(6.dp),
                        shape = RoundedCornerShape(6.dp),
                        color = StateError
                    ) {
                        Text(
                            text = "عرض خاطف",
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MarsaWhite,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.name,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = TextPrimary
                ),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = product.storeName,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = TextMuted,
                    fontSize = 11.sp
                ),
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "%,.0f ر.ي".format(product.price),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MarsaNavy,
                        fontSize = 13.sp
                    )
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = StateWarning,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = product.rating.toString(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun RestaurantHomeCard(
    restaurant: Restaurant,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(220.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            if (restaurant.imageRes != null) {
                Image(
                    painter = painterResource(id = restaurant.imageRes),
                    contentDescription = restaurant.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(90.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(90.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFEF3C7)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Restaurant,
                        contentDescription = null,
                        modifier = Modifier.size(34.dp),
                        tint = ServiceFood
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = restaurant.name,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = restaurant.cuisine,
                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, fontSize = 11.sp),
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "⏱ ${restaurant.deliveryTime}",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = TextMuted)
                )
                Text(
                    text = "توصيل %,.0f ر.ي".format(restaurant.deliveryFee),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MarsaPetroleum
                    )
                )
            }
        }
    }
}

@Composable
fun HotelHomeCard(
    hotel: Hotel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (hotel.imageRes != null) {
                Image(
                    painter = painterResource(id = hotel.imageRes),
                    contentDescription = hotel.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEDE9FE)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Hotel,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = ServiceHotels
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = hotel.name,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = "📍 ${hotel.location}",
                    style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, fontSize = 11.sp)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "%,.0f ر.ي / ليلة".format(hotel.pricePerNight),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MarsaNavy
                        )
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = StateWarning, modifier = Modifier.size(13.dp))
                        Text(
                            text = "${hotel.rating} (${hotel.stars} نجوم)",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CrossSellDualBanner(
    onWholesaleClick: () -> Unit,
    onUsedClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Wholesale card
        Card(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(16.dp))
                .clickable { onWholesaleClick() },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFA7F3D0))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(ServiceWholesale),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Inventory2, contentDescription = null, tint = MarsaWhite, modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "سوق الجملة B2B",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = ServiceWholesale
                    )
                )
                Text(
                    text = "أسعار للمتاجر والشركات",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = TextSecondary)
                )
            }
        }

        // Used Classifieds card
        Card(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(16.dp))
                .clickable { onUsedClick() },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FDF4)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBBF7D0))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(ServiceUsed),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Autorenew, contentDescription = null, tint = MarsaWhite, modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "سوق المستعمل",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = ServiceUsed
                    )
                )
                Text(
                    text = "بيع واشترِ بضمان مرسى",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = TextSecondary)
                )
            }
        }
    }
}

fun getScreenForService(service: ServiceType): String {
    return when (service) {
        ServiceType.SHOPPING -> "shopping"
        ServiceType.FOOD -> "food"
        ServiceType.RIDES -> "rides"
        ServiceType.HOTELS -> "hotels"
        ServiceType.WEDDINGS -> "weddings"
        ServiceType.WHOLESALE -> "wholesale"
        ServiceType.USED -> "used"
        ServiceType.DELIVERY -> "delivery"
        ServiceType.WALLET -> "wallet"
    }
}
