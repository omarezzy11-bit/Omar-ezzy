package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ServiceType
import com.example.model.UniversalSearchResult
import com.example.state.MarsaUiState
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.ServiceBadge
import com.example.ui.components.getServiceIcon
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UniversalSearchScreen(
    uiState: MarsaUiState,
    onBack: () -> Unit,
    onQueryChange: (String) -> Unit,
    onResultClick: (UniversalSearchResult) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onQueryChange,
                        placeholder = { Text("ابحث في كافة خدمات مرسى...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MarsaWhite,
                            unfocusedContainerColor = MarsaWhite,
                            focusedBorderColor = MarsaTurquoise,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        singleLine = true,
                        leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = MarsaPetroleum) },
                        trailingIcon = {
                            if (uiState.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onQueryChange("") }) {
                                    Icon(imageVector = Icons.Default.Clear, contentDescription = "مسح", tint = TextMuted)
                                }
                            }
                        }
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "رجوع", tint = MarsaWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MarsaNavy)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MarsaLightGray)
        ) {
            if (uiState.searchQuery.isBlank()) {
                // Initial suggestions
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("عمليات البحث الأكثر شيوعاً:", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = TextPrimary))
                    Spacer(modifier = Modifier.height(10.dp))
                    listOf("سماعة Pro X", "مشاوي القصر", "حجز فندق", "قاعة أعراس", "برادو 2022", "زيت نباتي جملة").forEach { term ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { onQueryChange(term) },
                            shape = RoundedCornerShape(10.dp),
                            color = MarsaWhite,
                            border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(imageVector = Icons.Default.History, contentDescription = null, tint = TextMuted, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(text = term, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            } else if (uiState.searchResults.isEmpty()) {
                EmptyStateCard(
                    title = "لم يتم العثور على نتائج",
                    description = "جرب البحث بكلمات أخرى أو تصفح الخدمات مباشرة من الصفحة الرئيسية",
                    icon = Icons.Default.SearchOff
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Text(
                            text = "نتائج البحث (${uiState.searchResults.size} نتيجة)",
                            style = MaterialTheme.typography.labelMedium.copy(color = TextSecondary, fontWeight = FontWeight.Bold)
                        )
                    }

                    items(uiState.searchResults) { res ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onResultClick(res) },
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
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(res.serviceType.accentColor.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = getServiceIcon(res.serviceType),
                                        contentDescription = null,
                                        tint = res.serviceType.accentColor,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = res.title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, color = MarsaNavy), maxLines = 1)
                                    Text(text = res.subtitle, style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary), maxLines = 1)
                                }

                                ServiceBadge(serviceType = res.serviceType)
                            }
                        }
                    }
                }
            }
        }
    }
}
