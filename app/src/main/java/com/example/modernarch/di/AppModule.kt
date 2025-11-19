package com.example.modernarch.di

import android.content.Context
import androidx.room.Room
import com.example.modernarch.data.AppDatabase
import com.example.modernarch.data.UserDao
import com.example.modernarch.data.UserRepository
import com.example.modernarch.data.UserRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "modernarch_db"
        ).build()

    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()

    @Provides
    @Singleton
    fun provideUserRepository(dao: UserDao): UserRepository = UserRepositoryImpl(dao)

    @Provides
    fun provideSyncUseCase(dao: UserDao): com.example.modernarch.domain.SyncUseCase =
        com.example.modernarch.domain.SyncUseCase(dao)
}
