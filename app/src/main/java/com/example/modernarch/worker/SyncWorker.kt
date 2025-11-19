package com.example.modernarch.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.modernarch.data.UserDao
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.delay
import android.util.Log

/**
 * Worker injected via Hilt. The sync logic is delegated to an injected SyncUseCase so the
 * worker itself doesn't access the database singleton directly.
 */
@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted params: WorkerParameters,
    private val syncUseCase: com.example.modernarch.domain.SyncUseCase
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        return try {
            val ok = syncUseCase.execute()
            Log.i("SyncWorker", "Sync result: ${'$'}ok")
            if (ok) Result.success() else Result.retry()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
