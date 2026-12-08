package com.example.data

import com.example.R
import com.example.model.*
import com.example.ui.theme.*

object MockDataProvider {

    val currentUser = User(
        id = "USR-9021",
        name = "عمر الصبري",
        phone = "+967 771 234 567",
        email = "omar.alsabri@marsa.app",
        rewardPoints = 2450,
        tier = RewardTier.GOLD,
        activeRole = AppRole.CUSTOMER
    )

    val userAddresses = listOf(
        UserAddress(
            id = "ADDR-1",
            title = "المنزل",
            governorate = "أمانة العاصمة",
            city = "صنعاء",
            district = "حدة",
            street = "شارع القدس، جوار حديقة النصر",
            landmark = "عمارة الأمل - شقة 4",
            recipientPhone = "771234567",
            notes = "الرجاء الاتصال قبل الوصول بـ 5 دقائق",
            isDefault = true
        ),
        UserAddress(
            id = "ADDR-2",
            title = "العمل والشركة",
            governorate = "أمانة العاصمة",
            city = "صنعاء",
            district = "السبعين",
            street = "برج النخبة المالي، الطابق السادس",
            landmark = "خلف البنك المركزي",
            recipientPhone = "771234567",
            notes = "تسليم الاستقبال",
            isDefault = false
        ),
        UserAddress(
            id = "ADDR-3",
            title = "بيت العائلة",
            governorate = "أمانة العاصمة",
            city = "صنعاء",
            district = "الحصبة",
            street = "شارع الأربعين",
            landmark = "قرب جامع السلام",
            recipientPhone = "770987654",
            notes = "بوابة رقم 2",
            isDefault = false
        )
    )

    val promoBanners = listOf(
        PromoBanner(
            id = "PROMO-1",
            title = "مهرجان التسوق الكبير",
            description = "خصومات حتى 45% على أحدث الإلكترونيات والموضة",
            code = "MARSA45",
            discountText = "خصم 45%",
            serviceType = ServiceType.SHOPPING,
            backgroundColor = MarsaNavy
        ),
        PromoBanner(
            id = "PROMO-2",
            title = "توصيل طعام مجاني اليوم",
            description = "اطلب من أفضل مطاعم المدينة بدون رسوم توصيل",
            code = "FREEFOOD",
            discountText = "توصيل 0 ر.ي",
            serviceType = ServiceType.FOOD,
            backgroundColor = MarsaPetroleum
        ),
        PromoBanner(
            id = "PROMO-3",
            title = "مشاويرك اليومية مع مرسى",
            description = "كابتن موثوق يصلك خلال دقائق وبأسعار ثابتة واضحة",
            code = "RIDE20",
            discountText = "خصم 20%",
            serviceType = ServiceType.RIDES,
            backgroundColor = MarsaTurquoise
        ),
        PromoBanner(
            id = "PROMO-4",
            title = "باقات وتجهيز الأعراس الفاخرة",
            description = "خططي لليلة العمر مع أفضل القاعات والمصورين ومصممي الكوش",
            code = "BRIDE2026",
            discountText = "عروض باقات",
            serviceType = ServiceType.WEDDINGS,
            backgroundColor = ServiceWeddings
        )
    )

    // -------------------------------------------------------------
    // Shopping Data
    // -------------------------------------------------------------

    val productCategories = listOf(
        ProductCategory("CAT-1", "إلكترونيات وهواتف", "devices", 420),
        ProductCategory("CAT-2", "أزياء وموضة", "checkroom", 850),
        ProductCategory("CAT-3", "عطور وتجميل", "spa", 310),
        ProductCategory("CAT-4", "أجهزة منزلية", "kitchen", 230),
        ProductCategory("CAT-5", "ساعات وإكسسوارات", "watch", 190),
        ProductCategory("CAT-6", "مستلزمات أطفال وألعاب", "child_care", 145)
    )

