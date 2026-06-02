package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.model.Channel
import com.example.ui.components.StartIoAdsManager
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PlayerScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Edge-to-edge layout mode enabled
        enableEdgeToEdge()

        try {
            // Proactively initialize Start.io/StartApp SDK
            StartIoAdsManager.initialize(this, "205574993")
        } catch (e: Exception) {
            // Safe guard fallback
        }

        setContent {
            MyApplicationTheme {
                var selectedChannel by remember { mutableStateOf<Channel?>(null) }

                // Intercept back actions
                BackHandler(enabled = selectedChannel != null) {
                    selectedChannel = null
                }

                Crossfade(
                    targetState = selectedChannel,
                    modifier = Modifier.fillMaxSize(),
                    label = "screen_transition"
                ) { channel ->
                    if (channel == null) {
                        HomeScreen(
                            onChannelClick = { targetChannel ->
                                selectedChannel = targetChannel
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        PlayerScreen(
                            channel = channel,
                            onBackClick = {
                                selectedChannel = null
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}
