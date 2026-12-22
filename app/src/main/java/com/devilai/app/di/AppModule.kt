package com.devilai.app.di

import com.devilai.app.config.ConfigStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * AppModule: provides the ConfigStore for the DI system.
 * This module is required for Kapt annotation processing to find the ConfigStore.
 * Secrets (API keys, tokens) are never stored here - they are loaded at runtime from Android Keystore / GitHub Secrets.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideConfigStore(): ConfigStore = ConfigStore()
}