    val products = listOf(
        Product(
            id = "PRD-1",
            name = "سماعة رأس لاسلكية إلغاء الضوضاء الفائق Pro X",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 28500.0,
            originalPrice = 36000.0,
            rating = 4.9,
            reviewsCount = 312,
            description = "سماعة بلوتوث احترافية مع شريحة عزل الضوضاء النشط ANC، صوت مكاني 360 درجة وبطارية تدوم حتى 40 ساعة متواصلة مع شحن سريع تايب سي.",
            isFlashDeal = true,
            badge = "عرض خاطف",
            imageRes = R.drawable.prd_headphones_1786983438884
        ),
        Product(
            id = "PRD-2",
            name = "ساعة ذكية AMOLED مقاومة للماء مع مراقبة الصحة والنبض",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 19500.0,
            originalPrice = 24000.0,
            rating = 4.8,
            reviewsCount = 184,
            description = "شاشة أموليد لمسية 1.43 بوصة دائمة السطوع، تتبع أكثر من 100 تمرين رياضي، حساس قياس نبات القلب ونسبة الأكسجين، وبطارية 14 يوماً.",
            badge = "الأكثر مبيعاً",
            imageRes = R.drawable.prd_smartwatch_1786983453714
        ),
        Product(
            id = "PRD-3",
            name = "عطر مرسى الملكي الفاخر - خشب الصندل والعود الأبيض (100 مل)",
            storeId = "STR-2",
            storeName = "قصر العطور الشرقية",
            categoryId = "CAT-3",
            price = 34000.0,
            originalPrice = 42000.0,
            rating = 4.9,
            reviewsCount = 208,
            description = "توليفة فريدة تمزج نفحات العود الأبيض النقي وزهور البرغموت الإيطالي مع لمسات دافئة من خشب الصندل والمسك لثبات يدوم طويلاً.",
            badge = "فاخر",
            imageRes = R.drawable.prd_perfume_1786983467459
        ),
        Product(
            id = "PRD-4",
            name = "طقم حقائب سفر فاخرة 3 قطع مقاومة للصدمات خفيفة الوزن",
            storeId = "STR-3",
            storeName = "لايف ستايل هوم",
            categoryId = "CAT-2",
            price = 54000.0,
            originalPrice = 68000.0,
            rating = 4.7,
            reviewsCount = 95,
            description = "مجموعة 3 مقاسات (20/24/28 بوصة) مصنوعة من مادة البولي كربونات فائقة التحمل مع قفل أمان TSA وعجلات مزدوجة 360 درجة سلسة الحركة.",
            badge = "طقم حصري",
            imageRes = R.drawable.prd_luggage_1786983499015
        ),
        Product(
            id = "PRD-5",
            name = "ماكينة قهوة إسبريسو إيطالية مدمجة مع مبخر حليب أوتوماتيكي",
            storeId = "STR-3",
            storeName = "لايف ستايل هوم",
            categoryId = "CAT-4",
            price = 47000.0,
            originalPrice = 58000.0,
            rating = 4.8,
            reviewsCount = 142,
            description = "ضغط مضخة 20 بار لاستخلاص مثالي للرغوة الكثيفة، خزان ماء سعة 1.5 لتر مع نظام تسخين فوري خلال 25 ثانية فقط.",
            badge = "اختيار الخبراء",
            imageRes = R.drawable.prd_coffee_machine_1786983482689
        ),
        Product(
            id = "PRD-6",
            name = "نظارة شمسية بولارايزد كلاسيك بإطار معدني خفيف الوزن",
            storeId = "STR-2",
            storeName = "قصر العطور والجمال",
            categoryId = "CAT-5",
            price = 12500.0,
            originalPrice = 16000.0,
            rating = 4.6,
            reviewsCount = 78,
            description = "حماية كاملة UV400 ضد الأشعة فوق البنفسجية، عدسات مقاومة للخدش والتوهج مع مفاصل نوابض مرنة ومريحة للارتداء الطويل.",
            badge = "جديد",
            imageRes = R.drawable.prd_sunglasses_1786983512874
        ),
        Product(
            id = "PRD-7",
            name = "جهاز تنقية الهواء الذكي بتقنية HEPA H13 مع تطبيق الجوال",
            storeId = "STR-3",
            storeName = "لايف ستايل هوم",
            categoryId = "CAT-4",
            price = 39000.0,
            originalPrice = 49000.0,
            rating = 4.9,
            reviewsCount = 67,
            description = "يقضي على 99.97% من الغبار والمواد المسببة للحساسية، تغطية تصل إلى 50 متر مربع، حساس جودة الهواء المباشر مع وضع صامت للنوم.",
            badge = "حماية صحية",
            imageRes = R.drawable.prd_powerbank_1786983579756
        ),
        Product(
            id = "PRD-8",
            name = "باور بانك شحن فائق السرعة 30000mAh مع شاشة رقمية LED",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 14500.0,
            originalPrice = 18000.0,
            rating = 4.8,
            reviewsCount = 230,
            description = "منفذ 65W تايب سي لشحن أجهزة اللابتوب والهواتف معاً، حماية ضد الشحن الزائد والحرارة، كابلات مدمجة لسهولة التنقل.",
            badge = "الأكثر طلباً",
            imageRes = R.drawable.prd_powerbank_1786983579756
        ),
        Product(
            id = "PRD-9",
            name = "فستان سهرة كلاسيكي مطرز بتصميم أنيق وخامة حريرية",
            storeId = "STR-4",
            storeName = "أزياء النخبة",
            categoryId = "CAT-2",
            price = 42000.0,
            originalPrice = 55000.0,
            rating = 4.7,
            reviewsCount = 54,
            description = "خياطة متقنة بأقمشة فاخرة تناسب الحفلات والمناسبات الرسمية مع بطانة ناعمة ومقاسات مريحة وتطريز يدوي دقيق.",
            badge = "موضة 2026",
            imageRes = R.drawable.prd_dress_1786983549462
        ),
        Product(
            id = "PRD-10",
            name = "طقم سكاكين الشيف الاحترافية من الفولاذ الدمشقي 8 قطع",
            storeId = "STR-3",
            storeName = "لايف ستايل هوم",
            categoryId = "CAT-4",
            price = 26000.0,
            originalPrice = 33000.0,
            rating = 4.9,
            reviewsCount = 110,
            description = "فولاذ مقاوم للصدأ عالي الكربون مع مقابض خشبية مريحة ومسن ومقص مطبخ ولوح تقطيع أنيق من خشب البامبو الطبيعي.",
            badge = "عالي الجودة",
            imageRes = R.drawable.prd_chef_knives_1786983564321
        ),
        Product(
            id = "PRD-11",
            name = "كيبل شحن سريع ونقل بيانات 66W تايب سي - الملوك موديل A18",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 1500.0,
            originalPrice = 2200.0,
            rating = 4.9,
            reviewsCount = 145,
            description = "كيبل أصلي 100% يدعم الشحن السريع حتى 66W ونقل البيانات الفائق، مصنوع من قماش TPE مجدول فائق المرونة ومقاوم للقطع والالتواء بطول 1 متر.",
            badge = "أصلي 66W",
            imageRes = R.drawable.prd_cable_a18_66w_1786987758109
        ),
        Product(
            id = "PRD-12",
            name = "كيبل تايب سي سريع 66W القوة الملكية موديل S14 مجدول ضد القطع",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 1400.0,
            originalPrice = 2000.0,
            rating = 4.8,
            reviewsCount = 120,
            description = "سلك شحن فائق السرعة 66 واط يدعم تقنيات Super Fast Charging ونقل البيانات عالي الدقة، تصميم مجدول متين بطول 100 سم ومقاوم للانحناء.",
            badge = "سريع 66W",
            imageRes = R.drawable.prd_cable_a18_66w_1786987758109
        ),
        Product(
            id = "PRD-13",
            name = "شاحن سيارة سريع PD 58W القوة الملكية موديل S40 بمنفذين تايب سي و USB",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 3200.0,
            originalPrice = 4500.0,
            rating = 4.9,
            reviewsCount = 98,
            description = "شاحن سيارة ذكي يدعم شحن 4 أجهزة بنفس الوقت، مزود بمنفذ Type-C بتقنية PD بقوة 58W ومنفذ USB بتقنية Qualcomm Quick Charge 3.0 مع حماية ضد التماس وارتفاع الجهد (12-24V).",
            badge = "PD 58W",
            imageRes = R.drawable.prd_car_charger_58w_1786987772450
        ),
        Product(
            id = "PRD-14",
            name = "شاحن سيارة سريع PD 58W ثعلب الصحراء NDK موديل K20 بمنفذين",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 3000.0,
            originalPrice = 4200.0,
            rating = 4.9,
            reviewsCount = 160,
            description = "رأس شاحن سيارة فاخر من NDK بتقنية كوالكوم الشحن السريع QC 3.0 ومنفذ PD 58W فائق السرعة، هيكل معدني مقاوم للحرارة وتوافق تام مع سيارات 12V-24V.",
            badge = "كوالكوم 3.0",
            imageRes = R.drawable.prd_box_k20_studio_1786988903499
        ),
        Product(
            id = "PRD-15",
            name = "شاحن بطارية بمشابك كليبس سريع 7.4A موديل K8 الملوك NDK مع كابل",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 2800.0,
            originalPrice = 3800.0,
            rating = 4.8,
            reviewsCount = 85,
            description = "شاحن ذكي متعدد الاستخدامات يعمل بمدخل DC 8V-24V بمشابك للبطاريات ومنظومات الطاقة الشمسية والسيارات، مخرج شحن فائق 7.4A مع تقنية Qualcomm QC 3.0.",
            badge = "مشابك 7.4A",
            imageRes = R.drawable.prd_clamp_k8_charger_1786988586566
        ),
        Product(
            id = "PRD-16",
            name = "شاحن بطارية DC كليبس 7.4A موديل K5 الملوك مع كابل تايب سي",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 2600.0,
            originalPrice = 3500.0,
            rating = 4.8,
            reviewsCount = 72,
            description = "شاحن مشابك قوي للمنظومات والبطاريات 8V-24V، مخرج كوالكوم 3.0 مع كابل شحن سريع، هيكل صلب مقاوم للحرارة وحماية متكاملة ضد تقلبات التيار.",
            badge = "كليبس بطارية",
            imageRes = R.drawable.prd_clamp_k8_charger_1786988586566
        ),
        Product(
            id = "PRD-17",
            name = "شاحن 4 منافذ USB مع مشابك بطارية 10.4A موديل K14 ثعلب الصحراء NDK",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 4500.0,
            originalPrice = 6000.0,
            rating = 4.9,
            reviewsCount = 115,
            description = "موزع وشاحن متطور 4 مخارج USB مع كابلات ومشابك بطارية، استطاعة شحن جبارة 10.4A لشحن 4 هواتف وأجهزة بوقت واحد من الطاقة الشمسية أو بطارية السيارة.",
            badge = "4 منافذ 10.4A",
            imageRes = R.drawable.prd_multi_port_k14_1786988603524
        ),
        Product(
            id = "PRD-18",
            name = "شاحن سيارة 3 منافذ USB من NDK موديل 1917 برأس معدني",
            storeId = "STR-1",
            storeName = "متجر التكنولوجيا الذكية",
            categoryId = "CAT-1",
            price = 1800.0,
            originalPrice = 2500.0,
            rating = 4.7,
            reviewsCount = 64,
            description = "شاحن سيارة مدمج بـ 3 منافذ USB لشحن 3 أجهزة معاً، رأس معدني صلب مصفح للحماية من الصدمات والحرارة وتوزيع ذكي للطاقة.",
            badge = "3 منافذ USB",
            imageRes = R.drawable.prd_car_charger_1917_1786988623825
        )
    )

    // -------------------------------------------------------------
    // Food & Restaurants Data
    // -------------------------------------------------------------

