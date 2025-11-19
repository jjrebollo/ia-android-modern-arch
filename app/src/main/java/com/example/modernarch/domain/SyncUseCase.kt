package com.example.modernarch.domain

import com.example.modernarch.data.UserDao
import kotlinx.coroutines.delay

/**
 * Extracted sync logic so it can be unit-tested outside of WorkManager/Hilt.
 */
class SyncUseCase(private val userDao: UserDao) {
    /**
     * Perform a small sync operation. Returns true on success.
     */
    suspend fun execute(): Boolean {
        val last = userDao.getLastUser()
        // simulate network sync
        delay(500)
        return true
    }
}
