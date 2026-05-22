package com.vn.text.feed.impl.presentation.di

import com.vn.text.feed.api.FeedProvider
import com.vn.text.feed.impl.presentation.FeedProviderImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal class AppModule {
    @Provides
    fun provideFeedProvider(impl: FeedProviderImpl): FeedProvider = impl
}