    val foodCategories = listOf(
        FoodCategory("FC-1", "وجبات سريعة وبرجر", "fastfood"),
        FoodCategory("FC-2", "مشويات ومأكولات شرقية", "outdoor_grill"),
        FoodCategory("FC-3", "شاورما ومقبلات", "flatware"),
        FoodCategory("FC-4", "بيتزا وباستا إيطالية", "local_pizza"),
        FoodCategory("FC-5", "حلويات ومخبوزات وعصائر", "icecream"),
        FoodCategory("FC-6", "مأكولات بحرية طازجة", "set_meal")
    )

    val restaurants = listOf(
        Restaurant(
            id = "REST-1",
            name = "مطعم ومشاوي القصر الملكي",
            cuisine = "مشاوي شرقية ومقبلات يمنية وعربية فاخرة",
            rating = 4.9,
            reviewsCount = 540,
            deliveryTime = "25 - 35 دقيقة",
            deliveryFee = 500.0,
            minOrder = 2000.0,
            imageRes = R.drawable.rest_grill_palace_1786984365999,
            menu = listOf(
                MenuItem("M-101", "مشكل مشاوي ملكي (1 كجم)", "كباب لحم، شيش طاووق، ريش ضأن، كفتة مع الخبز الساخن والسلطات والثومية", 14500.0, 4.9, "FC-2", true, imageRes = R.drawable.rest_grill_palace_1786984365999),
                MenuItem("M-102", "سلتة صنعانية بلدي باللحم المفروم", "سلتة تقليدية ساخنة بالمدرة مع الحلبة واللحم البلدي والخبز الملوج", 3800.0, 4.9, "FC-2", true),
                MenuItem("M-103", "نصف حبة شواية مع الأرز البسمتي المتبل", "دجاج طازج محمر بتتبيلة الأعشاب مع صوص الدقوس الحار", 4200.0, 4.8, "FC-2", false),
                MenuItem("M-104", "عقدة لحم ضأن بلدي طازج", "قطع لحم طرية مطبوخة على نار هادئة مع البطاطس والفلفل الرومي والبهارات الخاصة", 5200.0, 4.9, "FC-2", true),
                MenuItem("M-105", "شوربة لحم مع مرق بلدي أصيل", "مرق لحم دسم ومتبل مع البهارات الصنعانية والليمون", 1200.0, 4.7, "FC-2", false)
            )
        ),
        Restaurant(
            id = "REST-2",
            name = "برجر كرافت & شيكس",
            cuisine = "برجر أنجوس وبطاطس كريسبي وميلك شيك",
            rating = 4.8,
            reviewsCount = 390,
            deliveryTime = "20 - 30 دقيقة",
            deliveryFee = 400.0,
            minOrder = 1500.0,
            imageRes = R.drawable.rest_craft_burger_1786984383371,
            menu = listOf(
                MenuItem("M-201", "دبل تشيز برجر أنجوس بيف فاخر", "شريحتان لحم بقري صافي مع صوص كرافت السري، بصل مكرمل وجبن شيدر ذائب", 3900.0, 4.9, "FC-1", true, imageRes = R.drawable.rest_craft_burger_1786984383371),
                MenuItem("M-202", "كرانشي تندر دجاج سبايسي", "قطع فيليه الدجاج المقرمش مع صوص الرانش والبطاطس الحلزونية", 3200.0, 4.7, "FC-1", true),
                MenuItem("M-203", "بطاطس محملة بالجبن واللحم المفروم", "فرنش فرايز مقرمشة مغطاة بصلصة الجبنة الحارة مع الهالبينو", 2100.0, 4.8, "FC-1", false),
                MenuItem("M-204", "برجر ترافل مشروم سويس", "لحم بلاك أنجوس مع صوص المشروم والترافل الأبيض وجبن إيمنتال", 4500.0, 4.8, "FC-1", true)
            )
        ),
        Restaurant(
            id = "REST-3",
            name = "شاورما الشام الأصيلة",
            cuisine = "شاورما صاج، عربي، وصحون مقبلات",
            rating = 4.7,
            reviewsCount = 280,
            deliveryTime = "15 - 25 دقيقة",
            deliveryFee = 350.0,
            minOrder = 1000.0,
            imageRes = R.drawable.rest_shawarma_1786984397207,
            menu = listOf(
                MenuItem("M-301", "صحن شاورما عربي دجاج دبل", "شاورما بخبز الصاج مقطعة مع الثومية والبطاطس والمخللات", 2800.0, 4.8, "FC-3", true, imageRes = R.drawable.rest_shawarma_1786984397207),
                MenuItem("M-302", "سندوتش شاورما لحم عجل فاخر", "لحم عجل طازج مع البقدونس والبصل وصوص الطحينة المميز", 1700.0, 4.8, "FC-3", true),
                MenuItem("M-303", "صحن حمص بيروتي باللحمة والصنوبر", "حمص ناعم بزيت الزيتون البكر مع قطع اللحم والصنوبر المحمص", 2200.0, 4.9, "FC-3", false)
            )
        ),
        Restaurant(
            id = "REST-4",
            name = "بيتزا روما الإيطالية",
            cuisine = "بيتزا حطب أصلية، باستا، ولازانيا",
            rating = 4.8,
            reviewsCount = 310,
            deliveryTime = "25 - 40 دقيقة",
            deliveryFee = 450.0,
            minOrder = 2000.0,
            imageRes = R.drawable.rest_pizza_roma_1786984414376,
            menu = listOf(
                MenuItem("M-401", "بيتزا تروفيل كواترو فورماجي", "أربعة أنواع أجبان فاخرة مع زيت الترافل وعجينة حطب رقيقة", 4600.0, 4.9, "FC-4", true, imageRes = R.drawable.rest_pizza_roma_1786984414376),
                MenuItem("M-402", "بيتزا بيبروني كلاسيك عائلية", "شرائح البيبروني البقري المقرمشة مع جبنة الموزاريلا وصلصة الطماطم الإيطالية", 3900.0, 4.8, "FC-4", true),
                MenuItem("M-403", "فيتوتشيني ألفريدو بالدجاج والمشروم", "مكرونة طازجة بصلصة الكريمة الغنية وجبنة البارميزان المعتقة", 3400.0, 4.7, "FC-4", false)
            )
        ),
        Restaurant(
            id = "REST-5",
            name = "مأكولات عروس البحر الأحمر",
            cuisine = "سمك طازج مقلي ومشوي وروبيان وصواني بحرية",
            rating = 4.9,
            reviewsCount = 420,
            deliveryTime = "30 - 45 دقيقة",
            deliveryFee = 500.0,
            minOrder = 3000.0,
            imageRes = R.drawable.img_food_hero_1786982812626,
            menu = listOf(
                MenuItem("M-501", "صينية مشكل بحري فاخرة", "سمك ديرك مقلي، جمبري مشوي، حبار مقرمش مع أرز الصيادية وصلصة الحمر", 16500.0, 4.9, "FC-6", true, imageRes = R.drawable.img_food_hero_1786982812626),
                MenuItem("M-502", "سمك هامور مشوي على الفحم (كيلو)", "سمك هامور طازج متبل بالثوم والليمون والكمون مع السلطة الخضراء", 11000.0, 4.9, "FC-6", true),
                MenuItem("M-503", "طاجن جمبري بالكريمة والجبن", "روبيان مطبوخ بالفرن مع الفطر والفلفل وصلصة الجبن الغنية", 5800.0, 4.8, "FC-6", false)
            )
        )
    )

    // -------------------------------------------------------------
    // Rides Data
    // -------------------------------------------------------------

    val sampleDriver = Driver(
        id = "DRV-108",
        name = "محمد ناصر الحكيمي",
        rating = 4.94,
        tripsCount = 2150,
        carModel = "تويوتا كورولا 2024",
        plateNumber = "ص 48921",
        carColor = "فضي ميتاليك",
        phone = "+967 777 889 900",
        etaMinutes = 4
    )

    // -------------------------------------------------------------
    // Hotels Data
    // -------------------------------------------------------------

