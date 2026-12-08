package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.example.model.CartItem
import com.example.model.Product
import com.example.state.MarsaUiState
import com.example.ui.components.*
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onProductSelect: (Product?) -> Unit,
    onAddToCart: (Product, Int) -> Unit,
    onUpdateQuantity: (String, Int) -> Unit,
    onCheckout: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategoryId by remember { mutableStateOf<String?>("ALL") }
    var isCartSheetOpen by remember { mutableStateOf(false) }

    val filteredProducts = remember(selectedCategoryId) {
        if (selectedCategoryId == "ALL") {
            MockDataProvider.products
        } else {
            MockDataProvider.products.filter { it.categoryId == selectedCategoryId }
        }
    }

    val cartTotal = uiState.shoppingCart.sumOf { it.product.price * it.quantity }
    val cartCount = uiState.shoppingCart.sumOf { it.quantity }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "سوق مرسى الإلكتروني",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MarsaWhite
                            )
                        )
                        Text(
                            text = "منتجات مضمونة مع توصيل فوري",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MarsaAqua,
                                fontSize = 11.sp
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "رجوع", tint = MarsaWhite)
                    }
                },
                actions = {
                    IconButton(onClick = { isCartSheetOpen = true }) {
                        BadgedBox(
                            badge = {
                                if (cartCount > 0) {
                                    Badge(
                                        containerColor = MarsaAqua,
                                        contentColor = MarsaNavy
                                    ) {
                                        Text(text = cartCount.toString())
                                    }
                                }
                            }
                        ) {
                            Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "السلة", tint = MarsaWhite)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MarsaNavy)
            )
        },
        bottomBar = {
            if (cartCount > 0) {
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
                            Text(
                                text = "السلة ($cartCount منتجات)",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                            )
                            Text(
                                text = "%,.0f ريال".format(cartTotal),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MarsaNavy
                                )
                            )
                        }
                        Button(
                            onClick = { isCartSheetOpen = true },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MarsaTurquoise)
                        ) {
                            Text("إتمام الطلب", color = MarsaNavy, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = MarsaNavy, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MarsaLightGray)
        ) {
            // Hero Banner
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .height(170.dp),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_shopping_hero_1786982795538),
                            contentDescription = "سوق مرسى",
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
                                color = MarsaTurquoise,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "توصيل سريع ونقاط مكافأة",
                                    color = MarsaNavy,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "تسوق أفضل المنتجات مع ضمان الاستبدال",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MarsaWhite
                                )
                            )
                            Text(
                                text = "إلكترونيات، عطور، أزياء، وأجهزة منزلية بأفضل الأسعار",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MarsaAqua,
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }
                }
            }

            // Category Filter Chips
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategoryId == "ALL",
                            onClick = { selectedCategoryId = "ALL" },
                            label = { Text("جميع الأقسام") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MarsaNavy,
                                selectedLabelColor = MarsaWhite
                            )
                        )
                    }
                    items(MockDataProvider.productCategories) { cat ->
                        FilterChip(
                            selected = selectedCategoryId == cat.id,
                            onClick = { selectedCategoryId = cat.id },
                            label = { Text(cat.title) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MarsaNavy,
                                selectedLabelColor = MarsaWhite
                            )
                        )
                    }
                }
            }

            // Products Grid
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    for (row in 0 until (filteredProducts.size + 1) / 2) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            for (col in 0 until 2) {
                                val index = row * 2 + col
                                if (index < filteredProducts.size) {
                                    val product = filteredProducts[index]
                                    ProductGridCard(
                                        product = product,
                                        onSelect = { onProductSelect(product) },
                                        onAddToCart = { onAddToCart(product, 1) },
                                        modifier = Modifier.weight(1f)
                                    )
                                } else {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }

    // Product Details Bottom Sheet
    if (uiState.selectedProduct != null) {
        val product = uiState.selectedProduct
        ModalBottomSheet(
            onDismissRequest = { onProductSelect(null) },
            containerColor = MarsaWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(16.dp))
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
                            modifier = Modifier.size(64.dp),
                            tint = MarsaPetroleum
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.storeName,
                        style = MaterialTheme.typography.labelMedium.copy(color = MarsaPetroleum, fontWeight = FontWeight.Bold)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = StateWarning, modifier = Modifier.size(16.dp))
                        Text(text = "${product.rating} (${product.reviewsCount} تقييم)", style = MaterialTheme.typography.bodySmall)
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = TextPrimary)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "%,.0f ر.ي".format(product.price),
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                    )
                    if (product.originalPrice != null) {
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "%,.0f ر.ي".format(product.originalPrice),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = TextMuted,
                                textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = product.description,
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary, lineHeight = 20.sp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                MarsaPrimaryButton(
                    text = "إضافة إلى السلة",
                    onClick = {
                        onAddToCart(product, 1)
                        onProductSelect(null)
                    },
                    icon = Icons.Default.AddShoppingCart,
                    backgroundColor = MarsaNavy
                )
            }
        }
    }

    // Shopping Cart & Checkout Bottom Sheet
    if (isCartSheetOpen) {
        ModalBottomSheet(
            onDismissRequest = { isCartSheetOpen = false },
            containerColor = MarsaWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = "سلة التسوق والمشتريات",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
                Spacer(modifier = Modifier.height(14.dp))

                if (uiState.shoppingCart.isEmpty()) {
                    EmptyStateCard(
                        title = "السلة فارغة حالياً",
                        description = "أضف منتجات من المتجر واستمتع بتوصيل فوري حتى بابك",
                        icon = Icons.Default.RemoveShoppingCart
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f, fill = false),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.shoppingCart) { item ->
                            CartItemRow(
                                item = item,
                                onAdd = { onUpdateQuantity(item.product.id, 1) },
                                onRemove = { onUpdateQuantity(item.product.id, -1) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = BorderColor)
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("رسوم التوصيل:", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                        Text("500 ر.ي", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("الإجمالي الكلي:", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                        Text("%,.0f ر.ي".format(cartTotal + 500.0), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    MarsaPrimaryButton(
                        text = "تأكيد الطلب والدفع من المحفظة",
                        onClick = {
                            onCheckout()
                            isCartSheetOpen = false
                        },
                        icon = Icons.Default.CheckCircle,
                        backgroundColor = MarsaNavy
                    )
                }
            }
        }
    }
}

@Composable
fun ProductGridCard(
    product: Product,
    onSelect: () -> Unit,
    onAddToCart: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onSelect() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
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
                        modifier = Modifier.size(40.dp),
                        tint = MarsaPetroleum
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.name,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextPrimary),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "%,.0f ر.ي".format(product.price),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onAddToCart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(34.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8F8F6)),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = MarsaPetroleum, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("إضافة للسلة", color = MarsaPetroleum, fontWeight = FontWeight.Bold, fontSize = 11.sp)
            }
        }
    }
}

@Composable
fun CartItemRow(
    item: CartItem,
    onAdd: () -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaLightGray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (item.product.imageRes != null) {
                Image(
                    painter = painterResource(id = item.product.imageRes),
                    contentDescription = item.product.name,
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(10.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.product.name, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), maxLines = 1)
                Text(text = "%,.0f ر.ي".format(item.product.price), style = MaterialTheme.typography.bodySmall.copy(color = MarsaNavy, fontWeight = FontWeight.Bold))
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onRemove, modifier = Modifier.size(30.dp)) {
                    Icon(imageVector = Icons.Default.Remove, contentDescription = "إنقاص", tint = StateError, modifier = Modifier.size(16.dp))
                }
                Text(text = item.quantity.toString(), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), modifier = Modifier.padding(horizontal = 6.dp))
                IconButton(onClick = onAdd, modifier = Modifier.size(30.dp)) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "زيادة", tint = MarsaPetroleum, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}
