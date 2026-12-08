package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.*

// -------------------------------------------------------------
// Core Enums & Platform Roles
// -------------------------------------------------------------

enum class AppRole(val titleArabic: String) {
    CUSTOMER("تطبيق العميل"),
    PARTNER("بوابة الشركاء والتجار"),
    DRIVER("تطبيق السائق والمندوب"),
    ADMIN("مركز التشغيل والإدارة")
}

enum class ServiceType(
    val titleArabic: String,
    val subtitleArabic: String,
    val accentColor: Color,
    val iconKey: String
) {
    SHOPPING("تسوق", "المتجر الإلكتروني", ServiceShopping, "shopping_bag"),
    FOOD("مطاعم", "طعام ومشروبات", ServiceFood, "restaurant"),
    RIDES("مشاوير", "نقل وتوصيل أفراد", ServiceRides, "directions_car"),
    HOTELS("فنادق", "إقامة وحجوزات", ServiceHotels, "hotel"),
    WEDDINGS("أعراس", "منظومة تخطيط المناسبات", ServiceWeddings, "celebration"),
    WHOLESALE("جملة", "تجارة الأعمال B2B", ServiceWholesale, "inventory_2"),
    USED("مستعمل", "سوق الإعلانات المبوبة", ServiceUsed, "swap_horiz"),
    DELIVERY("توصيل", "طرود ومستندات فورية", ServiceDelivery, "local_shipping"),
    WALLET("محفظة", "الدفع والتحويلات", ServiceWallet, "account_balance_wallet")
}

// -------------------------------------------------------------
// User & Address Models
// -------------------------------------------------------------

data class User(
    val id: String,
    val name: String,
    val phone: String,
    val email: String,
    val avatarUrl: String = "",
    val rewardPoints: Int = 1850,
    val tier: RewardTier = RewardTier.GOLD,
    val activeRole: AppRole = AppRole.CUSTOMER
)

data class UserAddress(
    val id: String,
    val title: String, // "المنزل", "العمل", "مخصص"
    val governorate: String,
    val city: String,
    val district: String,
    val street: String,
    val landmark: String,
    val recipientPhone: String,
    val notes: String = "",
    val isDefault: Boolean = false,
    val lat: Double = 15.3694,
    val lng: Double = 44.1910
)

enum class RewardTier(val titleArabic: String, val minPoints: Int, val perk: String) {
    BRONZE("برونزي", 0, "استرداد 1% نقاط"),
    SILVER("فضي", 500, "استرداد 2% نقاط + عروض حصرية"),
    GOLD("ذهبي", 1500, "توصيل مجاني لـ 3 طلبات شهرياً + 3% كاش باك"),
    PLATINUM("بلاتيني", 4000, "أولوية المشاوير + مدير حساب مخصص")
}

// -------------------------------------------------------------
// Universal Search & Banner Models
// -------------------------------------------------------------

data class UniversalSearchResult(
    val id: String,
    val title: String,
    val subtitle: String,
    val serviceType: ServiceType,
    val imageUrl: String = "",
    val priceOrRating: String = "",
    val tag: String = ""
)

data class PromoBanner(
    val id: String,
    val title: String,
    val description: String,
    val code: String,
    val discountText: String,
    val serviceType: ServiceType,
    val backgroundColor: Color = MarsaNavy
)

// -------------------------------------------------------------
// E-Commerce / Shopping Domain
// -------------------------------------------------------------

data class ProductCategory(
    val id: String,
    val title: String,
    val iconKey: String,
    val count: Int
)

data class Store(
    val id: String,
    val name: String,
    val category: String,
    val rating: Double,
    val salesCount: Int,
    val deliveryTime: String,
    val isVerified: Boolean = true,
    val coverUrl: String = ""
)

data class Product(
    val id: String,
    val name: String,
    val storeId: String,
    val storeName: String,
    val categoryId: String,
    val price: Double,
    val originalPrice: Double? = null,
    val rating: Double = 4.8,
    val reviewsCount: Int = 124,
    val description: String,
    val inStock: Boolean = true,
    val stockCount: Int = 45,
    val colors: List<String> = listOf("كحلي", "فضي", "أسود"),
    val sizes: List<String> = listOf("S", "M", "L", "XL"),
    val isFlashDeal: Boolean = false,
    val badge: String = "الأكثر مبيعاً",
    val imageRes: Int? = null
)

data class CartItem(
    val product: Product,
    var quantity: Int = 1,
    val selectedColor: String = "كحلي",
    val selectedSize: String = "M"
)