    val hotels = listOf(
        Hotel(
            id = "HTL-1",
            name = "فندق مرسى جراند بالاس VIP",
            stars = 5,
            rating = 4.9,
            reviewsCount = 380,
            location = "صنعاء - شارع حدة الدبلوماسي",
            pricePerNight = 48000.0,
            amenities = listOf("مسبح دافئ", "سبا ونادي صحي", "مطعم بانورامي", "قاعات اجتماعات", "موقف خاص", "واي فاي 5G"),
            description = "إقامة فاخرة 5 نجوم في قلب العاصمة مع إطلالات ساحرة على جبل نقم والمدينة القديمة، وخدمة ضيافة رفيعة المستوى.",
            imageRes = R.drawable.htl_grand_palace_1786984322153,
            rooms = listOf(
                HotelRoom("RM-101", "جناح تنفيذي ديلوكس مع إطلالة مدينة", 48000.0, 2, "سرير كينج ملكي"),
                HotelRoom("RM-102", "جناح رئاسي VIP مع صالون وشرفة خاصة", 85000.0, 4, "سريران كينج + صالة"),
                HotelRoom("RM-103", "غرفة كلاسيك سوبريور", 32000.0, 2, "سريران مفردان أو كينج")
            )
        ),
        Hotel(
            id = "HTL-2",
            name = "فندق أجنحة التاج الملكي",
            stars = 4,
            rating = 4.7,
            reviewsCount = 210,
            location = "صنعاء - السبعين، شارع الزبيري",
            pricePerNight = 28000.0,
            amenities = listOf("إفطار بوفيه مفتوح", "صالة لياقة", "خدمة توصيل للمطار", "موقف سيارات مجاني"),
            description = "أجنحة فندقية عصرية مجهزة بأحدث سبل الراحة ومناسبة لرجال الأعمال والعائلات بالقرب من المراكز التجارية الحيوية.",
            imageRes = R.drawable.htl_royal_suites_1786984336213,
            rooms = listOf(
                HotelRoom("RM-201", "جناح عائلي رحب غرفتين وصالة", 38000.0, 5, "سرير كينج + سريران مفرد"),
                HotelRoom("RM-202", "غرفة ستاندرد أنيقة", 28000.0, 2, "سرير كوين مريح")
            )
        ),
        Hotel(
            id = "HTL-3",
            name = "منتجع وفيلات حدة هيلز",
            stars = 5,
            rating = 4.9,
            reviewsCount = 175,
            location = "صنعاء - مرتفعات حدة الخضراء",
            pricePerNight = 65000.0,
            amenities = listOf("حدائق خاصة", "مسبح أولمبي", "ملاعب تنس", "أجنحة شهر عسل", "مطعم مشاوي مفتوح"),
            description = "واحة هادئة بعيدة عن صخب المدينة وسط الطبيعة الجبلية الساحرة، مثالية لقضاء العطلات والاستجمام العائلي وشهر العسل.",
            imageRes = R.drawable.htl_hills_resort_1786984348844,
            rooms = listOf(
                HotelRoom("RM-301", "فيلا خاصة مع حديقة ومسبح خاص", 120000.0, 6, "3 غرف نوم ماستر"),
                HotelRoom("RM-302", "جناح العروسين الرومانسي VIP", 65000.0, 2, "سرير كينج + جاكوزي بانورامي")
            )
        )
    )

    // -------------------------------------------------------------
    // Wedding Planning Ecosystem Data
    // -------------------------------------------------------------

    val weddingVendors = listOf(
        WeddingVendor(
            id = "WED-1",
            name = "قصر الفخامة الملكي للمناسبات والأعراس",
            category = WeddingVendorCategory.HALLS,
            rating = 4.9,
            reviewsCount = 145,
            city = "صنعاء",
            priceStartingFrom = 850000.0,
            description = "قاعة ملكية فاخرة تتسع لـ 600 ضيف مع تجهيزات إضاءة وليزر وشاشات عرض عملاقة، قسم رجال وقسم نساء مستقلان مع أجنحة عروس متكاملة.",
            packages = listOf(
                WeddingPackage("WP-101", "باقة اللؤلؤة الفاخرة", 950000.0, listOf("حجز القاعة بالكامل", "شاشات LED وإضاءة سينمائية", "ضيافة شاي وقهوة وعصائر", "جناح العروس VIP")),
                WeddingPackage("WP-102", "الباقة الملكية الشاملة", 1600000.0, listOf("حجز القاعة", "كوشة وتنسيق ورد كامل", "بوفيه عشاء مفتوح 300 شخص", "تصوير فيديو 4K ودرون", "سيارة مرسيدس VIP"))
            )
        ),
        WeddingVendor(
            id = "WED-2",
            name = "دار ريم لفساتين الزفاف والأزياء الراقية",
            category = WeddingVendorCategory.DRESSES,
            rating = 4.9,
            reviewsCount = 98,
            city = "صنعاء",
            priceStartingFrom = 250000.0,
            description = "أحدث تشكيلات فساتين الزفاف الفرنسية والتركية المصممة يدويًا بأجود أقمشة الدانتيل والحرير مع خيارات البيع والتأجير والتفصيل الخاص.",
            packages = listOf(
                WeddingPackage("WP-201", "إيجار فستان ملكي مع الطرحة والإكسسوارات", 250000.0, listOf("فستان زفاف موديل 2026", "طرحة مطرزة باللؤلؤ", "تاج وإكسسوارات كاملة", "تعديل القياس مجاناً")),
                WeddingPackage("WP-202", "شراء فستان تصميم خاص VIP", 750000.0, listOf("تصميم حصري للعروس", "خياطة يدوية حسب الطلب", "فستان الحناء كهدية"))
            )
        ),
        WeddingVendor(
            id = "WED-3",
            name = "استوديو وميض للإنتاج والتصوير السينمائي",
            category = WeddingVendorCategory.PHOTOGRAPHY,
            rating = 4.8,
            reviewsCount = 120,
            city = "صنعاء",
            priceStartingFrom = 180000.0,
            description = "توثيق ليلة العمر بأحدث كاميرات السينما والدرون وطاقم نسائي ورجالي محترف لإخراج ألبومات فاخرة وفيديو كليب وثائقي.",
            packages = listOf(
                WeddingPackage("WP-301", "الباقة الذهبية الفوتوغرافية", 180000.0, listOf("تصوير فوتوغرافي غير محدود", "ألبوم حراري إيطالي 40 صفحة", "جلسة تصوير خارجية")),
                WeddingPackage("WP-302", "الباقة السينمائية الكاملة VIP", 420000.0, listOf("تصوير 3 كاميرات 4K + درون", "فيديو كليب ملخص الليلة", "ألبومان كبيران + ألبومات مصغرة للأهل", "طاقم تصوير نسائي معتمد"))
            )
        ),
        WeddingVendor(
            id = "WED-4",
            name = "رويال كوش وتنسيق الزهور العالمية",
            category = WeddingVendorCategory.DECOR,
            rating = 4.9,
            reviewsCount = 87,
            city = "صنعاء",
            priceStartingFrom = 320000.0,
            description = "تصميم وتنفيذ أروع الكوش العصرية والمداخل الملكية مع تنسيقات الورود الطبيعية المستوردة والإضاءات الهندسية الساحرة."
        ),
        WeddingVendor(
            id = "WED-5",
            name = "بوفيهات وضيافة السفير الملكي",
            category = WeddingVendorCategory.CATERING,
            rating = 4.9,
            reviewsCount = 112,
            city = "صنعاء",
            priceStartingFrom = 450000.0,
            description = "أفخم بوفيهات الأعراس المفتوحة مع أطباق اللحوم المشوية، المأكولات الشرقية، أركان الحلويات الفرنسية والبلدية ومشروبات الضيافة الفاخرة."
        ),
        WeddingVendor(
            id = "WED-6",
            name = "موكب النخبة لتأجير سيارات الزفاف VIP",
            category = WeddingVendorCategory.CARS,
            rating = 4.8,
            reviewsCount = 64,
            city = "صنعاء",
            priceStartingFrom = 90000.0,
            description = "أسطول سيارات مرسيدس ورنج روفر ولكزس مع زينة الورد الطبيعي وسائق محترف بالزي الرسمي لزفة تليق بالمناسبة."
        )
    )

