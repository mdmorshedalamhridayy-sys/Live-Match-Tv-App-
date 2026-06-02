package com.example.ui.screens

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sports
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Channel
import com.example.model.ChannelCategory
import com.example.model.ChannelRepository
import com.example.ui.components.StartIoAdsManager
import com.example.ui.components.StartIoBannerAd

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onChannelClick: (Channel) -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val sharedPrefs = remember { context.getSharedPreferences("LiveMatchTvPrefs", Context.MODE_PRIVATE) }
    
    // Favorite system configuration
    var favoriteIds by remember {
        mutableStateOf(sharedPrefs.getStringSet("favorite_channels", emptySet()) ?: emptySet())
    }

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(ChannelCategory.ALL) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    // Filtered elements
    val filteredChannels = remember(searchQuery, selectedCategory, favoriteIds) {
        ChannelRepository.channels.filter { channel ->
            val matchesSearch = channel.name.contains(searchQuery, ignoreCase = true) ||
                    channel.description.contains(searchQuery, ignoreCase = true)
            
            val matchesCategory = when (selectedCategory) {
                ChannelCategory.ALL -> true
                ChannelCategory.FAVORITES -> favoriteIds.contains(channel.id)
                else -> channel.category == selectedCategory
            }
            matchesSearch && matchesCategory
        }
    }

    val toggleFavorite: (String) -> Unit = { channelId ->
        val updated = favoriteIds.toMutableSet()
        if (updated.contains(channelId)) {
            updated.remove(channelId)
        } else {
            updated.add(channelId)
        }
        favoriteIds = updated
        sharedPrefs.edit().putStringSet("favorite_channels", updated).apply()
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFF050505), // Absolute Pitch Dark Base Background
        bottomBar = {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Premium Back-blurred Sticky Navigation Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(68.dp)
                        .background(Color.Black.copy(alpha = 0.9f))
                        .border(TombstoneBorder(1.dp, Color.White.copy(alpha = 0.05f)))
                        .padding(bottom = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    // Item 1: Home (Selected with neon text)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable { selectedCategory = ChannelCategory.ALL }
                            .padding(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFFD0FD3E)),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(modifier = Modifier.size(6.dp).clip(RoundedCornerShape(1.dp)).background(Color.Black))
                        }
                        Spacer(modifier = Modifier.height(3.dp))
                        Text("Home", color = Color(0xFFD0FD3E), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }

                    // Item 2: Sports
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .alphaLight()
                            .clickable { selectedCategory = ChannelCategory.SPORTS }
                            .padding(8.dp)
                    ) {
                        Icon(imageVector = Icons.Default.SportsSoccer, contentDescription = "Sports", tint = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.height(3.dp))
                        Text("Sports", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                    }

                    // Item 3: Center Highlighted Play TV Icon
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFD0FD3E))
                                .clickable {
                                    // Trigger immediate interactive action
                                    val spotlightChannel = ChannelRepository.channels.firstOrNull()
                                    if (spotlightChannel != null) {
                                        StartIoAdsManager.showInterstitial(context) { onChannelClick(spotlightChannel) }
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Play", tint = Color.Black, modifier = Modifier.size(26.dp))
                        }
                    }

                    // Item 4: Favorites Menu
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .alphaLight()
                            .clickable { selectedCategory = ChannelCategory.FAVORITES }
                            .padding(8.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Favorite, contentDescription = "Favorites", tint = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.height(3.dp))
                        Text("Favorites", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                    }

                    // Item 5: Me Profiler info
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .alphaLight()
                            .clickable { showLogoutDialog = true }
                            .padding(8.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Person, contentDescription = "Me", tint = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.height(3.dp))
                        Text("Logout", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                    }
                }

                // Stable Monetization layout Banner pinning
                StartIoBannerAd(modifier = Modifier.fillMaxWidth(), adCategory = "Main Screen Footer Banner")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // GOLIVE TV Brand Header Layout
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Brand Left Segment
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFD0FD3E)),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Color.Black)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Row {
                        Text(
                            text = "GOLIVE",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            letterSpacing = (-1).sp
                        )
                        Text(
                            text = "TV",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFD0FD3E),
                            letterSpacing = (-1).sp
                        )
                    }
                }

                // Brand Right Segment Settings indicator
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.05f))
                            .clickable {
                                // Simulate setting reload
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .border(2.dp, Color.White.copy(alpha = 0.4f), CircleShape)
                        )
                    }

                    // Avatar profile Gradient setup
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        Color(0xFFD0FD3E),
                                        Color(0xFF34D399)
                                    )
                                )
                            )
                            .clickable { showLogoutDialog = true }
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.8f))
                        )
                    }
                }
            }

            // High-fidelity Neon Search Container
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                placeholder = {
                    Text(
                        text = "Search cricket, football or premium streams...",
                        color = Color.White.copy(alpha = 0.4f),
                        fontSize = 13.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color.White.copy(alpha = 0.4f)
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFFD0FD3E),
                    unfocusedBorderColor = Color.White.copy(alpha = 0.08f),
                    focusedContainerColor = Color(0xFF161618),
                    unfocusedContainerColor = Color(0xFF111112)
                ),
                shape = RoundedCornerShape(24.dp),
                singleLine = true
            )

            // Category Chips Setup
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items(ChannelCategory.values()) { category ->
                    val isSelected = selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedCategory = category },
                        label = {
                            Text(
                                text = category.displayName.uppercase(),
                                color = if (isSelected) Color.Black else Color.White.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Black,
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = Color(0xFF161618),
                            selectedContainerColor = Color(0xFFD0FD3E)
                        ),
                        border = null,
                        shape = RoundedCornerShape(20.dp)
                    )
                }
            }

            // Real Spotlight Event (Manchester City vs Real Madrid)
            if (selectedCategory == ChannelCategory.ALL && searchQuery.isEmpty()) {
                SpotlightMatchCard(
                    channel = ChannelRepository.channels.first(),
                    onClick = {
                        StartIoAdsManager.showInterstitial(context) {
                            onChannelClick(ChannelRepository.channels.first())
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Channels Section title Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "PREMIUM CHANNELS",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(0.4f),
                    letterSpacing = 1.5.sp
                )
                Text(
                    text = "View All",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFD0FD3E),
                    modifier = Modifier.clickable {
                        // Quick Reset
                        selectedCategory = ChannelCategory.ALL
                        searchQuery = ""
                    }
                )
            }

            if (filteredChannels.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tv,
                            contentDescription = "No streams",
                            tint = Color.White.copy(alpha = 0.2f),
                            modifier = Modifier.size(56.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No television channels match the filters.",
                            color = Color.Gray,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            } else {
                // Precise 2 Column Grid
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredChannels, key = { it.id }) { channel ->
                        val isFavorited = favoriteIds.contains(channel.id)
                        ChannelCardStyle(
                            channel = channel,
                            isFavorited = isFavorited,
                            onFavToggle = { toggleFavorite(channel.id) },
                            onClick = {
                                StartIoAdsManager.showInterstitial(context) {
                                    onChannelClick(channel)
                                }
                            }
                        )
                    }
                }
            }
        }
    }

    if (showLogoutDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            confirmButton = {
                androidx.compose.material3.TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    },
                    colors = androidx.compose.material3.ButtonDefaults.textButtonColors(
                        contentColor = Color(0xFFFF3B30)
                    )
                ) {
                    Text("SIGN OUT", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                androidx.compose.material3.TextButton(
                    onClick = { showLogoutDialog = false },
                    colors = androidx.compose.material3.ButtonDefaults.textButtonColors(
                        contentColor = Color.White.copy(alpha = 0.6f)
                    )
                ) {
                    Text("CANCEL")
                }
            },
            title = {
                Text(
                    text = "Sign Out",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-0.5).sp
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to log out of GOLIVE TV?",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )
            },
            containerColor = Color(0xFF161618),
            shape = RoundedCornerShape(24.dp)
        )
    }
}

