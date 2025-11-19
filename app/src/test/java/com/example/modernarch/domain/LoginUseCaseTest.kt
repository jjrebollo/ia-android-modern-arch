package com.example.modernarch.domain

import com.example.modernarch.data.UserRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class LoginUseCaseTest {

    @Test
    fun `execute saves user and returns true for non-empty credentials`() = runTest {
        val fakeRepo = object : UserRepository {
            var saved: String? = null
            override suspend fun saveUser(username: String) {
                saved = username
            }

            override suspend fun getLastUser() = null
        }

        val useCase = LoginUseCase(fakeRepo)

        val result = useCase.execute("alice", "password")

        assertTrue(result)
        assertEquals("alice", fakeRepo.saved)
    }

    @Test
    fun `execute returns false for blank username or password`() = runTest {
        val fakeRepo = object : UserRepository {
            override suspend fun saveUser(username: String) {}
            override suspend fun getLastUser() = null
        }

        val useCase = LoginUseCase(fakeRepo)

        assertFalse(useCase.execute("", "pass"))
        assertFalse(useCase.execute("user", ""))
        assertFalse(useCase.execute("", ""))
    }
}