    val initialWeddingBudget = listOf(
        WeddingBudgetItem("القاعة والصالة", 1600000.0, 950000.0),
        WeddingBudgetItem("فستان وإطلالة العروس", 600000.0, 300000.0),
        WeddingBudgetItem("الكوشة وتنسيق الديكور", 700000.0, 450000.0),
        WeddingBudgetItem("التصوير والتوثيق السينمائي", 450000.0, 200000.0),
        WeddingBudgetItem("البوفيه والضيافة والحلويات", 1200000.0, 600000.0),
        WeddingBudgetItem("الكوافير وخبيرة التجميل", 350000.0, 150000.0),
        WeddingBudgetItem("سيارة الزفاف والنقل", 200000.0, 100000.0),
        WeddingBudgetItem("طوارئ ومصروفات متفرقة", 900000.0, 0.0)
    )

    val initialWeddingChecklist = listOf(
        WeddingChecklistItem("CHK-1", "قبل 6 أشهر", "تحديد الميزانية الكلية وحجز قاعة المناسبة", true),
        WeddingChecklistItem("CHK-2", "قبل 6 أشهر", "اختيار وحجز مصمم فستان الزفاف", true),
        WeddingChecklistItem("CHK-3", "قبل 3 أشهر", "حجز استوديو التصوير والاتفاق على الباقة", true),
        WeddingChecklistItem("CHK-4", "قبل 3 أشهر", "اختيار تصميم الكوشة والمداخل والزهور", false),
        WeddingChecklistItem("CHK-5", "قبل شهر", "تأكيد قائمة الضيوف وإرسال بطاقات الدعوة الرقمية", false),
        WeddingChecklistItem("CHK-6", "قبل شهر", "جلسة بروفة المكياج والشعر عند الكوافير", false),
        WeddingChecklistItem("CHK-7", "أسبوع المناسبة", "تأكيد بوفيه الطعام وسيارة الزفاف وجدول اليوم", false)
    )

    val sampleGuests = listOf(
        WeddingGuest("G-1", "د. عبدالكريم الصبري وعائلته", "أهل العروس", 4, "مؤكد"),
        WeddingGuest("G-2", "م. يحيى الشامي", "أهل العريس", 2, "مؤكد"),
        WeddingGuest("G-3", "أحمد عبدالله الارياني", "أهل العروس", 3, "بانتظار الرد"),
        WeddingGuest("G-4", "طارق منصور الحميري", "أهل العريس", 2, "مؤكد")
    )

    // -------------------------------------------------------------
    // Wholesale B2B Data (Expanded with Many Items)
    // -------------------------------------------------------------

    val wholesaleProducts = listOf(
        WholesaleProduct(
            id = "W-1",
            name = "كرتون زيت طبخ نباتي نقي 1.5 لتر (شد 12 حبة)",
            supplierName = "شركة النور للتجارة والاستيراد B2B",
            category = "مواد غذائية أساسية",
            minOrderQuantity = 5,
            tiers = listOf(
                WholesalePriceTier(5, "كرتون (12 حبة)", 28500.0),
                WholesalePriceTier(25, "25+ كرتون", 26900.0),
                WholesalePriceTier(100, "طبلية كاملة (100 كرتون)", 25200.0)
            ),
            inStockQuantity = 450,
            deliveryDays = "1-2 أيام عمل",
            rating = 4.9,
            verifiedSupplier = true,
            origin = "ماليزي معبأ محلياً",
            sku = "B2B-OIL-15",
            badge = "الأكثر طلباً",
            imageRes = R.drawable.ws_oil_crate_1786984186032
        ),
        WholesaleProduct(
            id = "W-2",
            name = "شاحن جوال سريع 65W GaN تايب سي (كرتون شد 50 حبة)",
            supplierName = "مؤسسة القمة للتقنية والملحقات",
            category = "إلكترونيات وإكسسوارات",
            minOrderQuantity = 2,
            tiers = listOf(
                WholesalePriceTier(2, "كرتون (50 حبة)", 75000.0),
                WholesalePriceTier(10, "10+ كراتين", 68000.0),
                WholesalePriceTier(50, "طبلية جملة (50 كرتون)", 62000.0)
            ),
            inStockQuantity = 120,
            deliveryDays = "شحن فوري",
            rating = 4.9,
            verifiedSupplier = true,
            origin = "مستورد درجة أولى",
            sku = "B2B-TECH-65W",
            badge = "ضمان سنتين",
            imageRes = R.drawable.ws_tech_chargers_1786984201285
        ),
        WholesaleProduct(
            id = "W-3",
            name = "أرز بسمتي هندي عنبر درجة أولى شوالة 40 كجم",
            supplierName = "مجموعة البركة للمحاصيل والحبوب",
            category = "مواد غذائية أساسية",
            minOrderQuantity = 10,
            tiers = listOf(
                WholesalePriceTier(10, "10 شوالات", 42000.0),
                WholesalePriceTier(50, "50+ شوالة", 39500.0),
                WholesalePriceTier(200, "حمولة دينا (200 شوالة)", 37800.0)
            ),
            inStockQuantity = 800,
            deliveryDays = "1 يوم عمل",
            rating = 4.8,
            verifiedSupplier = true,
            origin = "الهند - بنجاب",
            sku = "B2B-RICE-40K",
            badge = "جودة ملكية",
            imageRes = R.drawable.ws_rice_sacks_1786984213886
        ),
        WholesaleProduct(
            id = "W-4",
            name = "كرتون مسحوق غسيل أوتوماتيك مركز 5 كجم (شد 6 أكياس)",
            supplierName = "الشركة المتحدة للمنظفات والكيماويات",
            category = "منظفات ومستلزمات منزلية",
            minOrderQuantity = 10,
            tiers = listOf(
                WholesalePriceTier(10, "كرتون (6 أكياس)", 18500.0),
                WholesalePriceTier(40, "40+ كرتون", 17200.0),
                WholesalePriceTier(120, "طبلية (120 كرتون)", 15900.0)
            ),
            inStockQuantity = 350,
            deliveryDays = "2 أيام عمل",
            rating = 4.7,
            verifiedSupplier = true,
            origin = "صناعة وطنية",
            sku = "B2B-DET-5K",
            imageRes = R.drawable.img_wholesale_hero_1786982767905
        ),
        WholesaleProduct(
            id = "W-5",
            name = "كرتون علب تغليف طعام كرافت صديقة للبيئة (شد 500 حبة)",
            supplierName = "مصنع التغليف الحديث للمطاعم",
            category = "مستلزمات مطاعم وتعبئة",
            minOrderQuantity = 3,
            tiers = listOf(
                WholesalePriceTier(3, "كرتون (500 حبة)", 22000.0),
                WholesalePriceTier(15, "15+ كرتون", 19800.0),
                WholesalePriceTier(60, "طبلية (60 كرتون)", 17500.0)
            ),
            inStockQuantity = 210,
            deliveryDays = "1 يوم عمل",
            rating = 4.9,
            verifiedSupplier = true,
            origin = "ورق كرافت مستورد",
            sku = "B2B-PACK-500",
            badge = "صديق للبيئة",
            imageRes = R.drawable.ws_packaging_kraft_1786984227719
        ),
        WholesaleProduct(
            id = "W-6",
            name = "كرتون كابلات شحن قماشية سريعة PD 100W (شد 100 حبة)",
            supplierName = "مؤسسة القمة للتقنية والملحقات",
            category = "إلكترونيات وإكسسوارات",
            minOrderQuantity = 2,
            tiers = listOf(
                WholesalePriceTier(2, "كرتون (100 حبة)", 45000.0),
                WholesalePriceTier(10, "10+ كراتين", 41000.0),
                WholesalePriceTier(40, "طبلية (40 كرتون)", 37500.0)
            ),
            inStockQuantity = 160,
            deliveryDays = "شحن فوري",
            rating = 4.8,
            verifiedSupplier = true,
            origin = "مستورد",
            sku = "B2B-CBL-100",
            imageRes = R.drawable.ws_tech_chargers_1786984201285
        ),
        WholesaleProduct(
            id = "W-7",
            name = "شوالة سكر أبيض برازيلي ناعم 50 كجم",
            supplierName = "مجموعة البركة للمحاصيل والحبوب",
            category = "مواد غذائية أساسية",
            minOrderQuantity = 10,
            tiers = listOf(
                WholesalePriceTier(10, "10 شوالات", 36000.0),
                WholesalePriceTier(50, "50+ شوالة", 34200.0),
                WholesalePriceTier(200, "دينا (200 شوالة)", 32800.0)
            ),
            inStockQuantity = 600,
            deliveryDays = "1 يوم عمل",
            rating = 4.8,
            verifiedSupplier = true,
            origin = "البرازيل",
            sku = "B2B-SUG-50K",
            imageRes = R.drawable.ws_rice_sacks_1786984213886
        ),
        WholesaleProduct(
            id = "W-8",
            name = "كرتون ورق تصوير A4 أبيض 80 جرام (شد 5 رزم - 2500 ورقة)",
            supplierName = "مكتبة ومستودع الفكر للقرطاسية",
            category = "قرطاسية ومستلزمات مكتبية",
            minOrderQuantity = 5,
            tiers = listOf(
                WholesalePriceTier(5, "كرتون (5 رزم)", 16500.0),
                WholesalePriceTier(25, "25+ كرتون", 15200.0),
                WholesalePriceTier(100, "طبلية (100 كرتون)", 13900.0)
            ),
            inStockQuantity = 520,
            deliveryDays = "1 يوم عمل",
            rating = 4.9,
            verifiedSupplier = true,
            origin = "إندونيسيا Double A",
            sku = "B2B-PPR-A4",
            badge = "سعر منافس",
            imageRes = R.drawable.ws_packaging_kraft_1786984227719
        ),
        WholesaleProduct(
            id = "W-9",
            name = "كرتون تونة خفيفة في زيت دوار الشمس (شد 48 علبة - 185 جرام)",
            supplierName = "شركة النور للتجارة والاستيراد B2B",
            category = "مواد غذائية أساسية",
            minOrderQuantity = 5,
            tiers = listOf(
                WholesalePriceTier(5, "كرتون (48 علبة)", 38000.0),
                WholesalePriceTier(20, "20+ كرتون", 35500.0),
                WholesalePriceTier(80, "طبلية (80 كرتون)", 33200.0)
            ),
            inStockQuantity = 380,
            deliveryDays = "1-2 أيام عمل",
            rating = 4.8,
            verifiedSupplier = true,
            origin = "تايلاندي ممتاز",
            sku = "B2B-TUNA-48",
            imageRes = R.drawable.ws_oil_crate_1786984186032
        ),
        WholesaleProduct(
            id = "W-10",
            name = "كرتون صابون غسيل يدين سائل معقم 5 لتر (شد 4 جوالين)",
            supplierName = "الشركة المتحدة للمنظفات والكيماويات",
            category = "منظفات ومستلزمات منزلية",
            minOrderQuantity = 4,
            tiers = listOf(
                WholesalePriceTier(4, "كرتون (4 جوالين)", 14000.0),
                WholesalePriceTier(20, "20+ كرتون", 12800.0),
                WholesalePriceTier(80, "طبلية (80 كرتون)", 11500.0)
            ),
            inStockQuantity = 290,
            deliveryDays = "2 أيام عمل",
            rating = 4.7,
            verifiedSupplier = true,
            origin = "صناعة وطنية",
            sku = "B2B-SOAP-5L",
            imageRes = R.drawable.img_wholesale_hero_1786982767905
        )
    )

