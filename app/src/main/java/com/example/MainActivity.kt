package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppRole
import com.example.model.ServiceType
import com.example.state.MarsaViewModel
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.MarsaLightGray
import com.example.ui.theme.MarsaNavy
import com.example.ui.theme.MarsaTheme
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MarsaTheme {
                val viewModel: MarsaViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                var showAddressPicker by remember { mutableStateOf(false) }
                var showNotificationsDialog by remember { mutableStateOf(false) }

                // System Back Button Handling
                BackHandler(enabled = uiState.currentScreen != "home" || uiState.currentRole != AppRole.CUSTOMER) {
                    if (uiState.currentRole != AppRole.CUSTOMER) {
                        viewModel.setAppRole(AppRole.CUSTOMER)
                    } else if (uiState.currentScreen != "home") {
                        viewModel.navigateTo("home")
                    }
                }

                // Main App Layout Scaffold based on Role
                when (uiState.currentRole) {
                    AppRole.PARTNER -> {
                        PartnerPortalScreen(
                            uiState = uiState,
                            onSwitchRole = { viewModel.setAppRole(it) },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    AppRole.DRIVER -> {
                        DriverPortalScreen(
                            uiState = uiState,
                            onToggleOnline = { viewModel.toggleDriverOnline() },
                            onAcceptRide = { viewModel.acceptDriverRide() },
                            onSwitchRole = { viewModel.setAppRole(it) },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    AppRole.ADMIN -> {
                        AdminOperationsScreen(
                            uiState = uiState,
                            onSwitchRole = { viewModel.setAppRole(it) },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    AppRole.CUSTOMER -> {
                        val isBottomBarVisible = uiState.currentScreen in listOf(
                            "home", "orders", "wallet", "chat", "profile"
                        )

                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            topBar = {
                                if (uiState.currentScreen == "home") {
                                    MarsaTopBar(
                                        selectedAddress = uiState.selectedAddress,
                                        currentRole = uiState.currentRole,
                                        onRoleSelected = { viewModel.setAppRole(it) },
                                        onAddressClick = { showAddressPicker = true },
                                        onSearchClick = { viewModel.navigateTo("search") },
                                        onNotificationsClick = { showNotificationsDialog = true },
                                        unreadNotificationsCount = uiState.notifications.count { !it.isRead }
                                    )
                                }
                            },
                            bottomBar = {
                                if (isBottomBarVisible) {
                                    MarsaBottomBar(
                                        currentScreen = uiState.currentScreen,
                                        onTabSelected = { route -> viewModel.navigateTo(route) },
                                        ordersCount = uiState.orders.size,
                                        chatUnreadCount = uiState.chatThreads.sumOf { it.unreadCount }
                                    )
                                }
                            }
                        ) { innerPadding ->
                            val contentModifier = Modifier
                                .fillMaxSize()
                                .padding(
                                    bottom = if (isBottomBarVisible) innerPadding.calculateBottomPadding() else 0.dp,
                                    top = if (uiState.currentScreen == "home") innerPadding.calculateTopPadding() else 0.dp
                                )

                            when (uiState.currentScreen) {
                                "home" -> {
                                    HomeScreen(
                                        uiState = uiState,
                                        onNavigate = { screen, service -> viewModel.navigateTo(screen, service) },
                                        onProductClick = { prod ->
                                            viewModel.selectProduct(prod)
                                            viewModel.navigateTo("shopping")
                                        },
                                        onRestaurantClick = { rest ->
                                            viewModel.selectRestaurant(rest)
                                            viewModel.navigateTo("food")
                                        },
                                        onHotelClick = { hotel ->
                                            viewModel.selectHotel(hotel)
                                            viewModel.navigateTo("hotels")
                                        },
                                        onTopupClick = { viewModel.navigateTo("wallet") },
                                        onTransferClick = { viewModel.navigateTo("wallet") },
                                        modifier = contentModifier
                                    )
                                }
                                "shopping" -> {
                                    ShoppingScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onProductSelect = { viewModel.selectProduct(it) },
                                        onAddToCart = { prod, qty -> viewModel.addToCart(prod, qty) },
                                        onUpdateQuantity = { id, delta -> viewModel.updateCartItemQuantity(id, delta) },
                                        onCheckout = { viewModel.checkoutShoppingCart() },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "food" -> {
                                    FoodScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onSelectRestaurant = { viewModel.selectRestaurant(it) },
                                        onAddToCart = { item, rest -> viewModel.addFoodToCart(item, rest) },
                                        onCheckoutFood = { viewModel.checkoutFoodOrder() },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "rides" -> {
                                    RidesScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onSelectRideClass = { viewModel.selectRideClass(it) },
                                        onRequestRide = { p, d -> viewModel.requestRide(p, d) },
                                        onCancelRide = { viewModel.cancelActiveRide() },
                                        onChatWithDriver = { viewModel.navigateTo("chat") },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "hotels" -> {
                                    HotelsScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onSelectHotel = { viewModel.selectHotel(it) },
                                        onBookRoom = { hotel, room, cin, cout, nights, guests ->
                                            viewModel.bookHotelRoom(hotel, room, cin, cout, nights, guests)
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "weddings" -> {
                                    WeddingsScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onSelectTab = { viewModel.setWeddingTab(it) },
                                        onSelectVendor = { viewModel.selectWeddingVendor(it) },
                                        onSubmitEnquiry = { vendor, pkg, notes ->
                                            viewModel.submitWeddingEnquiry(vendor, pkg, notes)
                                        },
                                        onToggleChecklist = { viewModel.toggleChecklistItem(it) },
                                        onAddGuest = { name, side, count ->
                                            viewModel.addWeddingGuest(name, side, count)
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "wholesale" -> {
                                    WholesaleScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onSubmitRFQ = { name, qty, budget, notes ->
                                            viewModel.submitRFQ(name, qty, budget, notes)
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "used" -> {
                                    UsedScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onSelectAd = { viewModel.selectUsedAd(it) },
                                        onPostAd = { title, cat, price, cond, city, desc ->
                                            viewModel.postUsedAd(title, cat, price, cond, city, desc)
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "delivery" -> {
                                    DeliveryScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onRequestDelivery = { p, d, type, recName, recPhone ->
                                            viewModel.requestDelivery(p, d, type, recName, recPhone)
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "orders" -> {
                                    OrdersScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onOrderClick = { /* View order detail */ },
                                        modifier = contentModifier
                                    )
                                }
                                "wallet" -> {
                                    WalletScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onTopup = { amount, source -> viewModel.topupWallet(amount, source) },
                                        onTransfer = { amount, phone -> viewModel.transferWallet(amount, phone) },
                                        modifier = contentModifier
                                    )
                                }
                                "chat" -> {
                                    ChatScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onSelectThread = { viewModel.selectChatThread(it) },
                                        onSendMessage = { viewModel.sendChatMessage(it) },
                                        modifier = contentModifier
                                    )
                                }
                                "profile" -> {
                                    ProfileScreen(
                                        uiState = uiState,
                                        onRoleChange = { viewModel.setAppRole(it) },
                                        onAddressClick = { showAddressPicker = true },
                                        onNavigateToSupport = { viewModel.navigateTo("support") },
                                        modifier = contentModifier
                                    )
                                }
                                "search" -> {
                                    UniversalSearchScreen(
                                        uiState = uiState,
                                        onBack = { viewModel.navigateTo("home") },
                                        onQueryChange = { viewModel.onSearchQueryChanged(it) },
                                        onResultClick = { res ->
                                            when (res.serviceType) {
                                                ServiceType.SHOPPING -> viewModel.navigateTo("shopping")
                                                ServiceType.FOOD -> viewModel.navigateTo("food")
                                                ServiceType.RIDES -> viewModel.navigateTo("rides")
                                                ServiceType.HOTELS -> viewModel.navigateTo("hotels")
                                                ServiceType.WEDDINGS -> viewModel.navigateTo("weddings")
                                                ServiceType.WHOLESALE -> viewModel.navigateTo("wholesale")
                                                ServiceType.USED -> viewModel.navigateTo("used")
                                                ServiceType.DELIVERY -> viewModel.navigateTo("delivery")
                                                ServiceType.WALLET -> viewModel.navigateTo("wallet")
                                            }
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                "support" -> {
                                    SupportScreen(
                                        onBack = { viewModel.navigateTo("profile") },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                            }
                        }

                        // Address Picker Bottom Sheet
                        if (showAddressPicker) {
                            AddressPickerSheet(
                                addresses = uiState.savedAddresses,
                                selectedAddress = uiState.selectedAddress,
                                onSelectAddress = { viewModel.selectAddress(it) },
                                onAddAddress = { title, city, details ->
                                    // add new address
                                },
                                onDismiss = { showAddressPicker = false }
                            )
                        }

                        // Notifications Dialog
                        if (showNotificationsDialog) {
                            AlertDialog(
                                onDismissRequest = { showNotificationsDialog = false },
                                title = {
                                    Text(
                                        text = "الإشعارات والتنبيهات المباشرة 🔔",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = MarsaNavy
                                        )
                                    )
                                },
                                text = {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        uiState.notifications.forEach { notif ->
                                            Surface(
                                                shape = RoundedCornerShape(8.dp),
                                                color = if (notif.isRead) MarsaLightGray else Color(0xFFE8F8F6),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Column(modifier = Modifier.padding(10.dp)) {
                                                    Text(
                                                        text = notif.title,
                                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                                    )
                                                    Text(
                                                        text = notif.body,
                                                        style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                                                    )
                                                    Text(
                                                        text = notif.timestamp,
                                                        style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                },
                                confirmButton = {
                                    Button(
                                        onClick = {
                                            showNotificationsDialog = false
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = MarsaNavy)
                                    ) {
                                        Text("تم الاطلاع على الكل")
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
