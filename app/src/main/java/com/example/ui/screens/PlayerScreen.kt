package com.example.ui.screens

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.model.Channel
import com.example.ui.components.StartIoBannerAd
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class ChatMessage(val sender: String, val text: String, val timestamp: String, val isUser: Boolean = false)

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun PlayerScreen(
    channel: Channel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var isLoadingStream by remember { mutableStateOf(true) }
    var webViewInstance by remember { mutableStateOf<WebView?>(null) }
    var selectedServer by remember { mutableStateOf("Main HD Server") }

    // Toggle Favorite Local Setup
    val sharedPrefs = remember { context.getSharedPreferences("LiveMatchTvPrefs", Context.MODE_PRIVATE) }
    var favoriteIds by remember {
        mutableStateOf(sharedPrefs.getStringSet("favorite_channels", emptySet()) ?: emptySet())
    }
    val isFavorited = favoriteIds.contains(channel.id)

    val toggleFavorite: () -> Unit = {
        val updated = favoriteIds.toMutableSet()
        if (updated.contains(channel.id)) {
            updated.remove(channel.id)
        } else {
            updated.add(channel.id)
        }
        favoriteIds = updated
        sharedPrefs.edit().putStringSet("favorite_channels", updated).apply()
    }

    // Community Mock Chat Feed
    val chatMessages = remember {
        mutableStateListOf(
            ChatMessage("SkyFan_99", "Let's gooo! What a beautiful setup 🔥", "11:30 AM"),
            ChatMessage("CricketChamp", "Is prediction active? PTV Stream quality looks amazing!", "11:31 AM"),
            ChatMessage("SuperFooty", "Match looks fast today, hope we see early goals", "11:31 AM"),
            ChatMessage("LiveTvFanatic", "No lags whatsoever. Best live streaming client 🎬", "11:32 AM")
        )
    }

    // Auto simulated comments to make the feed feel active
    val botNames = listOf("Alex_Gooner", "SachaSports", "GoalHunter9", "T20Master", "WicketTaker", "StrikeKing")
    val botComments = listOf(
        "Who is dominating the match statistics currently?",
        "Beautiful strike! Unbelievable performance!",
        "Perfect 1080p frame rate, absolutely loving the lack of delay",
        "Which channel has the English audio feed active?",
        "Amazing match! Both teams are playing aggressively.",
        "GOAAALLL! Oh my god that was brilliant!",
        "UFC fight night live details are updated next too!",
        "Willow TV coverage is amazing today.",
        "The Ash series coverage is legendary!"
    )

    LaunchedEffect(Unit) {
        while (true) {
            delay(8000) // append new comment periodically
            val randomBot = botNames.random()
            val randomComment = botComments.random()
            chatMessages.add(ChatMessage(randomBot, randomComment, "Now"))
        }
    }

    var userMessageText by remember { mutableStateOf("") }
    val chatListState = rememberLazyListState()

    // Scroll to bottom when message arrives
    LaunchedEffect(chatMessages.size) {
        if (chatMessages.isNotEmpty()) {
            chatListState.animateScrollToItem(chatMessages.size - 1)
        }
    }

    fun submitUserMessage() {
        if (userMessageText.trim().isNotEmpty()) {
            chatMessages.add(ChatMessage("You", userMessageText, "Just Now", isUser = true))
            userMessageText = ""
            // Trigger simulated bot reply
            coroutineScope.launch {
                delay(1500)
                val replyOptions = listOf(
                    "Agreed! Completely matches my analysis.",
                    "Nice view there! Let's watch the replay.",
                    "Exactly, the tactics are paying off.",
                    "Amazing stream!"
                )
                chatMessages.add(ChatMessage(botNames.random(), replyOptions.random(), "Now"))
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFF050505), // Extra pitch dark screen background for focus
        bottomBar = {
            StartIoBannerAd(modifier = Modifier.fillMaxWidth(), adCategory = "Player Bottom Banner")
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Player Navigation bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0D0D0F))
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        webViewInstance?.destroy()
                        onBackClick()
                    },
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFF1E1D24))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "WATCHING NOW",
                        fontSize = 11.sp,
                        color = Color(0xFFD0FD3E), // Immersive Lime Accent
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = channel.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Header Refresh Player Button
                IconButton(
                    onClick = {
                        isLoadingStream = true
                        webViewInstance?.reload()
                    },
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFF1E1D24))
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Reload Player",
                        tint = Color.White
                    )
                }
            }

            // WebView Stream Frame Container (16:9 cinematic aspect ratio)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.77f) // 16:9 layout
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                // Real Live Embed Stream Client
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { ctx ->
                        WebView(ctx).apply {
                            webViewInstance = this
                            layoutParams = FrameLayout.LayoutParams(
                                FrameLayout.LayoutParams.MATCH_PARENT,
                                FrameLayout.LayoutParams.MATCH_PARENT
                            )
                            webViewClient = object : WebViewClient() {
                                override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
                                    super.onPageStarted(view, url, favicon)
                                    isLoadingStream = true
                                }

                                override fun onPageFinished(view: WebView?, url: String?) {
                                    super.onPageFinished(view, url)
                                    isLoadingStream = false
                                }

                                override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                                    // Make sure popups or external redirections are blocked to avoid spam
                                    val url = request?.url?.toString() ?: ""
                                    return if (url.contains("streamcrichd.com") || url.contains("fetch.php")) {
                                        false // load inside the webview peacefully
                                    } else {
                                        true // block pop-ups
                                    }
                                }
                            }

                            webChromeClient = object : WebChromeClient() {
                                // Handles basic media events & controls
                            }

                            // Secure WebSettings setup
                            settings.apply {
                                javaScriptEnabled = true
                                domStorageEnabled = true
                                databaseEnabled = true
                                mediaPlaybackRequiresUserGesture = false
                                loadsImagesAutomatically = true
                                javaScriptCanOpenWindowsAutomatically = false
                                allowContentAccess = true
                                allowFileAccess = true
                            }

                            // Load the iframe fetch stream url
                            loadUrl(channel.streamUrl)
                        }
                    },
                    update = {
                        // Keeps existing instancing loaded
                    }
                )

                // Fancy visual overlay loading screen
                androidx.compose.animation.AnimatedVisibility(
                    visible = isLoadingStream,
                    enter = fadeIn(animationSpec = tween(300)),
                    exit = fadeOut(animationSpec = tween(300))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.9f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(
                                color = Color(0xFFD0FD3E),
                                strokeWidth = 3.dp,
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "BUFFERING SECURE HD STREAM...",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Please wait, bypassing server adwalls...",
                                color = Color.Gray,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }

            // Quick Info & Share Actions Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0F0E13))
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Connected Server Toggle Info Chip
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(Color(0xFF1E1D24), RoundedCornerShape(8.dp))
                        .clickable {
                            selectedServer = if (selectedServer == "Main HD Server") "Premium Backup Server 2" else "Main HD Server"
                            isLoadingStream = true
                            // Restart WebView with alternative mirror simulation or fresh load
                            webViewInstance?.reload()
                        }
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Speed,
                        contentDescription = "Server",
                        tint = Color(0xFF00FF66),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = selectedServer,
                        color = Color.LightGray,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Change Server",
                        tint = Color.Gray,
                        modifier = Modifier
                            .padding(start = 4.dp)
                            .size(12.dp)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Favorite Action
                    IconButton(
                        onClick = toggleFavorite,
                        colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFF1E1D24))
                    ) {
                        Icon(
                            imageVector = if (isFavorited) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite Toggle",
                            tint = if (isFavorited) Color(0xFFFF2442) else Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Share Link Action
                    Button(
                        onClick = {
                            try {
                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_SUBJECT, "Watch Live Sports on Live Match TV")
                                    putExtra(
                                        Intent.EXTRA_TEXT,
                                        "Stream ${channel.name} LIVE now! Play on Live Match TV Client app."
                                    )
                                }
                                context.startActivity(Intent.createChooser(shareIntent, "Share Live Stream"))
                            } catch (e: Exception) {
                                // fail-safe
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF2442)),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Share",
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "SHARE STREAM",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Description card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF111016))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF00FF66))
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "CURRENT BROADCAST",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF00FF66),
                            letterSpacing = 0.5.sp
                        )
                    }
                    Text(
                        text = channel.currentShow,
                        fontSize = 13.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                    Text(
                        text = channel.description,
                        fontSize = 11.sp,
                        color = Color.Gray,
                        maxLines = 2,
                        lineHeight = 14.sp,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Live Community Chat Header Text
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Live Community Chat",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF2442))
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "14,842 fan online",
                        color = Color.LightGray,
                        fontSize = 11.sp
                    )
                }
            }

            // Community scrolling chat feeds
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .background(Color(0xFF0D0C11), RoundedCornerShape(12.dp))
                    .padding(8.dp),
                state = chatListState,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(chatMessages) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                    ) {
                        if (!msg.isUser) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFFF2442).copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = msg.sender.take(1).uppercase(),
                                    color = Color(0xFFFF2442),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                        }

                        Column(
                            modifier = Modifier.weight(1f, fill = false),
                            horizontalAlignment = if (msg.isUser) Alignment.End else Alignment.Start
                        ) {
                            Text(
                                text = msg.sender,
                                color = if (msg.isUser) Color(0xFFFF2442) else Color.LightGray,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Box(
                                modifier = Modifier
                                    .clip(
                                        RoundedCornerShape(
                                            topStart = if (msg.isUser) 12.dp else 2.dp,
                                            topEnd = if (msg.isUser) 2.dp else 12.dp,
                                            bottomStart = 12.dp,
                                            bottomEnd = 12.dp
                                        )
                                    )
                                    .background(if (msg.isUser) Color(0xFFFF2442) else Color(0xFF1E1D24))
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = msg.text,
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    lineHeight = 15.sp
                                )
                            }
                        }
                    }
                }
            }

            // Chat input row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = userMessageText,
                    onValueChange = { userMessageText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text(
                            text = "Add custom fan comment...",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFFFF2442),
                        unfocusedBorderColor = Color(0xFF1E1D24),
                        focusedContainerColor = Color(0xFF0F0E13),
                        unfocusedContainerColor = Color(0xFF0F0E13)
                    ),
                    shape = RoundedCornerShape(24.dp),
                    singleLine = true
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = { submitUserMessage() },
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFFFF2442)),
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Send",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }

    // Clean up WebView when leaving screen
    DisposableEffect(channel.id) {
        onDispose {
            webViewInstance?.destroy()
        }
    }
}