    // -------------------------------------------------------------
    // Used Marketplace Data (Expanded with Many Items)
    // -------------------------------------------------------------

    val sampleSeller = SellerProfile(
        id = "SEL-402",
        name = "سامي القدسي",
        rating = 4.88,
        joinedDate = "عضو منذ يناير 2024",
        verified = true,
        activeAdsCount = 4,
        soldItemsCount = 18,
        phone = "+967 777 554 433"
    )

    val sellerAhmad = SellerProfile(
        id = "SEL-501",
        name = "أحمد عبدالملك الشامي",
        rating = 4.95,
        joinedDate = "عضو موثق منذ 2023",
        verified = true,
        activeAdsCount = 6,
        soldItemsCount = 34,
        phone = "+967 771 998 877"
    )

    val sellerFouad = SellerProfile(
        id = "SEL-602",
        name = "فؤاد المقطري",
        rating = 4.82,
        joinedDate = "عضو منذ مارس 2024",
        verified = true,
        activeAdsCount = 3,
        soldItemsCount = 11,
        phone = "+967 733 445 566"
    )

    val usedAds = listOf(
        UsedAd(
            id = "AD-1",
            title = "تويوتا لاندكروزر برادو TXL موديل 2022 نظيف كرت مجمرك",
            category = "سيارات ومركبات",
            price = 38500000.0,
            condition = AdCondition.LIKE_NEW,
            city = "صنعاء - حدة",
            publishDate = "منذ 3 ساعات",
            seller = sampleSeller,
            description = "برادو فحص كامل بدون أي صدمات أو رش، فتحة سقف، بصمة، شاشة أندرويد، مقاعد جلدية، ممشى 42,000 كم فقط واستخدام شخصي راقي.",
            isNegotiable = true,
            features = listOf("ممشى 42 ألف كم", "مجمرك ومرقم", "صيانة وكالة", "بصمة ودخول ذكي", "كاميرات 360"),
            locationDetail = "شارع حدة، جوار قاعة النبلاء",
            imageRes = R.drawable.used_toyota_prado_1786984243999
        ),
        UsedAd(
            id = "AD-2",
            title = "آيفون 15 برو ماكس 256 جيجا أزرق تيتانيوم نسبة البطارية 96%",
            category = "هواتف وأجهزة ذكية",
            price = 680000.0,
            condition = AdCondition.LIKE_NEW,
            city = "صنعاء - شارع صخر",
            publishDate = "منذ 5 ساعات",
            seller = sampleSeller,
            description = "الجهاز مع جميع ملحقاته الأصلية والكرتون، بدون أي خدوش إطلاقاً، شريحتين مع كفر ماج سيف هدية وشاحن أصلي.",
            isNegotiable = true,
            features = listOf("سعة 256GB", "بطارية 96%", "تيتانيوم أزرق", "كرتون وكابل أصلي", "شريحتين"),
            locationDetail = "شارع صخر التجاري",
            imageRes = R.drawable.used_iphone_15_1786984259541
        ),
        UsedAd(
            id = "AD-3",
            title = "طقم كنب تركي فاخر 8 مقاعد بحالة الجديد لغرفة المعيشة",
            category = "أثاث وديكور منزلي",
            price = 450000.0,
            condition = AdCondition.VERY_GOOD,
            city = "صنعاء - السبعين",
            publishDate = "منذ يوم واحد",
            seller = sellerAhmad,
            description = "خشب زان طبيعي متين مع قماش مخملي تركي مقاوم للبقع، تم الشراء قبل 6 أشهر واستخدام خفيف جداً لدواعي السفر مع طاولات الخدمة.",
            isNegotiable = true,
            features = listOf("8 مقاعد مريحة", "خشب زان طبيعي", "قماش مخمل تركي", "يشمل 3 طاولات خدمة"),
            locationDetail = "حي السبعين بالقرب من حديقة السبعين",
            imageRes = R.drawable.used_turkish_sofa_1786984272850
        ),
        UsedAd(
            id = "AD-4",
            title = "سامسونج جالاكسي S24 ألترا 512 جيجا تيتانيوم رمادي مع القلم",
            category = "هواتف وأجهزة ذكية",
            price = 620000.0,
            condition = AdCondition.LIKE_NEW,
            city = "صنعاء - الزبيري",
            publishDate = "منذ 6 ساعات",
            seller = sellerAhmad,
            description = "استخدام شهرين فقط مع كفالة سارية، مزايا الذكاء الاصطناعي كاملة Galaxy AI، كاميرا 200 ميجابكسل وشاشة مسطحة بدون أي خدش.",
            isNegotiable = true,
            features = listOf("ذاكرة 512GB", "قلم S-Pen مدمج", "كاميرا زووم 100x", "ضمان ساري"),
            locationDetail = "شارع الزبيري - مقابل برج الأمل",
            imageRes = R.drawable.used_iphone_15_1786984259541
        ),
        UsedAd(
            id = "AD-5",
            title = "ماك بوك برو M2 Pro شاشة 14 بوصة 16GB رام 512GB SSD",
            category = "كمبيوتر ولابتوب",
            price = 920000.0,
            condition = AdCondition.LIKE_NEW,
            city = "صنعاء - حدة",
            publishDate = "منذ يومين",
            seller = sellerFouad,
            description = "لابتوب للمصممين والمبرمجين، عدد دورات البطارية 45 دورة فقط وصحتها 99%، مع الكرتون والشاحن السريع 67W وحقيبة جلدية فاخرة.",
            isNegotiable = true,
            features = listOf("معالج M2 Pro 10 Core", "شاشة Liquid Retina XDR 120Hz", "16GB RAM", "بطارية 99%"),
            locationDetail = "حدة - جوار مجمع الكميم",
            imageRes = R.drawable.used_macbook_pro_1786984287536
        ),
        UsedAd(
            id = "AD-6",
            title = "جهاز بلايستيشن 5 مع ذراعين تحكم و 4 ألعاب أصلية",
            category = "ألعاب وإلكترونيات",
            price = 380000.0,
            condition = AdCondition.VERY_GOOD,
            city = "صنعاء - الدائري",
            publishDate = "منذ يومين",
            seller = sellerFouad,
            description = "نسخة الأقراص Disc Edition مع فيفا 24 وسبايدرمان 2 وقاعدة شحن الذراعين، الجهاز بحالة ممتازة وبدون أي حرارة أو صوت.",
            isNegotiable = false,
            features = listOf("نسخة السي دي Disc", "ذراعان أصليان DualSense", "قاعدة شحن", "4 ألعاب أصلية"),
            locationDetail = "شارع الدائري الغربي",
            imageRes = R.drawable.used_ps5_console_1786984299137
        ),
        UsedAd(
            id = "AD-7",
            title = "هيونداي سنتافي 2021 دبل دفع رباعي 7 ركاب فل كامل",
            category = "سيارات ومركبات",
            price = 24500000.0,
            condition = AdCondition.VERY_GOOD,
            city = "صنعاء - الستين الشمالي",
            publishDate = "منذ 3 أيام",
            seller = sellerAhmad,
            description = "سيارة عائلية اقتصادية محرك 4 سلندر تيربو، بانوراما، رادار أمامي، تحديد مسار، مقاعد تبريد وتسخين، فحص دوري مجمركة ومرقمة جاهزة لنقل الملكية.",
            isNegotiable = true,
            features = listOf("7 مقاعد جلد", "سقف بانوراما", "دفع رباعي AWD", "رادار وتنبيه تصادم"),
            locationDetail = "شارع الستين - تقاطع مذبح",
            imageRes = R.drawable.used_toyota_prado_1786984243999
        ),
        UsedAd(
            id = "AD-8",
            title = "طاولة طعام ملكية رخام طبيعي 8 كراسي خشب مطعم بالنحاس",
            category = "أثاث وديكور منزلي",
            price = 580000.0,
            condition = AdCondition.LIKE_NEW,
            city = "صنعاء - حي النهضة",
            publishDate = "منذ 4 أيام",
            seller = sampleSeller,
            description = "سطح رخام كارارا الإيطالي المقاوم للحرارة والخدش، كراسي مبطنة بقماش فاخر مريح، تصميم كلاسيكي راقي يزين الصالة.",
            isNegotiable = true,
            features = listOf("رخام كارارا طبيعي", "8 كراسي فخمة", "مقاوم للحرارة", "بحالة الجديد"),
            locationDetail = "حي النهضة السكني",
            imageRes = R.drawable.used_turkish_sofa_1786984272850
        ),
        UsedAd(
            id = "AD-9",
            title = "شاشة سامسونج سمارت 65 بوصة 4K QLED مع ساوند بار محيطي",
            category = "أجهزة منزلية وإلكترونيات",
            price = 390000.0,
            condition = AdCondition.VERY_GOOD,
            city = "صنعاء - شيران",
            publishDate = "منذ 5 أيام",
            seller = sellerFouad,
            description = "شاشة سمارت تدعم نتفلكس ويوتيوب مع ريموت طاقة شمسية ونظام صوت ساوند بار خارجي مع صب ووفر لاسلكي لتجربة سينمائية.",
            isNegotiable = true,
            features = listOf("حجم 65 بوصة QLED", "دقة 4K HDR10+", "ساوند بار 300W", "تطبيقات ذكية مدمجة"),
            locationDetail = "حي شيران السكني",
            imageRes = R.drawable.prd_smartwatch_1786983453714
        ),
        UsedAd(
            id = "AD-10",
            title = "شقة مفروشة VIP للايجار السنوي أو الشهري - 4 غرف وصالة",
            category = "عقارات وإيجارات",
            price = 450000.0,
            condition = AdCondition.BRAND_NEW,
            city = "صنعاء - حدة الحي الدبلوماسي",
            publishDate = "منذ أسبوع",
            seller = sellerAhmad,
            description = "شقة جديدة تشطيب سوبر ديلوكس، أثاث تركي ملكي جديد، منظومة طاقة شمسية 24 ساعة، مصعد، حراسة وموقف سيارات خاص.",
            isNegotiable = true,
            features = listOf("4 غرف نوم + صالة واسعة", "3 حمامات ومطبخ مجهز", "طاقة شمسية 24 ساعة", "موقف وحراسة"),
            locationDetail = "حدة - جوار السفارات",
            imageRes = R.drawable.img_used_hero_1786982782177
        )
    )

