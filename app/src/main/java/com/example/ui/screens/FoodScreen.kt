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
import androidx.compose.material.icons.outlined.*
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
import com.example.model.MenuItem
import com.example.model.Restaurant
import com.example.state.MarsaUiState
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onSelectRestaurant: (Restaurant?) -> Unit,
    onAddToCart: (MenuItem, Restaurant) -> Unit,
    onCheckoutFood: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isFoodCartOpen by remember { mutableStateOf(false) }
    val foodCartTotal = uiState.foodCart.sumOf { it.item.price * it.quantity }
    val foodCartCount = uiState.foodCart.sumOf { it.quantity }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (uiState.selectedRestaurant != null) uiState.selectedRestaurant.name else "مطاعم ومأكولات مرسى",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (uiState.selectedRestaurant != null) uiState.selectedRestaurant.cuisine else "أشهى الوجبات والمطاعم مع توصيل ساخن",
                            style = MaterialTheme.typography.bodySmall.copy(color = MarsaAqua, fontSize = 11.sp),
                            maxLines = 1
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = {
                        if (uiState.selectedRestaurant != null) {
                            onSelectRestaurant(null)
                        } else {
                            onBack()
                        }
                    }) {
                        Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "رجوع", tint = MarsaWhite)
                    }
                },
                actions = {
                    IconButton(onClick = { isFoodCartOpen = true }) {
                        BadgedBox(
                            badge = {
                                if (foodCartCount > 0) {
                                    Badge(containerColor = MarsaAqua, contentColor = MarsaNavy) {
                                        Text(text = foodCartCount.toString())
                                    }
                                }
                            }
                        ) {
                            Icon(imageVector = Icons.Default.ShoppingBag, contentDescription = "سلة الطعام", tint = MarsaWhite)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MarsaNavy)
            )
        },
        bottomBar = {
            if (foodCartCount > 0) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding(),
                    color = MarsaWhite,
                    tonalElevation = 8.dp,
                    shadowElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "سلة الوجبات ($foodCartCount)", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                            Text(text = "%,.0f ريال".format(foodCartTotal), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        }
                        Button(
                            onClick = { isFoodCartOpen = true },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ServiceFood)
                        ) {
                            Text("تأكيد طلب الطعام", color = MarsaWhite, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = MarsaWhite, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        if (uiState.selectedRestaurant == null) {
            // All Restaurants List View
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(MarsaLightGray),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Hero Banner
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
                                painter = painterResource(id = R.drawable.img_food_hero_1786982812626),
                                contentDescription = "مطاعم مرسى",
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
                                    color = ServiceFood,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "توصيل ساخن ومضمون",
                                        color = MarsaWhite,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "أشهى المأكولات والمطاعم الفاخرة بين يديك",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MarsaWhite
                                    )
                                )
                                Text(
                                    text = "مشاوي، برجر كرافت، شاورما شامية، مأكولات بحرية وبيتزا إيطالية",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MarsaAqua,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }
                }

                // Cuisine horizontal categories
                item {
                    Text(
                        text = "تصنيفات المأكولات",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = TextPrimary)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(MockDataProvider.foodCategories) { cat ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MarsaWhite,
                                border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(imageVector = Icons.Default.Restaurant, contentDescription = null, tint = ServiceFood, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = cat.name, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))
                                }
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "المطاعم المميزة بالقرب منك",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = TextPrimary)
                    )
                }

                items(MockDataProvider.restaurants) { restaurant ->
                    RestaurantDetailedCard(
                        restaurant = restaurant,
                        onClick = { onSelectRestaurant(restaurant) }
                    )
                }
            }
        } else {
            // Selected Restaurant Menu View
            val restaurant = uiState.selectedRestaurant
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(MarsaLightGray),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            if (restaurant.imageRes != null) {
                                Image(
                                    painter = painterResource(id = restaurant.imageRes),
                                    contentDescription = restaurant.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(160.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                            }
                            Text(text = restaurant.name, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                            Text(text = restaurant.cuisine, style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(text = "⭐ ${restaurant.rating} (${restaurant.reviewsCount} تقييم)", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))
                                Text(text = "⏱ ${restaurant.deliveryTime}", style = MaterialTheme.typography.bodySmall.copy(color = TextMuted))
                                Text(text = "🛵 توصيل %,.0f ر.ي".format(restaurant.deliveryFee), style = MaterialTheme.typography.bodySmall.copy(color = MarsaPetroleum, fontWeight = FontWeight.Bold))
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "قائمة الوجبات والأطباق",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = TextPrimary)
                    )
                }

                items(restaurant.menu) { menuItem ->
                    MenuItemCard(
                        item = menuItem,
                        onAdd = { onAddToCart(menuItem, restaurant) }
                    )
                }
            }
        }
    }

    // Food Cart Bottom Sheet
    if (isFoodCartOpen) {
        ModalBottomSheet(
            onDismissRequest = { isFoodCartOpen = false },
            containerColor = MarsaWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = "سلة وجبات الطعام",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
                Spacer(modifier = Modifier.height(14.dp))

                if (uiState.foodCart.isEmpty()) {
                    EmptyStateCard(
                        title = "السلة فارغة",
                        description = "اختر أشهى الوجبات من المطاعم لتصلك ساخنة",
                        icon = Icons.Default.Restaurant
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f, fill = false),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.foodCart) { cartItem ->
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
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = cartItem.item.name, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                                        Text(text = "الكمية: ${cartItem.quantity} • %,.0f ر.ي".format(cartItem.item.price * cartItem.quantity), style = MaterialTheme.typography.bodySmall.copy(color = ServiceFood, fontWeight = FontWeight.Bold))
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = BorderColor)
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("رسوم التوصيل السريع:", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                        Text("400 ر.ي", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("الإجمالي الكلي:", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Text("%,.0f ر.ي".format(foodCartTotal + 400.0), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    MarsaPrimaryButton(
                        text = "تأكيد الطلب والدفع",
                        onClick = {
                            onCheckoutFood()
                            isFoodCartOpen = false
                        },
                        icon = Icons.Default.CheckCircle,
                        backgroundColor = ServiceFood
                    )
                }
            }
        }
    }
}

@Composable
fun RestaurantDetailedCard(
    restaurant: Restaurant,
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
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            if (restaurant.imageRes != null) {
                Image(
                    painter = painterResource(id = restaurant.imageRes),
                    contentDescription = restaurant.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFEF3C7)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Restaurant, contentDescription = null, tint = ServiceFood, modifier = Modifier.size(48.dp))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = restaurant.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = StateWarning, modifier = Modifier.size(16.dp))
                    Text(text = "${restaurant.rating} (${restaurant.reviewsCount})", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
                }
            }

            Text(text = restaurant.cuisine, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "⏱ وقت التوصيل: ${restaurant.deliveryTime}", style = MaterialTheme.typography.bodySmall.copy(color = TextMuted))
                Text(text = "توصيل %,.0f ر.ي".format(restaurant.deliveryFee), style = MaterialTheme.typography.labelMedium.copy(color = MarsaPetroleum, fontWeight = FontWeight.Bold))
            }
        }
    }
}

@Composable
fun MenuItemCard(
    item: MenuItem,
    onAdd: () -> Unit,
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
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (item.imageRes != null) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFFEF3C7)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Fastfood, contentDescription = null, tint = ServiceFood, modifier = Modifier.size(32.dp))
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.name, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, color = TextPrimary), maxLines = 1)
                Text(text = item.description, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, fontSize = 11.sp), maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "%,.0f ر.ي".format(item.price), style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                    Button(
                        onClick = onAdd,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8F8F6)),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text("إضافة +", color = MarsaPetroleum, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
