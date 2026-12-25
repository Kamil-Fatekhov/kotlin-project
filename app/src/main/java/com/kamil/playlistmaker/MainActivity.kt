package com.kamil.playlistmaker

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kamil.playlistmaker.ui.MainScreen
import com.kamil.playlistmaker.ui.MainSection
import com.kamil.playlistmaker.ui.PlaylistMakerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.rgb(55, 114, 231)),
            navigationBarStyle = SystemBarStyle.light(android.graphics.Color.WHITE, android.graphics.Color.BLACK),
        )
        setContent {
            PlaylistMakerTheme {
                MainScreen { section ->
                    val destination = when (section) {
                        MainSection.SEARCH -> SearchActivity::class.java
                        MainSection.PLAYLISTS -> PlaylistsActivity::class.java
                        MainSection.FAVORITES -> FavoritesActivity::class.java
                        MainSection.SETTINGS -> SettingsActivity::class.java
                    }
                    startActivity(Intent(this, destination))
                }
            }
        }
    }
}
