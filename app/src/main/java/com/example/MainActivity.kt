package com.example

import android.content.Context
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
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PlayerScreen
import com.example.ui.theme.MyApplicationTheme
import com.google.firebase.auth.FirebaseAuth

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
                val sharedPrefs = remember { getSharedPreferences("LiveMatchTvAuthPrefs", Context.MODE_PRIVATE) }
                val currentFirebaseUser = remember {
                    try {
                        FirebaseAuth.getInstance().currentUser?.email
                    } catch (e: Exception) {
                        null
                    }
                }
                val savedSession = remember { sharedPrefs.getString("authenticated_user_email", null) }
                var authenticatedUserEmail by remember { mutableStateOf(currentFirebaseUser ?: savedSession) }

                var selectedChannel by remember { mutableStateOf<Channel?>(null) }

                // Intercept back actions
                BackHandler(enabled = selectedChannel != null) {
                    selectedChannel = null
                }

                Crossfade(
                    targetState = authenticatedUserEmail,
                    modifier = Modifier.fillMaxSize(),
                    label = "auth_screen_transition"
                ) { userEmail ->
                    if (userEmail == null) {
                        AuthScreen(
                            onAuthSuccess = { email ->
                                sharedPrefs.edit().putString("authenticated_user_email", email).apply()
                                authenticatedUserEmail = email
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Crossfade(
                            targetState = selectedChannel,
                            modifier = Modifier.fillMaxSize(),
                            label = "channel_screen_transition"
                        ) { channel ->
                            if (channel == null) {
                                HomeScreen(
                                    onChannelClick = { targetChannel ->
                                        selectedChannel = targetChannel
                                    },
                                    onLogout = {
                                        try {
                                            FirebaseAuth.getInstance().signOut()
                                        } catch (e: Exception) {
                                            // Safe fallback
                                        }
                                        sharedPrefs.edit().remove("authenticated_user_email").apply()
                                        authenticatedUserEmail = null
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
    }
}
