package com.kamil.playlistmaker

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kamil.playlistmaker.ui.MainScreen
import com.kamil.playlistmaker.ui.MainSection
import com.kamil.playlistmaker.ui.PlaylistMakerTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun allFourSectionsAreDisplayedAndClickable() {
        val clicked = mutableListOf<MainSection>()
        composeRule.setContent {
            PlaylistMakerTheme { MainScreen(onSectionClick = { clicked.add(it) }) }
        }

        composeRule.onNodeWithText("Playlist maker").assertIsDisplayed()
        listOf("Поиск", "Плейлисты", "Избранное", "Настройки").forEach { title ->
            composeRule.onNodeWithText(title).assertIsDisplayed().performClick()
        }

        composeRule.runOnIdle { assertEquals(MainSection.entries.toList(), clicked) }
    }
}
