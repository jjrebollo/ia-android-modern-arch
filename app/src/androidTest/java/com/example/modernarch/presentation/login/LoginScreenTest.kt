package com.example.modernarch.presentation.login

import com.example.modernarch.MainActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.activity.compose.setContent
import com.example.modernarch.presentation.login.LoginViewModel
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.modernarch.data.UserRepository
import com.example.modernarch.domain.LoginUseCase
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

@RunWith(AndroidJUnit4::class)
class LoginScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun signIn_showsOnLoginSuccessCallback() {
        // fake repository: no-op save
        val fakeRepo = object : UserRepository {
            override suspend fun saveUser(username: String) {}
            override suspend fun getLastUser() = null
        }

        // create real use case but with fake repo (will delay briefly)
        val loginUseCase = LoginUseCase(fakeRepo)
        val viewModel = LoginViewModel(loginUseCase)

        val latch = CountDownLatch(1)
        var loggedInUser: String? = null

        composeRule.activityRule.scenario.onActivity { activity ->
            activity.setContent {
                LoginScreen(onLoginSuccess = { username ->
                    loggedInUser = username
                    latch.countDown()
                }, viewModel = viewModel)
            }
        }

        // enter credentials and click
        composeRule.onNodeWithText("Username").performTextInput("testuser")
        composeRule.onNodeWithText("Password").performTextInput("password")
        composeRule.onNodeWithText("Sign in").performClick()

        // wait for the callback (LoginUseCase includes a small delay)
        val completed = latch.await(2, TimeUnit.SECONDS)
        assertTrue("Expected onLoginSuccess to be called", completed)
        assertTrue(loggedInUser == "testuser")
    }
}
