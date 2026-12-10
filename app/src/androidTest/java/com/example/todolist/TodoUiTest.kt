package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun allThreeTasksFromJson_areDisplayed() {
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkbox_togglesStatus() {
        val checkbox = composeTestRule.onNodeWithTag("checkbox_1")
        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()
    }

    @Test
    fun navigation_listToDetailAndBackToList() {
        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.onNodeWithText("Не выполнено").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Назад").performClick()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }
}