enum class OrderStatus(val titleArabic: String, val color: Color) {
    PENDING("قيد المعالجة", StateWarning),
    CONFIRMED("تم التأكيد", StateInfo),
    PREPARING("جاري التجهيز", ServiceFood),
    PICKED_UP("استلمها المندوب", ServiceRides),
    ON_THE_WAY("في الطريق إليك", MarsaTurquoise),
    DELIVERED("تم التوصيل بنجاح", StateSuccess),
    CANCELLED("ملغي", StateError)
}

data class UnifiedOrder(
    val id: String,
    val serviceType: ServiceType,
    val title: String,
    val providerName: String,
    val date: String,
    val totalAmount: Double,
    val status: OrderStatus,
    val itemsSummary: String,
    val trackingCode: String,
    val deliveryAddress: String = "صنعاء - حدة، شارع القدس"
)

// -------------------------------------------------------------
// Food & Restaurant Domain
// -------------------------------------------------------------

data class FoodCategory(
    val id: String,
    val name: String,
    val iconKey: String
)

data class MenuItem(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val rating: Double = 4.9,
    val categoryId: String,
    val isPopular: Boolean = false,
    val customizableOptions: List<String> = listOf("جبنة إضافية (+150 ريال)", "صوص حار (+50 ريال)", "مشروب غازي (+200 ريال)"),
    val imageRes: Int? = null
)

data class Restaurant(
    val id: String,
    val name: String,
    val cuisine: String,
    val rating: Double,
    val reviewsCount: Int,
    val deliveryTime: String,
    val deliveryFee: Double,
    val minOrder: Double,
    val menu: List<MenuItem> = emptyList(),
    val isFeatured: Boolean = true,
    val imageRes: Int? = null
)

data class FoodCartItem(
    val item: MenuItem,
    val restaurant: Restaurant,
    var quantity: Int = 1,
    val selectedAddons: List<String> = emptyList(),
    val notes: String = ""
)

// -------------------------------------------------------------
// Rides / Transportation Domain
// -------------------------------------------------------------

enum class RideClass(val titleArabic: String, val baseFare: Double, val ratePerKm: Double, val capacity: String, val description: String) {
    ECO("اقتصادي", 400.0, 150.0, "4 ركاب", "سيارات مريحة واقتصادية للمشاوير اليومية"),
    PRIVATE("سيارة خاصة", 600.0, 200.0, "4 ركاب", "سيدان حديثة ومكيفة مع سائق مميز"),
    FAMILY("عائلي VIP", 1000.0, 300.0, "6-7 ركاب", "سيارات دفع رباعي ورحبة للعائلات"),
    SCOOTER("دراجة سريعة", 250.0, 90.0, "راكب 1", "تخطي الازدحام بأسرع وقت"),
    CARGO("نقل خفيف", 1200.0, 350.0, "حتى 500 كجم", "وانيت دينا لنقل الأغراض والبضائع")
}

data class Driver(
    val id: String,
    val name: String,
    val rating: Double,
    val tripsCount: Int,
    val carModel: String,
    val plateNumber: String,
    val carColor: String,
    val phone: String,
    val etaMinutes: Int
)

data class ActiveRide(
    val id: String,
    val pickupLocation: String,
    val dropoffLocation: String,
    val rideClass: RideClass,
    val estimatedFare: Double,
    val distanceKm: Double,
    val durationMinutes: Int,
    val driver: Driver? = null,
    val status: RideStatus = RideStatus.SEARCHING
)

enum class RideStatus(val titleArabic: String) {
    SEARCHING("جاري البحث عن أقرب كابتن..."),
    DRIVER_ASSIGNED("تم تعيين الكابتن وهو في الطريق"),
    ARRIVED("وصل الكابتن إلى نقطة الانطلاق"),
    IN_TRANSIT("الرحلة جارية نحو الوجهة"),
    COMPLETED("اكتملت الرحلة بنجاح"),
    CANCELLED("تم إلغاء المشوار")
}

// -------------------------------------------------------------
// Hotels & Hospitality Domain
// -------------------------------------------------------------

data class HotelRoom(
    val id: String,
    val title: String,
    val pricePerNight: Double,
    val maxGuests: Int,
    val bedType: String,
    val amenities: List<String> = listOf("واي فاي فائق السرعة", "إفطار مجاني", "مكيف هواء", "إطلالة على المدينة", "خدمة غرف 24/7"),
    val cancellationPolicy: String = "إلغاء مجاني حتى 24 ساعة قبل الوصول"
)

data class Hotel(
    val id: String,
    val name: String,
    val stars: Int,
    val rating: Double,
    val reviewsCount: Int,
    val location: String,
    val pricePerNight: Double,
    val amenities: List<String>,
    val rooms: List<HotelRoom> = emptyList(),
    val description: String,
    val imageRes: Int? = null
)

