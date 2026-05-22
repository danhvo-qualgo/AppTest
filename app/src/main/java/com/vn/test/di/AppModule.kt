package com.vn.test.di

import android.content.Context
import android.content.pm.ApplicationInfo
import com.vn.network.config.NetworkConfig
import com.vn.network.interceptor.TokenProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun provideNetworkConfig(@ApplicationContext context: Context): NetworkConfig =
        object : NetworkConfig {
            override val baseUrl: String = "https://api.github.com/"
            override val isDebug: Boolean =
                context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0
        }

    @Provides
    @Singleton
    fun provideTokenProvider(): TokenProvider = object : TokenProvider {
        override fun getToken(): String? = null
    }
}
