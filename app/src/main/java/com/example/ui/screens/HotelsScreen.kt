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
import com.example.model.Hotel
import com.example.model.HotelBooking
import com.example.model.HotelRoom
import com.example.state.MarsaUiState
import com.example.ui.components.MarsaPrimaryButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HotelsScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onSelectHotel: (Hotel?) -> Unit,
    onBookRoom: (Hotel, HotelRoom, String, String, Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var checkInDate by remember { mutableStateOf("15 أغسطس 2026") }
    var checkOutDate by remember { mutableStateOf("17 أغسطس 2026") }
    var nightsCount by remember { mutableStateOf(2) }
    var guestsCount by remember { mutableStateOf(2) }
    var showBookingConfirmation by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (uiState.selectedHotel != null) uiState.selectedHotel.name else "حجوزات وفنادق مرسى",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaWhite),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "أفضل الأسعار مع تأكيد حجز فوري وضمان مرسى",
                            style = MaterialTheme.typography.bodySmall.copy(color = MarsaAqua, fontSize = 11.sp)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = {
                        if (uiState.selectedHotel != null) {
                            onSelectHotel(null)
                        } else {
                            onBack()
                        }
                    }) {
                        Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "رجوع", tint = MarsaWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MarsaNavy)
            )
        }
    ) { innerPadding ->
        if (uiState.selectedHotel == null) {
            // Hotel Search & Directory View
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
                                painter = painterResource(id = R.drawable.img_hotel_hero_1786982938105),
                                contentDescription = "فنادق وأجنحة مرسى",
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
                                    color = ServiceHotels,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "حجز فوري ومؤكد 100%",
                                        color = MarsaWhite,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "إقامة فاخرة وأجنحة VIP بأفضل الأسعار",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MarsaWhite
                                    )
                                )
                                Text(
                                    text = "فنادق 5 نجوم، شقق فندقية، ومنتجعات عائلية في أفضل المواقع",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MarsaAqua,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }
                }

                // Search Parameters Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "وجهة الإقامة والتواريخ",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(10.dp)),
                                    color = MarsaLightGray
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text("تسجيل الوصول", style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                                        Text(checkInDate, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = TextPrimary))
                                    }
                                }
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(10.dp)),
                                    color = MarsaLightGray
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text("تسجيل المغادرة", style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                                        Text(checkOutDate, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = TextPrimary))
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("النزلاء: $guestsCount بالغين • $nightsCount ليالي", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                                Text("صنعاء، اليمن", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = MarsaPetroleum))
                            }
                        }
                    }
                }

                // Hotels list
                items(MockDataProvider.hotels) { hotel ->
                    HotelListingCard(
                        hotel = hotel,
                        onSelect = { onSelectHotel(hotel) }
                    )
                }
            }
        } else {
            // Selected Hotel Details & Room Booking View
            val hotel = uiState.selectedHotel
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(MarsaLightGray),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MarsaWhite)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            if (hotel.imageRes != null) {
                                Image(
                                    painter = painterResource(id = hotel.imageRes),
                                    contentDescription = hotel.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(180.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(140.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color(0xFFEDE9FE)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.Hotel, contentDescription = null, tint = ServiceHotels, modifier = Modifier.size(54.dp))
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = hotel.name, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                            }

                            Text(text = "📍 ${hotel.location}", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = hotel.description, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary, lineHeight = 18.sp))

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(text = "المرافق والخدمات المتوفرة:", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                            Spacer(modifier = Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(hotel.amenities) { am ->
                                    Surface(shape = RoundedCornerShape(6.dp), color = Color(0xFFE8F8F6)) {
                                        Text(text = "✓ $am", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall.copy(color = MarsaPetroleum, fontWeight = FontWeight.Bold))
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "الغرف والأجنحة المتاحة",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = TextPrimary)
                    )
                }

                items(hotel.rooms) { room ->
                    RoomBookingCard(
                        room = room,
                        onBook = {
                            onBookRoom(hotel, room, checkInDate, checkOutDate, nightsCount, guestsCount)
                            showBookingConfirmation = true
                        }
                    )
                }
            }
        }
    }

    // Digital Booking Voucher Dialog
    if (showBookingConfirmation && uiState.activeHotelBooking != null) {
        val booking = uiState.activeHotelBooking
        AlertDialog(
            onDismissRequest = { showBookingConfirmation = false },
            confirmButton = {
                MarsaPrimaryButton(
                    text = "عرض الحجز في طلباتي",
                    onClick = { showBookingConfirmation = false }
                )
            },
            title = {
                Text(text = "تم تأكيد حجز الفندق بنجاح 🎉", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
            },
            text = {
                Column {
                    Text(text = "رقم الحجز: ${booking.bookingNumber}", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = MarsaPetroleum))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "الفندق: ${booking.hotel.name}")
                    Text(text = "الغرفة: ${booking.room.title}")
                    Text(text = "المدة: ${booking.nights} ليالي (${booking.checkIn} إلى ${booking.checkOut})")
                    Text(text = "الإجمالي: %,.0f ر.ي".format(booking.totalPrice), fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(90.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(MarsaLightGray),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(imageVector = Icons.Default.QrCode2, contentDescription = null, tint = MarsaNavy, modifier = Modifier.size(40.dp))
                            Text(text = "رمز الدخول الإلكتروني (QR)", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                        }
                    }
                }
            }
        )
    }
}

@Composable
fun HotelListingCard(
    hotel: Hotel,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { onSelect() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            if (hotel.imageRes != null) {
                Image(
                    painter = painterResource(id = hotel.imageRes),
                    contentDescription = hotel.name,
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
                        .height(110.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEDE9FE)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Hotel, contentDescription = null, tint = ServiceHotels, modifier = Modifier.size(44.dp))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = hotel.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = StateWarning, modifier = Modifier.size(16.dp))
                    Text(text = "${hotel.rating} (${hotel.stars} نجوم)", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
                }
            }

            Text(text = "📍 ${hotel.location}", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "تبدأ من %,.0f ر.ي / ليلة".format(hotel.pricePerNight),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MarsaPetroleum)
                )
                Button(
                    onClick = onSelect,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MarsaNavy),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.height(34.dp)
                ) {
                    Text("عرض الغرف", color = MarsaWhite, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
fun RoomBookingCard(
    room: HotelRoom,
    onBook: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MarsaWhite),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(text = room.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "🛏 ${room.bedType} • يتسع حتى ${room.maxGuests} ضيوف", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
            Text(text = "🛡 ${room.cancellationPolicy}", style = MaterialTheme.typography.labelSmall.copy(color = StateSuccess, fontWeight = FontWeight.SemiBold))

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "السعر لليلة الواحدة", style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                    Text(text = "%,.0f ر.ي".format(room.pricePerNight), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = MarsaNavy))
                }
                Button(
                    onClick = onBook,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MarsaTurquoise),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text("احجز الآن", color = MarsaNavy, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
