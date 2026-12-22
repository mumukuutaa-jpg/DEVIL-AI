package com.devilai.app.config

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Guardian module: permission gate and credentials boundary.
 * Zero secrets are stored in this class. Runtime credential loading is delegated to
 * Android Keystore + GitHub Secrets at build time, never committed.
 */
@Module
@InstallIn(SingletonComponent::class)
object GuardianModule {

    @Provides
    @Singleton
    fun provideGuardian(@ApplicationContext context: Context): Guardian = GuardianImpl(context)

    private val appContext: Context? = null

    companion object {
        @JvmStatic
        internal val APP_CONTEXT: Context by lazy { appContext }
    }
}

private class GuardianImpl(private val context: Context) : Guardian

class Guardian private constructor(context: Context)
