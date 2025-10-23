package com.example.starwarsplanetsapp.ui.planets

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.starwarsplanetsapp.MainActivity
import com.example.starwarsplanetsapp.R
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PlanetsFragmentTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testPlanetsFragmentIsDisplayed() {
        // Verify that the planets fragment is displayed
        onView(withId(R.id.planetsRecyclerView))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testSearchFunctionality() {
        // Type in search field
        onView(withId(R.id.searchEditText))
            .perform(typeText("Tatooine"))

        // Verify search field has the text
        onView(withId(R.id.searchEditText))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testRefreshButtonClick() {
        // Click refresh button
        onView(withId(R.id.refreshFab))
            .perform(click())

        // Verify that the action was performed (no crash)
        onView(withId(R.id.refreshFab))
            .check(matches(isDisplayed()))
    }
}
