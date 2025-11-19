package com.example.modernarch.domain

import com.example.modernarch.data.UserRepository
import kotlinx.coroutines.delay
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    // Mock success: any non-empty username and password succeed after a short delay
    suspend fun execute(username: String, password: String): Boolean {
        delay(600) // simulate network
        val success = username.isNotBlank() && password.isNotBlank()
        if (success) {
            // persist last logged user
            userRepository.saveUser(username)
        }
        return success
    }
}
