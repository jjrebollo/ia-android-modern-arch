package com.example.modernarch.domain

import com.example.modernarch.data.UserEntity
import com.example.modernarch.data.UserDao
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SyncUseCaseTest {
    private class FakeUserDao : UserDao {
        override suspend fun insert(user: UserEntity): Long {
            // pretend we inserted
            return 1L
        }

        override suspend fun getLastUser(): UserEntity? = UserEntity(id = 1, username = "test")
    }

    @Test
    fun execute_returnsTrue() = runTest {
        val dao = FakeUserDao()
        val useCase = SyncUseCase(dao)
        val result = useCase.execute()
        assertTrue(result)
    }
}