data class HotelBooking(
    val id: String,
    val hotel: Hotel,
    val room: HotelRoom,
    val checkIn: String,
    val checkOut: String,
    val nights: Int,
    val guestsCount: Int,
    val totalPrice: Double,
    val bookingNumber: String,
    val qrCodePayload: String = "MARSA-HOTEL-BOOKING-99482"
)

// -------------------------------------------------------------
// Weddings & Events Planning Ecosystem
// -------------------------------------------------------------

enum class WeddingVendorCategory(val titleArabic: String, val iconKey: String) {
    HALLS("القاعات والصالات", "domain"),
    DRESSES("فساتين وزينة العروس", "styler"),
    BEAUTY("التجميل والكوافير", "spa"),
    PHOTOGRAPHY("التصوير والدرون", "photo_camera"),
    DECOR("الكوشة والديكور والورد", "yard"),
    CATERING("البوفيه والضيافة والحلويات", "flatware"),
    SOUND_LIGHT("الصوتيات والشاشات والإضاءة", "speaker_group"),
    CARS("سيارات الزفاف الفاخرة", "directions_car"),
    MANAGEMENT("متعهدو تنظيم الحفلات بالكامل", "event_available")
}

data class WeddingPackage(
    val id: String,
    val title: String, // اقتصادية، ذهبية، ملكية
    val price: Double,
    val features: List<String>
)

data class WeddingVendor(
    val id: String,
    val name: String,
    val category: WeddingVendorCategory,
    val rating: Double,
    val reviewsCount: Int,
    val city: String,
    val priceStartingFrom: Double,
    val packages: List<WeddingPackage> = emptyList(),
    val description: String,
    val availabilityDays: List<String> = listOf("الخميس", "الجمعة", "السبت", "الأحد")
)

data class BrideProfile(
    val eventDate: String = "15 أكتوبر 2026",
    val daysRemaining: Int = 63,
    val totalBudget: Double = 6000000.0,
    val spentBudget: Double = 2750000.0,
    val city: String = "صنعاء",
    val guestsCount: Int = 350
)

data class WeddingBudgetItem(
    val categoryName: String,
    val allocatedAmount: Double,
    val spentAmount: Double
)

data class WeddingChecklistItem(
    val id: String,
    val timelineText: String, // "قبل 6 أشهر", "قبل شهر", "أسبوع المناسبة"
    val taskTitle: String,
    val isCompleted: Boolean = false
)

data class WeddingGuest(
    val id: String,
    val name: String,
    val side: String, // "أهل العروس", "أهل العريس"
    val companionCount: Int = 1,
    val rsvpStatus: String = "مؤكد"
)

// -------------------------------------------------------------
// Wholesale / B2B Domain
// -------------------------------------------------------------

data class WholesalePriceTier(
    val minQuantity: Int,
    val unitType: String, // "حبة", "باكيت (12)", "كرتون (48)", "طبلية"
    val pricePerUnit: Double
)

data class WholesaleProduct(
    val id: String,
    val name: String,
    val supplierName: String,
    val category: String,
    val minOrderQuantity: Int,
    val tiers: List<WholesalePriceTier>,
    val inStockQuantity: Int,
    val deliveryDays: String = "1-2 أيام عمل",
    val rating: Double = 4.9,
    val verifiedSupplier: Boolean = true,
    val origin: String = "محلي / مستورد",
    val sku: String = "B2B-108",
    val badge: String? = null,
    val imageRes: Int? = null
)

data class RFQRequest(
    val id: String,
    val productName: String,
    val requestedQuantity: Int,
    val targetBudget: Double,
    val notes: String,
    val status: String = "جاري استقبال عروض الموردين (3 عروض)"
)

// -------------------------------------------------------------
// Classifieds / Used Marketplace Domain
// -------------------------------------------------------------

enum class AdCondition(val titleArabic: String) {
    BRAND_NEW("جديد بالكرتون"),
    LIKE_NEW("كالجديد تماماً"),
    VERY_GOOD("مستعمل بحالة ممتازة"),
    GOOD("مستعمل بحالة جيدة"),
    HEAVILY_USED("مستخدم بكثرة / اقتصادي")
}

data class SellerProfile(
    val id: String,
    val name: String,
    val rating: Double,
    val joinedDate: String,
    val verified: Boolean = true,
    val activeAdsCount: Int = 5,
    val soldItemsCount: Int = 23,
    val phone: String = "+967 777 554 433"
)

data class UsedAd(
    val id: String,
    val title: String,
    val category: String, // سيارات، إلكترونيات، عقارات، أثاث
    val price: Double,
    val condition: AdCondition,
    val city: String,
    val publishDate: String,
    val seller: SellerProfile,
    val description: String,
    val viewCount: Int = 412,
    val isNegotiable: Boolean = true,
    val features: List<String> = emptyList(),
    val locationDetail: String = "صنعاء",
    val imageRes: Int? = null
)