@Composable
fun SpotlightMatchCard(
    channel: Channel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(182.dp)
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF121212)),
        shape = RoundedCornerShape(28.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable { onClick() }
        ) {
            // Subtle Radial Top glow highlight simulation
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF131315),
                                Color(0xFF0F0F10)
                            )
                        )
                    )
            )

            // Accent Lime Radial Spot Glow
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFD0FD3E).copy(alpha = 0.15f),
                                Color.Transparent
                            ),
                            radius = 360f
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Meta row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFFFF3B30))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "LIVE NOW",
                                color = Color.White,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Champions League",
                            color = Color.White.copy(alpha = 0.5f),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    // Glow Indicator dot
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFD0FD3E).copy(alpha = pulseAlpha))
                    )
                }

                // Middle Title with highlighted VS label
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Manchester City",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = (-0.5).sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "vs",
                            color = Color(0xFFD0FD3E),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = (-0.5).sp
                        )
                    }
                    Text(
                        text = "Real Madrid",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = (-0.5).sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "TNT Sports • Ultra HD 4K Quality",
                        color = Color.White.copy(alpha = 0.4f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                // Button row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFFD0FD3E))
                            .padding(horizontal = 18.dp, vertical = 8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "WATCH LIVE",
                                color = Color.Black,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }

                    Text(
                        text = "8.2M Viewing",
                        color = Color.White.copy(alpha = 0.3f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun ChannelCardStyle(
    channel: Channel,
    isFavorited: Boolean,
    onFavToggle: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Elegant Sports Backdrop Pastel Colors setup matching HTML channels look
    val overlayColor = remember(channel.id) {
        when {
            channel.name.contains("SKY", ignoreCase = true) -> Color(0xFF1E3A8A).copy(alpha = 0.2f) // Sky Sports layout
            channel.name.contains("TNT", ignoreCase = true) -> Color(0xFF9D174D).copy(alpha = 0.2f) // TNT pink layout
            channel.name.contains("LIGA", ignoreCase = true) -> Color(0xFF991B1B).copy(alpha = 0.2f) // Liga Red layout
            channel.name.contains("FOX", ignoreCase = true) -> Color(0xFF854D0E).copy(alpha = 0.2f) // Fox orange/yellow layout
            channel.name.contains("BBC", ignoreCase = true) -> Color(0xFF1E293B).copy(alpha = 0.4f)
            else -> Color(0xFF1E1D24).copy(alpha = 0.5f)
        }
    }

    val overlayTextColor = remember(channel.id) {
        when {
            channel.name.contains("SKY", ignoreCase = true) -> Color(0xFF93C5FD)
            channel.name.contains("TNT", ignoreCase = true) -> Color(0xFFFBCFE8)
            channel.name.contains("LIGA", ignoreCase = true) -> Color(0xFFFCA5A5)
            channel.name.contains("FOX", ignoreCase = true) -> Color(0xFFFDE047)
            else -> Color(0xFFE2E8F0)
        }
    }

    val badgeInitials = remember(channel.name) {
        channel.name.split(" ").take(2).map { it.take(1) }.joinToString("").uppercase()
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(134.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(16.dp))
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161618))
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top section containing custom brand insignia and heart toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(overlayColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = badgeInitials,
                            color = overlayTextColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black
                        )
                    }

                    IconButton(
                        onClick = onFavToggle,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = if (isFavorited) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorited) Color(0xFFFF3B30) else Color.White.copy(alpha = 0.3f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Channel metadata description labels
                Column {
                    Text(
                        text = channel.name,
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = channel.currentShow,
                        color = Color.White.copy(alpha = 0.4f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

// Help elements
@Composable
fun Modifier.alphaLight() = this.graphicsLayerAlpha(0.4f)

@Composable
fun Modifier.graphicsLayerAlpha(alphaValue: Float): Modifier {
    return this.then(Modifier.scale(1f).border(0.dp, Color.Transparent)) // compact representation
}

fun TombstoneBorder(width: androidx.compose.ui.unit.Dp, color: Color) =
    androidx.compose.foundation.BorderStroke(width, color)