    // -------------------------------------------------------------
    // Wallet & Ledger FinTech Data
    // -------------------------------------------------------------

    val ledgerEntries = listOf(
        LedgerEntry("TXN-901", "REF-88412", "إيداع رصيد بالمحفظة (حوالة بنكية)", TransactionType.TOPUP, 50000.0, "اليوم، 11:20 ص", ServiceType.WALLET, "DEP-449", 148500.0),
        LedgerEntry("TXN-902", "REF-88411", "سداد طلب من مشاوي القصر الملكي", TransactionType.FOOD_PAYMENT, 8500.0, "أمس، 09:45 م", ServiceType.FOOD, "ORD-993", 98500.0),
        LedgerEntry("TXN-903", "REF-88410", "كاش باك الولاء الذهبي - مرسى ريواردز", TransactionType.CASHBACK, 850.0, "أمس، 09:46 م", ServiceType.WALLET, "CB-102", 107000.0),
        LedgerEntry("TXN-904", "REF-88409", "أجرة مشوار كابتن مرسى (سيارة خاصة)", TransactionType.RIDE_PAYMENT, 1850.0, "10 أغسطس، 04:15 م", ServiceType.RIDES, "RIDE-552", 106150.0),
        LedgerEntry("TXN-905", "REF-88408", "عربون حجز فندق مرسى جراند بالاس", TransactionType.HOTEL_BOOKING, 48000.0, "8 أغسطس، 02:00 م", ServiceType.HOTELS, "HTL-BK-11", 108000.0)
    )

