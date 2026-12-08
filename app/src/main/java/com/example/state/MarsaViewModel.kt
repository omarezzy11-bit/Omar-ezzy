package com.example.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.MockDataProvider
import com.example.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MarsaUiState(
    val currentUser: User = MockDataProvider.currentUser,
    val currentRole: AppRole = AppRole.CUSTOMER,
    val savedAddresses: List<UserAddress> = MockDataProvider.userAddresses,
    val selectedAddress: UserAddress = MockDataProvider.userAddresses.first(),
    
    // Active navigation tab
    val currentScreen: String = "home", // home, orders, wallet, chat, profile, shopping, food, rides, hotels, weddings, wholesale, used, delivery, support, search
    val selectedService: ServiceType? = null,
    
    // Shopping State
    val shoppingCart: List<CartItem> = listOf(
        CartItem(MockDataProvider.products[0], quantity = 1),
        CartItem(MockDataProvider.products[1], quantity = 1)
    ),
    val selectedProduct: Product? = null,
    val shoppingCheckoutSuccess: Boolean = false,
    
    // Food State
    val selectedRestaurant: Restaurant? = null,
    val foodCart: List<FoodCartItem> = listOf(
        FoodCartItem(
            item = MockDataProvider.restaurants[0].menu[0],
            restaurant = MockDataProvider.restaurants[0],
            quantity = 1,
            selectedAddons = listOf("سلطة إضافية", "خبز ملوج ساخن")
        )
    ),
    val activeFoodOrder: UnifiedOrder? = null,
    
    // Ride State
    val activeRide: ActiveRide? = null,
    val ridePickupText: String = "حدة - جوار حديقة النصر",
    val rideDropoffText: String = "السبعين - برج النخبة المالي",
    val selectedRideClass: RideClass = RideClass.PRIVATE,
    val isSearchingRide: Boolean = false,
    
    // Hotel State
    val selectedHotel: Hotel? = null,
    val selectedRoom: HotelRoom? = null,
    val activeHotelBooking: HotelBooking? = null,
    val hotelSearchCity: String = "صنعاء",
    val hotelNightsCount: Int = 2,
    val hotelGuestsCount: Int = 2,
    
    // Wedding Planner State
    val brideProfile: BrideProfile = BrideProfile(),
    val weddingBudgetItems: List<WeddingBudgetItem> = MockDataProvider.initialWeddingBudget,
    val weddingChecklist: List<WeddingChecklistItem> = MockDataProvider.initialWeddingChecklist,
    val weddingGuests: List<WeddingGuest> = MockDataProvider.sampleGuests,
    val selectedWeddingVendor: WeddingVendor? = null,
    val weddingEnquirySubmitted: Boolean = false,
    val weddingActiveTab: Int = 0, // 0: Dashboard, 1: Vendors, 2: Budget, 3: Checklist, 4: Guests
    
    // Wholesale State
    val wholesaleProducts: List<WholesaleProduct> = MockDataProvider.wholesaleProducts,
    val wholesaleCartQuantities: Map<String, Int> = mapOf("W-1" to 10, "W-2" to 5),
    val rfqSubmitted: Boolean = false,
    val rfqHistory: List<RFQRequest> = listOf(
        RFQRequest("RFQ-101", "كرتون زيت نباتي 1.5 لتر", 200, 5000000.0, "تسليم مستودع السبعين", "3 عروض جاهزة للمراجعة")
    ),
    
    // Used Marketplace State
    val usedAds: List<UsedAd> = MockDataProvider.usedAds,
    val selectedUsedAd: UsedAd? = null,
    val adPostedSuccess: Boolean = false,
    
    // Universal Delivery State
    val deliveryPickup: String = "شارع حدة، أمام مطعم القصر",
    val deliveryDropoff: String = "شارع صخر، عمارة الرويشان",
    val selectedDeliveryType: DeliveryPackageType = DeliveryPackageType.DOCS,
    val activeDeliveryRequest: UniversalDeliveryRequest? = null,
    
    // Wallet & FinTech State
    val walletSummary: WalletSummary = WalletSummary(),
    val ledgerEntries: List<LedgerEntry> = MockDataProvider.ledgerEntries,
    val isTopupSheetOpen: Boolean = false,
    val isTransferSheetOpen: Boolean = false,
    
    // Orders / Master Transactions State
    val orders: List<UnifiedOrder> = MockDataProvider.unifiedOrders,
    val selectedOrderFilter: ServiceType? = null,
    
    // Chat & Messages State
    val chatThreads: List<ChatThread> = MockDataProvider.chatThreads,
    val activeChatThread: ChatThread? = null,
    val activeChatMessages: List<ChatMessage> = listOf(
        ChatMessage("M-1", "محمد ناصر", "السلام عليكم ورحمة الله، أنا متوجه إليك الآن وسأصل خلال 4 دقائق بإذن الله", "12:40 م", false),
        ChatMessage("M-2", "عمر الصبري", "وعليكم السلام، أنا بانتظارك أمام البوابة الرئيسية للعمارة", "12:41 م", true),
        ChatMessage("M-3", "محمد ناصر", "تمام يا فندم، سيارتي تويوتا كورولا فضي لوحة ص 48921", "12:42 م", false)
    ),
    
    // Notifications State
    val notifications: List<MarsaNotification> = MockDataProvider.notifications,
    val selectedNotifCategory: NotificationCategory = NotificationCategory.ALL,
    
    // Support State
    val supportTickets: List<SupportTicket> = MockDataProvider.supportTickets,
    
    // Search State
    val searchQuery: String = "",
    val searchResults: List<UniversalSearchResult> = emptyList(),
    val isSearching: Boolean = false,
    
    // Driver Portal State
    val isDriverOnline: Boolean = true,
    val driverTodayEarnings: Double = 18450.0,
    val driverCompletedTrips: Int = 11,
    val incomingDriverRequest: ActiveRide? = null,
    
    // Partner Portal State
    val partnerTodaySales: Double = 345000.0,
    val partnerOrdersCount: Int = 24,
    
    // Operations & Admin State
    val adminMetrics: PlatformMetrics = PlatformMetrics(),
    val liveCourierPins: List<LiveCourierPin> = MockDataProvider.liveCourierPins
)

class MarsaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MarsaUiState())
    val uiState: StateFlow<MarsaUiState> = _uiState.asStateFlow()

    // -------------------------------------------------------------
    // Navigation & Screen Handling
    // -------------------------------------------------------------

    fun navigateTo(screen: String, service: ServiceType? = null) {
        _uiState.update {
            it.copy(
                currentScreen = screen,
                selectedService = service ?: it.selectedService
            )
        }
    }

    fun setAppRole(role: AppRole) {
        _uiState.update { it.copy(currentRole = role) }
    }

    fun selectAddress(address: UserAddress) {
        _uiState.update { it.copy(selectedAddress = address) }
    }

    // -------------------------------------------------------------
    // Universal Search Engine
    // -------------------------------------------------------------

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        if (query.trim().isEmpty()) {
            _uiState.update { it.copy(searchResults = emptyList()) }
            return
        }

        val q = query.trim().lowercase()
        val results = mutableListOf<UniversalSearchResult>()

        // Search Shopping Products
        MockDataProvider.products.filter { it.name.contains(q, ignoreCase = true) || it.description.contains(q, ignoreCase = true) }
            .forEach {
                results.add(UniversalSearchResult(it.id, it.name, "${it.storeName} • ${it.price} ر.ي", ServiceType.SHOPPING, tag = "منتج متجر"))
            }

        // Search Restaurants & Meals
        MockDataProvider.restaurants.filter { it.name.contains(q, ignoreCase = true) || it.cuisine.contains(q, ignoreCase = true) }
            .forEach {
                results.add(UniversalSearchResult(it.id, it.name, "${it.cuisine} • تقييم ★ ${it.rating}", ServiceType.FOOD, tag = "مطعم"))
            }

        // Search Hotels
        MockDataProvider.hotels.filter { it.name.contains(q, ignoreCase = true) || it.location.contains(q, ignoreCase = true) }
            .forEach {
                results.add(UniversalSearchResult(it.id, it.name, "${it.location} • ${it.pricePerNight} ر.ي/ليلة", ServiceType.HOTELS, tag = "فندق"))
            }

        // Search Wedding Vendors
        MockDataProvider.weddingVendors.filter { it.name.contains(q, ignoreCase = true) || it.category.titleArabic.contains(q, ignoreCase = true) }
            .forEach {
                results.add(UniversalSearchResult(it.id, it.name, "${it.category.titleArabic} • تبدأ من ${it.priceStartingFrom} ر.ي", ServiceType.WEDDINGS, tag = "خدمة أعراس"))
            }

        // Search Used Items
        MockDataProvider.usedAds.filter { it.title.contains(q, ignoreCase = true) || it.category.contains(q, ignoreCase = true) }
            .forEach {
                results.add(UniversalSearchResult(it.id, it.title, "${it.category} • ${it.price} ر.ي", ServiceType.USED, tag = "سوق المستعمل"))
            }

        // Search Wholesale
        MockDataProvider.wholesaleProducts.filter { it.name.contains(q, ignoreCase = true) }
            .forEach {
                results.add(UniversalSearchResult(it.id, it.name, "${it.supplierName} • بيع جملة B2B", ServiceType.WHOLESALE, tag = "تجارة جملة"))
            }

        _uiState.update { it.copy(searchResults = results) }
    }

    // -------------------------------------------------------------
    // Shopping & Cart Actions
    // -------------------------------------------------------------

    fun selectProduct(product: Product?) {
        _uiState.update { it.copy(selectedProduct = product) }
    }

    fun addToCart(product: Product, quantity: Int = 1) {
        _uiState.update { state ->
            val existing = state.shoppingCart.find { it.product.id == product.id }
            val newCart = if (existing != null) {
                state.shoppingCart.map {
                    if (it.product.id == product.id) it.copy(quantity = it.quantity + quantity) else it
                }
            } else {
                state.shoppingCart + CartItem(product, quantity)
            }
            state.copy(shoppingCart = newCart)
        }
    }

    fun updateCartItemQuantity(productId: String, delta: Int) {
        _uiState.update { state ->
            val newCart = state.shoppingCart.mapNotNull { item ->
                if (item.product.id == productId) {
                    val newQty = item.quantity + delta
                    if (newQty > 0) item.copy(quantity = newQty) else null
                } else item
            }
            state.copy(shoppingCart = newCart)
        }
    }

    fun checkoutShoppingCart() {
        val total = _uiState.value.shoppingCart.sumOf { it.product.price * it.quantity }
        val newOrder = UnifiedOrder(
            id = "ORD-${System.currentTimeMillis() % 10000}",
            serviceType = ServiceType.SHOPPING,
            title = _uiState.value.shoppingCart.firstOrNull()?.product?.name ?: "طلب تسوق من مرسى",
            providerName = "متاجر مرسى المعتمدة",
            date = "الآن",
            totalAmount = total + 500.0, // shipping
            status = OrderStatus.PREPARING,
            itemsSummary = "${_uiState.value.shoppingCart.size} أصناف مشتراة",
            trackingCode = "MRS-TRK-${System.currentTimeMillis() % 100000}"
        )

        val newLedger = LedgerEntry(
            id = "TXN-${System.currentTimeMillis() % 10000}",
            transactionId = "REF-${System.currentTimeMillis() % 100000}",
            title = "سداد طلب تسوق من المتجر الإلكتروني",
            type = TransactionType.PURCHASE,
            amount = total + 500.0,
            timestamp = "الآن",
            serviceType = ServiceType.SHOPPING,
            referenceId = newOrder.id,
            balanceAfter = _uiState.value.walletSummary.availableBalance - (total + 500.0)
        )

        _uiState.update { state ->
            state.copy(
                orders = listOf(newOrder) + state.orders,
                shoppingCart = emptyList(),
                shoppingCheckoutSuccess = true,
                walletSummary = state.walletSummary.copy(
                    availableBalance = (state.walletSummary.availableBalance - (total + 500.0)).coerceAtLeast(0.0)
                ),
                ledgerEntries = listOf(newLedger) + state.ledgerEntries
            )
        }
    }

    // -------------------------------------------------------------
    // Food Delivery Actions
    // -------------------------------------------------------------

    fun selectRestaurant(restaurant: Restaurant?) {
        _uiState.update { it.copy(selectedRestaurant = restaurant) }
    }

    fun addFoodToCart(item: MenuItem, restaurant: Restaurant) {
        _uiState.update { state ->
            val existing = state.foodCart.find { it.item.id == item.id }
            val newCart = if (existing != null) {
                state.foodCart.map {
                    if (it.item.id == item.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                state.foodCart + FoodCartItem(item, restaurant, quantity = 1)
            }
            state.copy(foodCart = newCart)
        }
    }

    fun checkoutFoodOrder() {
        val total = _uiState.value.foodCart.sumOf { it.item.price * it.quantity } + 400.0
        val newOrder = UnifiedOrder(
            id = "ORD-F-${System.currentTimeMillis() % 10000}",
            serviceType = ServiceType.FOOD,
            title = _uiState.value.foodCart.firstOrNull()?.item?.name ?: "وجبة طعام",
            providerName = _uiState.value.foodCart.firstOrNull()?.restaurant?.name ?: "مطعم مرسى",
            date = "الآن",
            totalAmount = total,
            status = OrderStatus.PREPARING,
            itemsSummary = "${_uiState.value.foodCart.sumOf { it.quantity }} وجبات ساخنة",
            trackingCode = "MRS-FOOD-${System.currentTimeMillis() % 100000}"
        )

        _uiState.update { state ->
            state.copy(
                orders = listOf(newOrder) + state.orders,
                foodCart = emptyList(),
                activeFoodOrder = newOrder
            )
        }
    }

    // -------------------------------------------------------------
    // Rides & Transportation Actions
    // -------------------------------------------------------------

    fun selectRideClass(rideClass: RideClass) {
        _uiState.update { it.copy(selectedRideClass = rideClass) }
    }

    fun requestRide(pickup: String, dropoff: String) {
        _uiState.update {
            it.copy(
                isSearchingRide = true,
                ridePickupText = pickup,
                rideDropoffText = dropoff,
                activeRide = ActiveRide(
                    id = "RD-${System.currentTimeMillis() % 10000}",
                    pickupLocation = pickup,
                    dropoffLocation = dropoff,
                    rideClass = it.selectedRideClass,
                    estimatedFare = it.selectedRideClass.baseFare + (it.selectedRideClass.ratePerKm * 6.5),
                    distanceKm = 6.5,
                    durationMinutes = 14,
                    status = RideStatus.SEARCHING
                )
            )
        }

        // Simulate driver assignment after brief delay
        viewModelScope.launch {
            delay(1500)
            _uiState.update { state ->
                state.copy(
                    isSearchingRide = false,
                    activeRide = state.activeRide?.copy(
                        driver = MockDataProvider.sampleDriver,
                        status = RideStatus.DRIVER_ASSIGNED
                    )
                )
            }
        }
    }

    fun cancelActiveRide() {
        _uiState.update { it.copy(activeRide = null, isSearchingRide = false) }
    }

    // -------------------------------------------------------------
    // Hotel Booking Actions
    // -------------------------------------------------------------

    fun selectHotel(hotel: Hotel?) {
        _uiState.update { it.copy(selectedHotel = hotel, selectedRoom = hotel?.rooms?.firstOrNull()) }
    }

    fun bookHotelRoom(hotel: Hotel, room: HotelRoom, checkIn: String, checkOut: String, nights: Int, guests: Int) {
        val total = room.pricePerNight * nights
        val booking = HotelBooking(
            id = "HB-${System.currentTimeMillis() % 10000}",
            hotel = hotel,
            room = room,
            checkIn = checkIn,
            checkOut = checkOut,
            nights = nights,
            guestsCount = guests,
            totalPrice = total,
            bookingNumber = "MRS-HTL-88301"
        )

        val newOrder = UnifiedOrder(
            id = booking.id,
            serviceType = ServiceType.HOTELS,
            title = "${hotel.name} - ${room.title}",
            providerName = hotel.name,
            date = "اليوم",
            totalAmount = total,
            status = OrderStatus.CONFIRMED,
            itemsSummary = "$nights ليالي لـ $guests ضيوف",
            trackingCode = booking.bookingNumber
        )

        _uiState.update { state ->
            state.copy(
                activeHotelBooking = booking,
                orders = listOf(newOrder) + state.orders
            )
        }
    }

    // -------------------------------------------------------------
    // Wedding Planning Ecosystem Actions
    // -------------------------------------------------------------

    fun setWeddingTab(tabIndex: Int) {
        _uiState.update { it.copy(weddingActiveTab = tabIndex) }
    }

    fun selectWeddingVendor(vendor: WeddingVendor?) {
        _uiState.update { it.copy(selectedWeddingVendor = vendor) }
    }

    fun submitWeddingEnquiry(vendor: WeddingVendor, packageTitle: String, notes: String) {
        _uiState.update { state ->
            state.copy(
                weddingEnquirySubmitted = true,
                orders = listOf(
                    UnifiedOrder(
                        id = "WED-ENQ-${System.currentTimeMillis() % 10000}",
                        serviceType = ServiceType.WEDDINGS,
                        title = "طلب حجز: ${vendor.name}",
                        providerName = vendor.name,
                        date = "اليوم",
                        totalAmount = vendor.priceStartingFrom,
                        status = OrderStatus.PENDING,
                        itemsSummary = "باقة: $packageTitle",
                        trackingCode = "MRS-WED-4902"
                    )
                ) + state.orders
            )
        }
    }

    fun toggleChecklistItem(id: String) {
        _uiState.update { state ->
            state.copy(
                weddingChecklist = state.weddingChecklist.map {
                    if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it
                }
            )
        }
    }

    fun addWeddingGuest(name: String, side: String, count: Int) {
        val newGuest = WeddingGuest("G-${System.currentTimeMillis() % 1000}", name, side, count, "مؤكد")
        _uiState.update { it.copy(weddingGuests = it.weddingGuests + newGuest) }
    }

    // -------------------------------------------------------------
    // Wholesale Actions
    // -------------------------------------------------------------

    fun submitRFQ(productName: String, qty: Int, budget: Double, notes: String) {
        val rfq = RFQRequest(
            id = "RFQ-${System.currentTimeMillis() % 10000}",
            productName = productName,
            requestedQuantity = qty,
            targetBudget = budget,
            notes = notes,
            status = "تم الإرسال لـ 12 مورد معتمد"
        )
        _uiState.update { state ->
            state.copy(
                rfqSubmitted = true,
                rfqHistory = listOf(rfq) + state.rfqHistory
            )
        }
    }

    // -------------------------------------------------------------
    // Used Marketplace Actions
    // -------------------------------------------------------------

    fun selectUsedAd(ad: UsedAd?) {
        _uiState.update { it.copy(selectedUsedAd = ad) }
    }

    fun postUsedAd(title: String, category: String, price: Double, condition: AdCondition, city: String, desc: String) {
        val newAd = UsedAd(
            id = "AD-${System.currentTimeMillis() % 10000}",
            title = title,
            category = category,
            price = price,
            condition = condition,
            city = city,
            publishDate = "الآن",
            seller = MockDataProvider.sampleSeller,
            description = desc
        )
        _uiState.update { state ->
            state.copy(
                usedAds = listOf(newAd) + state.usedAds,
                adPostedSuccess = true
            )
        }
    }

    // -------------------------------------------------------------
    // Universal Delivery Actions
    // -------------------------------------------------------------

    fun requestDelivery(pickup: String, dropoff: String, packageType: DeliveryPackageType, recipient: String, phone: String) {
        val req = UniversalDeliveryRequest(
            id = "DLV-${System.currentTimeMillis() % 10000}",
            pickupAddress = pickup,
            dropoffAddress = dropoff,
            packageType = packageType,
            recipientName = recipient,
            recipientPhone = phone,
            estimatedDistanceKm = 4.8,
            price = packageType.basePrice + (4.8 * 80.0),
            deliveryTimeMinutes = 20,
            status = OrderStatus.ON_THE_WAY
        )

        val newOrder = UnifiedOrder(
            id = req.id,
            serviceType = ServiceType.DELIVERY,
            title = "توصيل: ${packageType.titleArabic}",
            providerName = "مندوب مرسى: عصام",
            date = "الآن",
            totalAmount = req.price,
            status = OrderStatus.ON_THE_WAY,
            itemsSummary = "من $pickup إلى $dropoff",
            trackingCode = "MRS-DLV-391"
        )

        _uiState.update { state ->
            state.copy(
                activeDeliveryRequest = req,
                orders = listOf(newOrder) + state.orders
            )
        }
    }

    // -------------------------------------------------------------
    // Wallet & FinTech Actions
    // -------------------------------------------------------------

    fun topupWallet(amount: Double, sourceName: String) {
        val newEntry = LedgerEntry(
            id = "TXN-${System.currentTimeMillis() % 10000}",
            transactionId = "DEP-${System.currentTimeMillis() % 100000}",
            title = "إيداع رصيد بالمحفظة ($sourceName)",
            type = TransactionType.TOPUP,
            amount = amount,
            timestamp = "الآن",
            serviceType = ServiceType.WALLET,
            referenceId = "PAY-SYS-01",
            balanceAfter = _uiState.value.walletSummary.availableBalance + amount
        )

        _uiState.update { state ->
            state.copy(
                walletSummary = state.walletSummary.copy(
                    availableBalance = state.walletSummary.availableBalance + amount
                ),
                ledgerEntries = listOf(newEntry) + state.ledgerEntries,
                isTopupSheetOpen = false
            )
        }
    }

    fun transferWallet(amount: Double, recipientPhone: String) {
        if (_uiState.value.walletSummary.availableBalance < amount) return

        val newEntry = LedgerEntry(
            id = "TXN-${System.currentTimeMillis() % 10000}",
            transactionId = "TRF-${System.currentTimeMillis() % 100000}",
            title = "تحويل مالي إلى المستفيد ($recipientPhone)",
            type = TransactionType.TRANSFER_OUT,
            amount = amount,
            timestamp = "الآن",
            serviceType = ServiceType.WALLET,
            referenceId = "P2P-TRF-09",
            balanceAfter = _uiState.value.walletSummary.availableBalance - amount
        )

        _uiState.update { state ->
            state.copy(
                walletSummary = state.walletSummary.copy(
                    availableBalance = state.walletSummary.availableBalance - amount
                ),
                ledgerEntries = listOf(newEntry) + state.ledgerEntries,
                isTransferSheetOpen = false
            )
        }
    }

    // -------------------------------------------------------------
    // Chat & Messaging Actions
    // -------------------------------------------------------------

    fun selectChatThread(thread: ChatThread?) {
        _uiState.update { it.copy(activeChatThread = thread) }
    }

    fun sendChatMessage(text: String) {
        if (text.trim().isEmpty()) return
        val msg = ChatMessage(
            id = "MSG-${System.currentTimeMillis()}",
            senderName = _uiState.value.currentUser.name,
            messageText = text.trim(),
            timestamp = "الآن",
            isFromMe = true
        )
        _uiState.update { state ->
            state.copy(activeChatMessages = state.activeChatMessages + msg)
        }
    }

    // -------------------------------------------------------------
    // Driver Portal Actions
    // -------------------------------------------------------------

    fun toggleDriverOnline() {
        _uiState.update { it.copy(isDriverOnline = !it.isDriverOnline) }
    }

    fun acceptDriverRide() {
        _uiState.update { state ->
            state.copy(
                driverTodayEarnings = state.driverTodayEarnings + 2400.0,
                driverCompletedTrips = state.driverCompletedTrips + 1,
                incomingDriverRequest = null
            )
        }
    }
}
