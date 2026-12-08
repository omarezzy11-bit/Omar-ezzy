package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.UserAddress
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddressPickerSheet(
    addresses: List<UserAddress>,
    selectedAddress: UserAddress,
    onSelectAddress: (UserAddress) -> Unit,
    onAddAddress: (String, String, String) -> Unit,
    onDismiss: () -> Unit
) {
    var showAddForm by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("صنعاء") }
    var district by remember { mutableStateOf("") }
    var details by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MarsaWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (showAddForm) "إضافة عنوان جديد" else "اختر موقع التوصيل الحالي",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy)
                )
                if (!showAddForm) {
                    TextButton(onClick = { showAddForm = true }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = MarsaPetroleum)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("عنوان جديد", color = MarsaPetroleum, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (!showAddForm) {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(addresses) { addr ->
                        val isSelected = addr.id == selectedAddress.id
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectAddress(addr)
                                    onDismiss()
                                },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) Color(0xFFE8F8F6) else MarsaLightGray
                            ),
                            border = if (isSelected) androidx.compose.foundation.BorderStroke(1.5.dp, MarsaTurquoise) else null
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = if (isSelected) MarsaPetroleum else TextSecondary)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(text = addr.title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                                        Text(text = "${addr.city} - ${addr.district} • ${addr.street}", style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary))
                                    }
                                }
                                if (isSelected) {
                                    Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = MarsaPetroleum)
                                }
                            }
                        }
                    }
                }
            } else {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("اسم العنوان (المنزل، العمل، الاستراحة...)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = district,
                    onValueChange = { district = it },
                    label = { Text("الحي أو الشارع") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = details,
                    onValueChange = { details = it },
                    label = { Text("تفاصيل إضافية (رقم العمارة / علامة مميزة)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(14.dp))
                MarsaPrimaryButton(
                    text = "حفظ واختيار العنوان",
                    onClick = {
                        if (title.isNotBlank() && district.isNotBlank()) {
                            onAddAddress(title, city, "$district - $details")
                            showAddForm = false
                            onDismiss()
                        }
                    }
                )
            }
        }
    }
}
