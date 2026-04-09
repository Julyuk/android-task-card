package com.example.taskcard

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented UI tests for TaskCardScreen composable.
 * These tests run on a real device/emulator and verify the full UI behaviour:
 * initial rendering, state changes after button clicks, and counter updates.
 */
@RunWith(AndroidJUnit4::class)
class TaskCardScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    // ── Initial rendering ──────────────────────────────────────────────────────

    @Test
    fun initialState_taskTitleIsDisplayed() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Вивчити мобільну розробку").assertIsDisplayed()
    }

    @Test
    fun initialState_priorityBadgeIsDisplayed() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Пріоритет: Середній").assertIsDisplayed()
    }

    @Test
    fun initialState_markAsDoneButtonIsDisplayed() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").assertIsDisplayed()
    }

    @Test
    fun initialState_counterShowsZero() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Натиснуто разів: 0").assertIsDisplayed()
    }

    @Test
    fun initialState_cancelButtonDoesNotExist() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Відмінити").assertDoesNotExist()
    }

    @Test
    fun initialState_checkmarkEmojiDoesNotExist() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("✅").assertDoesNotExist()
    }

    // ── After first click ──────────────────────────────────────────────────────

    @Test
    fun afterFirstClick_buttonTextChangesToCancel() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Відмінити").assertIsDisplayed()
    }

    @Test
    fun afterFirstClick_markAsDoneButtonDisappears() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Позначити виконаною").assertDoesNotExist()
    }

    @Test
    fun afterFirstClick_counterShowsOne() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Натиснуто разів: 1").assertIsDisplayed()
    }

    @Test
    fun afterFirstClick_checkmarkEmojiIsDisplayed() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("✅").assertIsDisplayed()
    }

    @Test
    fun afterFirstClick_taskTitleRemainsVisible() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Вивчити мобільну розробку").assertIsDisplayed()
    }

    @Test
    fun afterFirstClick_priorityBadgeRemainsVisible() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Пріоритет: Середній").assertIsDisplayed()
    }

    // ── After second click (toggle back) ──────────────────────────────────────

    @Test
    fun afterSecondClick_buttonTextChangesBackToMarkAsDone() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Відмінити").performClick()
        composeTestRule.onNodeWithText("Позначити виконаною").assertIsDisplayed()
    }

    @Test
    fun afterSecondClick_cancelButtonDisappears() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Відмінити").performClick()
        composeTestRule.onNodeWithText("Відмінити").assertDoesNotExist()
    }

    @Test
    fun afterSecondClick_counterShowsTwo() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Відмінити").performClick()
        composeTestRule.onNodeWithText("Натиснуто разів: 2").assertIsDisplayed()
    }

    @Test
    fun afterSecondClick_checkmarkEmojiDisappears() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Відмінити").performClick()
        composeTestRule.onNodeWithText("✅").assertDoesNotExist()
    }

    // ── Multiple clicks ────────────────────────────────────────────────────────

    @Test
    fun fiveClicks_counterShowsFive() {
        composeTestRule.setContent { TaskCardScreen() }
        // Clicks alternate button text, so we track it explicitly
        composeTestRule.onNodeWithText("Позначити виконаною").performClick() // 1
        composeTestRule.onNodeWithText("Відмінити").performClick()           // 2
        composeTestRule.onNodeWithText("Позначити виконаною").performClick() // 3
        composeTestRule.onNodeWithText("Відмінити").performClick()           // 4
        composeTestRule.onNodeWithText("Позначити виконаною").performClick() // 5
        composeTestRule.onNodeWithText("Натиснуто разів: 5").assertIsDisplayed()
    }

    @Test
    fun sixClicks_counterShowsSix_andIsDoneIsFalse() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick() // 1
        composeTestRule.onNodeWithText("Відмінити").performClick()           // 2
        composeTestRule.onNodeWithText("Позначити виконаною").performClick() // 3
        composeTestRule.onNodeWithText("Відмінити").performClick()           // 4
        composeTestRule.onNodeWithText("Позначити виконаною").performClick() // 5
        composeTestRule.onNodeWithText("Відмінити").performClick()           // 6
        composeTestRule.onNodeWithText("Натиснуто разів: 6").assertIsDisplayed()
        // After even number of clicks, task is back to not-done
        composeTestRule.onNodeWithText("Позначити виконаною").assertIsDisplayed()
    }

    // ── Button accessibility ───────────────────────────────────────────────────

    @Test
    fun button_isClickable() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною")
            .assertHasClickAction()
    }

    @Test
    fun button_afterFirstClick_isStillClickable() {
        composeTestRule.setContent { TaskCardScreen() }
        composeTestRule.onNodeWithText("Позначити виконаною").performClick()
        composeTestRule.onNodeWithText("Відмінити").assertHasClickAction()
    }
}
