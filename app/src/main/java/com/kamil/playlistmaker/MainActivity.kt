package com.kamil.playlistmaker

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kamil.playlistmaker.ui.MainScreen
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
                    Toast.makeText(
                        this,
                        getString(R.string.button_pressed, getString(section.titleRes)),
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            }
        }
    }
}
