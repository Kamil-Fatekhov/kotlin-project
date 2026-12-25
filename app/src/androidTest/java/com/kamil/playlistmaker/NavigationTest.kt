package com.kamil.playlistmaker

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun searchOpensAndReturnsToMain() = verifyDestination("Поиск")

    @Test
    fun settingsOpenAndReturnToMain() = verifyDestination("Настройки")

    @Test
    fun playlistsOpenAndReturnToMain() = verifyDestination("Плейлисты")

    @Test
    fun favoritesOpenAndReturnToMain() = verifyDestination("Избранное")

    private fun verifyDestination(title: String) {
        composeRule.onNodeWithText(title).performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("section_title").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("section_title").assertIsDisplayed().assertTextEquals(title)
        composeRule.onNodeWithContentDescription("Назад").performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("section_title").fetchSemanticsNodes().isEmpty()
        }
        composeRule.onNodeWithText("Playlist maker").assertIsDisplayed()
    }
}