// -------------------------------------------------------------
// Universal Delivery Domain
// -------------------------------------------------------------

enum class DeliveryPackageType(val titleArabic: String, val iconKey: String, val basePrice: Double) {
    DOCS("مستندات وأوراق رسمية", "description", 400.0),
    SMALL_PARCEL("طرد صغير (أقل من 2 كجم)", "inventory_2", 500.0),
    PURCHASES("مشتريات من متجر مخصص", "shopping_bag", 700.0),
    HEAVY_GOODS("بضائع ومعدات ثقيلة", "local_shipping", 1500.0),
    GIFT_FRAGILE("هدية / مواد قابلة للكسر", "card_giftcard", 900.0)
}

data class UniversalDeliveryRequest(
    val id: String,
    val pickupAddress: String,
    val dropoffAddress: String,
    val packageType: DeliveryPackageType,
    val recipientName: String,
    val recipientPhone: String,
    val estimatedDistanceKm: Double,
    val price: Double,
    val deliveryTimeMinutes: Int,
    val proofType: String = "رمز التحقق OTP + توقيع",
    val courierName: String = "عصام المندوب",
    val courierPhone: String = "771234567",
    val status: OrderStatus = OrderStatus.ON_THE_WAY
)

// -------------------------------------------------------------
// Wallet & Ledger FinTech Domain
// -------------------------------------------------------------

enum class TransactionType(val titleArabic: String, val isCredit: Boolean) {
    PURCHASE("شراء من المتجر", false),
    FOOD_PAYMENT("دفع مطعم", false),
    RIDE_PAYMENT("أجرة مشوار", false),
    HOTEL_BOOKING("حجز فندق", false),
    WEDDING_DEPOSIT("عربون زفاف", false),
    DELIVERY_FEE("رسوم توصيل", false),
    TOPUP("إيداع رصيد بالمحفظة", true),
    TRANSFER_IN("تحويل وارد من عميل", true),
    TRANSFER_OUT("تحويل صادر", false),
    CASHBACK("مكافأة كاش باك الولاء", true),
    REFUND("استرداد مالي للطلب", true)
}

data class LedgerEntry(
    val id: String,
    val transactionId: String,
    val title: String,
    val type: TransactionType,
    val amount: Double,
    val timestamp: String,
    val serviceType: ServiceType,
    val referenceId: String,
    val balanceAfter: Double
)

data class WalletSummary(
    val availableBalance: Double = 148500.0,
    val pendingBalance: Double = 12000.0,
    val monthlyCashback: Double = 3450.0,
    val totalTransactionsCount: Int = 38
)

// -------------------------------------------------------------
// Chat, Notifications & Support Domain
// -------------------------------------------------------------

data class ChatMessage(
    val id: String,
    val senderName: String,
    val messageText: String,
    val timestamp: String,
    val isFromMe: Boolean,
    val isDelivered: Boolean = true
)

data class ChatThread(
    val id: String,
    val title: String,
    val serviceType: ServiceType,
    val lastMessage: String,
    val timestamp: String,
    val unreadCount: Int = 0,
    val participantRole: String = "كابتن المشوار"
)

enum class NotificationCategory(val titleArabic: String) {
    ALL("الكل"),
    ORDERS("الطلبات"),
    PROMOTIONS("العروض"),
    WALLET("المحفظة"),
    SYSTEM("النظام")
}

data class MarsaNotification(
    val id: String,
    val title: String,
    val body: String,
    val timestamp: String,
    val category: NotificationCategory,
    val isRead: Boolean = false,
    val actionUrl: String = ""
)

data class SupportTicket(
    val id: String,
    val subject: String,
    val serviceType: ServiceType,
    val orderRef: String,
    val status: String = "قيد المتابعة",
    val priority: String = "عالية",
    val createdDate: String = "اليوم، 01:15 م",
    val agentName: String = "سارة من فريق العناية"
)

// -------------------------------------------------------------
// Admin & Operations Domain
// -------------------------------------------------------------

data class PlatformMetrics(
    val gmvTotal: Double = 42890000.0,
    val activeOrdersCount: Int = 184,
    val activeDriversOnline: Int = 76,
    val activeMerchants: Int = 312,
    val completedTripsToday: Int = 1430,
    val customerSatisfaction: Double = 98.4
)

data class LiveCourierPin(
    val id: String,
    val name: String,
    val type: String, // "سائق" أو "مندوب"
    val zone: String,
    val status: String,
    val latOffset: Float,
    val lngOffset: Float
)
