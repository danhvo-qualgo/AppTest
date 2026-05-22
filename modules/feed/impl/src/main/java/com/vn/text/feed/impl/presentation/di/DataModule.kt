package com.vn.text.feed.impl.presentation.di

import android.content.Context
import androidx.room.Room
import com.vn.text.feed.impl.data.local.dao.UserDao
import com.vn.text.feed.impl.data.local.db.UserDatabase
import com.vn.text.feed.impl.data.remote.service.GitHubApiService
import com.vn.text.feed.impl.data.repository.UserRepositoryImpl
import com.vn.text.feed.impl.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal class DataModule {

    @Provides
    @Singleton
    fun provideUserDatabase(@ApplicationContext context: Context): UserDatabase =
        Room.databaseBuilder(context, UserDatabase::class.java, "user_db")
            .fallbackToDestructiveMigration(false)
            .build()

    @Provides
    @Singleton
    fun provideUserDao(db: UserDatabase): UserDao = db.userDao()

    @Provides
    @Singleton
    fun provideGitHubApiService(retrofit: Retrofit): GitHubApiService =
        retrofit.create(GitHubApiService::class.java)

    @Provides
    @Singleton
    fun provideUserRepository(impl: UserRepositoryImpl): UserRepository = impl
}