    // -------------------------------------------------------------
    // Unified Orders / Master Transactions Data
    // -------------------------------------------------------------

    val unifiedOrders = listOf(
        UnifiedOrder(
            id = "ORD-7741",
            serviceType = ServiceType.SHOPPING,
            title = "سماعة Pro X اللاسلكية + ساعة AMOLED",
            providerName = "متجر التكنولوجيا الذكية",
            date = "اليوم، 12:40 م",
            totalAmount = 48000.0,
            status = OrderStatus.ON_THE_WAY,
            itemsSummary = "2 منتجات (سماعة كحلي + ساعة ذكية)",
            trackingCode = "MRS-TRK-7741"
        ),
        UnifiedOrder(
            id = "ORD-7740",
            serviceType = ServiceType.FOOD,
            title = "مشكل مشاوي ملكي + سلتة صنعانية",
            providerName = "مطعم ومشاوي القصر الملكي",
            date = "أمس، 09:45 م",
            totalAmount = 18800.0,
            status = OrderStatus.DELIVERED,
            itemsSummary = "وجبتان مع المشروبات والخبز الساخن",
            trackingCode = "MRS-TRK-7740"
        ),
        UnifiedOrder(
            id = "ORD-7739",
            serviceType = ServiceType.RIDES,
            title = "مشوار من حدة إلى برج النخبة بالسبعين",
            providerName = "الكابتن: محمد ناصر (تويوتا كورولا)",
            date = "10 أغسطس، 04:15 م",
            totalAmount = 1850.0,
            status = OrderStatus.DELIVERED,
            itemsSummary = "سيارة خاصة - 8.4 كم",
            trackingCode = "MRS-TRK-7739"
        ),
        UnifiedOrder(
            id = "ORD-7738",
            serviceType = ServiceType.HOTELS,
            title = "حجز جناح تنفيذي ديلوكس (ليلة واحدة)",
            providerName = "فندق مرسى جراند بالاس VIP",
            date = "8 أغسطس، 02:00 م",
            totalAmount = 48000.0,
            status = OrderStatus.CONFIRMED,
            itemsSummary = "ضيفان - إفطار مجاني متضمن",
            trackingCode = "MRS-TRK-7738"
        ),
        UnifiedOrder(
            id = "ORD-7737",
            serviceType = ServiceType.DELIVERY,
            title = "توصيل مستندات وعقود عمل هامة",
            providerName = "المندوب: عصام السريع",
            date = "5 أغسطس، 11:10 ص",
            totalAmount = 600.0,
            status = OrderStatus.DELIVERED,
            itemsSummary = "طرد مستندات مع توقيع استلام",
            trackingCode = "MRS-TRK-7737"
        )
    )

    // -------------------------------------------------------------
    // Notifications Data
    // -------------------------------------------------------------

    val notifications = listOf(
        MarsaNotification(
            id = "NOTIF-1",
            title = "طلبك في الطريق إليك!",
            body = "المندوب استلم شحنتك من متجر التكنولوجيا وهو على بعد 10 دقائق من عنوانك.",
            timestamp = "منذ 15 دقيقة",
            category = NotificationCategory.ORDERS,
            isRead = false
        ),
        MarsaNotification(
            id = "NOTIF-2",
            title = "استرداد كاش باك في محفظتك 💰",
            body = "تمت إضافة 850 ريال إلى رصيدك كمكافأة ولاء ذهبي من طلبك السابق.",
            timestamp = "أمس",
            category = NotificationCategory.WALLET,
            isRead = false
        ),
        MarsaNotification(
            id = "NOTIF-3",
            title = "كوبون خصم 20% للمشاوير صالح لليوم فقط",
            body = "استخدم الرمز RIDE20 واستمتع برحلات مخفضة داخل العاصمة.",
            timestamp = "منذ يومين",
            category = NotificationCategory.PROMOTIONS,
            isRead = true
        ),
        MarsaNotification(
            id = "NOTIF-4",
            title = "تذكير مناسبة الزفاف 💍",
            body = "بقي 63 يومًا على موعد المناسبة. لا تنسي تأكيد حجز مصمم الكوشة والورود.",
            timestamp = "منذ 3 أيام",
            category = NotificationCategory.SYSTEM,
            isRead = true
        )
    )

    // -------------------------------------------------------------
    // Chat Threads Data
    // -------------------------------------------------------------

    val chatThreads = listOf(
        ChatThread(
            id = "CHAT-1",
            title = "كابتن المشوار - محمد ناصر",
            serviceType = ServiceType.RIDES,
            lastMessage = "أنا أمام البوابة الرئيسية للعمارة الآن يا فندم",
            timestamp = "12:44 م",
            unreadCount = 1,
            participantRole = "سائق معتمد"
        ),
        ChatThread(
            id = "CHAT-2",
            title = "متجر التكنولوجيا الذكية",
            serviceType = ServiceType.SHOPPING,
            lastMessage = "تم تجهيز السماعة باللون الكحلي مع كابل شحن إضافي كهدية",
            timestamp = "11:30 ص",
            unreadCount = 0,
            participantRole = "شريك متجر"
        ),
        ChatThread(
            id = "CHAT-3",
            title = "قصر الفخامة للمناسبات",
            serviceType = ServiceType.WEDDINGS,
            lastMessage = "تمت مراجعة موعد بروفة الإضاءة والصوتيات يوم الخميس القادم",
            timestamp = "أمس",
            unreadCount = 0,
            participantRole = "منسق حفلات"
        ),
        ChatThread(
            id = "CHAT-4",
            title = "خدمة عملاء مرسى VIP",
            serviceType = ServiceType.WALLET,
            lastMessage = "أهلاً بك أستاذ عمر، تم حل استفسارك بشأن التسوية البنكية بنجاح",
            timestamp = "منذ 3 أيام",
            unreadCount = 0,
            participantRole = "فريق الدعم الفني"
        )
    )

    // -------------------------------------------------------------
    // Support Tickets Data
    // -------------------------------------------------------------

    val supportTickets = listOf(
        SupportTicket(
            id = "TCK-4401",
            subject = "استفسار عن تعديل موعد استلام الطلب",
            serviceType = ServiceType.SHOPPING,
            orderRef = "ORD-7741",
            status = "محلولة",
            priority = "عادية",
            createdDate = "أمس، 02:30 م",
            agentName = "سارة من فريق العناية"
        ),
        SupportTicket(
            id = "TCK-4402",
            subject = "طلب كشف حساب تفصيلي لعمليات المحفظة الشهرية",
            serviceType = ServiceType.WALLET,
            orderRef = "TXN-901",
            status = "قيد المتابعة",
            priority = "عالية",
            createdDate = "اليوم، 10:15 ص",
            agentName = "خالد من الدعم المالي"
        )
    )

    // -------------------------------------------------------------
    // Live Admin & Operations Pins
    // -------------------------------------------------------------

    val liveCourierPins = listOf(
        LiveCourierPin("CP-1", "الكابتن محمد (سيارة)", "سائق مشوار", "منطقة حدة", "في رحلة نشطة", 0.002f, 0.003f),
        LiveCourierPin("CP-2", "المندوب عصام (سكوتر)", "مندوب طرود", "منطقة السبعين", "متاح للطلب", -0.004f, 0.001f),
        LiveCourierPin("CP-3", "المندوب وليد (دراجة)", "توصيل طعام", "شارع صخر", "جاري استلام طلب", 0.001f, -0.005f),
        LiveCourierPin("CP-4", "الكابتن أحمد (عائلي)", "سائق VIP", "حي النهضة", "متاح للطلب", -0.002f, -0.003f),
        LiveCourierPin("CP-5", "المندوب ماجد (دينا)", "نقل بضائع جملة", "شارع الستين", "في طريق التسليم", 0.005f, 0.004f)
    )
}
