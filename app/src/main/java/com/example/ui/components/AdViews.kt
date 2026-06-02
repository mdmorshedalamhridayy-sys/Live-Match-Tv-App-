package com.example.ui.components

import android.content.Context
import android.util.Log
import android.widget.FrameLayout
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

// Start.io / StartApp Imports
import com.startapp.sdk.ads.banner.Banner
import com.startapp.sdk.adsbase.StartAppAd
import com.startapp.sdk.adsbase.StartAppSDK

private const val TAG = "StartIoAds"

object StartIoAdsManager {
    var isInitialized = false
        private set

    fun initialize(context: Context, appId: String = "205574993") {
        if (isInitialized) return
        try {
            Log.d(TAG, "Initializing StartApp SDK with App ID: $appId")
            // StartApp SDK Initialization API: StartAppSDK.init(context, appId, returnAdsEnabled)
            StartAppSDK.init(context, appId, false)
            // Enable Test ads in development builds to avoid policy violations
            StartAppSDK.setTestAdsEnabled(true)
            isInitialized = true
            Log.d(TAG, "StartApp SDK initialized successfully.")
        } catch (e: Exception) {
            Log.e(TAG, "Error initializing StartApp SDK: ${e.message}", e)
        }
    }

    fun showInterstitial(context: Context, onAdClosed: () -> Unit = {}) {
        try {
            Log.d(TAG, "Attempting to load and show StartApp Interstitial.")
            val startAppAd = StartAppAd(context)
            
            // Programmatically load and trigger show
            startAppAd.loadAd(StartAppAd.AdMode.AUTOMATIC)
            startAppAd.showAd()
            
            // Since SDK handles the overlay block, we trigger the callback
            onAdClosed()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to present full-screen interstitial ad: ${e.message}")
            onAdClosed() // Fallback to avoid blocking content flow
        }
    }
}

@Composable
fun StartIoBannerAd(
    modifier: Modifier = Modifier,
    adCategory: String = "Match Promo"
) {
    val context = LocalContext.current
    var adLoadError by remember { mutableStateOf(false) }

    if (!adLoadError) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(54.dp)
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            AndroidView(
                modifier = Modifier.fillMaxWidth().height(50.dp),
                factory = { ctx ->
                    FrameLayout(ctx).apply {
                        try {
                            // Ensure manager is initialized
                            StartIoAdsManager.initialize(ctx)
                            
                            // Initialize programmatic banner
                            val startAppBanner = Banner(ctx)
                            
                            // Add it to our frame layout
                            addView(startAppBanner)
                            
                            Log.d(TAG, "Programmatic Start.io Banner initialized for display.")
                        } catch (e: Exception) {
                            Log.e(TAG, "Error generating StartApp native banner: ${e.message}")
                            adLoadError = true
                        }
                    }
                },
                update = { view ->
                    try {
                        // Let SDK refresh the ads if needed
                    } catch (e: Exception) {
                        Log.e(TAG, "Error updating banner ad view: ${e.message}")
                    }
                }
            )
        }
    } else {
        // Fallback premium sponsor layout to provide beautiful visual experience
        LiveStreamSponsorCard(adCategory)
    }
}

@Composable
fun LiveStreamSponsorCard(
    category: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF1A1A1C))
                .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(12.dp))
                .clickable {
                    // Simulated sponsor install click
                }
        ) {
            // Left Accent Decorative Glow Strip in Neon Lime
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(58.dp)
                    .background(Color(0xFFD0FD3E))
                    .align(Alignment.CenterStart)
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 16.dp, end = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    // Tiny minimal raw "AD" badge
                    Box(
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "AD",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Experience Ultimate 4K with Premium TV Pass",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.9f),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Tiny Neon Accent Button
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFD0FD3E))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "INSTALL",
                        color = Color.Black,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }
        Text(
            text = "Start.io Integration • ID: 205574993",
            color = Color.White.copy(alpha = 0.2f),
            fontSize = 8.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        )
    }
}
