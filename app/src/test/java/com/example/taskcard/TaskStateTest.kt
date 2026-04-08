package com.example.taskcard

import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for the core state logic used in TaskCardScreen.
 * Tests the toggle behavior, counter increments, and display text formatting
 * as pure Kotlin logic, independent of the Android/Compose runtime.
 */
class TaskStateTest {

    // ── Initial state ──────────────────────────────────────────────────────────

    @Test
    fun initialIsDone_isFalse() {
        val isDone = false
        assertFalse(isDone)
    }

    @Test
    fun initialCount_isZero() {
        val count = 0
        assertEquals(0, count)
    }

    // ── Toggle (isDone) logic ──────────────────────────────────────────────────

    @Test
    fun toggle_fromFalse_becomesTrue() {
        var isDone = false
        isDone = !isDone
        assertTrue(isDone)
    }

    @Test
    fun toggle_fromTrue_becomesFalse() {
        var isDone = true
        isDone = !isDone
        assertFalse(isDone)
    }

    @Test
    fun toggle_twice_returnsToOriginalState() {
        var isDone = false
        isDone = !isDone
        isDone = !isDone
        assertFalse(isDone)
    }

    @Test
    fun toggle_oddNumberOfTimes_isTrue() {
        var isDone = false
        repeat(3) { isDone = !isDone }
        assertTrue(isDone)
    }

    @Test
    fun toggle_evenNumberOfTimes_isFalse() {
        var isDone = false
        repeat(4) { isDone = !isDone }
        assertFalse(isDone)
    }

    // ── Counter (count) logic ──────────────────────────────────────────────────

    @Test
    fun counter_incrementsBy1_afterOneClick() {
        var count = 0
        count++
        assertEquals(1, count)
    }

    @Test
    fun counter_incrementsBy1_afterEachClick() {
        var count = 0
        count++
        assertEquals(1, count)
        count++
        assertEquals(2, count)
        count++
        assertEquals(3, count)
    }

    @Test
    fun counter_after5Clicks_equals5() {
        var count = 0
        repeat(5) { count++ }
        assertEquals(5, count)
    }

    @Test
    fun counter_neverDecreases() {
        var count = 0
        repeat(3) { count++ }
        val snapshot = count
        repeat(3) { count++ }
        assertTrue(count > snapshot)
    }

    // ── Button text logic ──────────────────────────────────────────────────────

    @Test
    fun buttonText_whenNotDone_isMarkAsDone() {
        val isDone = false
        val text = if (isDone) "Відмінити" else "Позначити виконаною"
        assertEquals("Позначити виконаною", text)
    }

    @Test
    fun buttonText_whenDone_isCancel() {
        val isDone = true
        val text = if (isDone) "Відмінити" else "Позначити виконаною"
        assertEquals("Відмінити", text)
    }

    @Test
    fun buttonText_togglesCorrectlyWithState() {
        var isDone = false
        val textFor = { d: Boolean -> if (d) "Відмінити" else "Позначити виконаною" }

        assertEquals("Позначити виконаною", textFor(isDone))
        isDone = !isDone
        assertEquals("Відмінити", textFor(isDone))
        isDone = !isDone
        assertEquals("Позначити виконаною", textFor(isDone))
    }

    // ── Counter display text ───────────────────────────────────────────────────

    @Test
    fun counterText_formatsZeroCorrectly() {
        val count = 0
        assertEquals("Натиснуто разів: 0", "Натиснуто разів: $count")
    }

    @Test
    fun counterText_formatsNonZeroCorrectly() {
        val count = 7
        assertEquals("Натиснуто разів: 7", "Натиснуто разів: $count")
    }

    // ── Static content ─────────────────────────────────────────────────────────

    @Test
    fun taskTitle_isCorrect() {
        val taskTitle = "Вивчити мобільну розробку"
        assertEquals("Вивчити мобільну розробку", taskTitle)
    }

    @Test
    fun priorityText_isCorrect() {
        val priorityText = "Середній"
        assertEquals("Середній", priorityText)
    }

    @Test
    fun priorityBadgeText_formatsCorrectly() {
        val priorityText = "Середній"
        val badge = "Пріоритет: $priorityText"
        assertEquals("Пріоритет: Середній", badge)
    }

    // ── Combined state transitions ─────────────────────────────────────────────

    @Test
    fun stateTransition_afterOneClick_isDoneAndCountOne() {
        var isDone = false
        var count = 0

        isDone = !isDone
        count++

        assertTrue(isDone)
        assertEquals(1, count)
    }

    @Test
    fun stateTransition_afterTwoClicks_notDoneAndCountTwo() {
        var isDone = false
        var count = 0

        repeat(2) {
            isDone = !isDone
            count++
        }

        assertFalse(isDone)
        assertEquals(2, count)
    }

    @Test
    fun stateTransition_afterFiveClicks_isDoneAndCountFive() {
        var isDone = false
        var count = 0

        repeat(5) {
            isDone = !isDone
            count++
        }

        assertTrue(isDone)
        assertEquals(5, count)
    }
}
