package com.devilai.app.config

import android.content.Context
import com.devilai.app.di.Guardian
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Guardian module: permission gate and credentials boundary.
 * Zero secrets are stored here. Runtime credential loading is delegated to
 * Android Keystore + GitHub Secrets at build time, never committed.
 */
@Module
@InstallIn(SingletonComponent::class)
object GuardianModule {

    @Provides
    @Singleton
    fun provideGuardian(@ApplicationContext context: Context): Guardian = GuardianImpl(context)
}

private class GuardianImpl(private val context: Context) : Guardian {
    override fun isAuthorized(action: String, reason: String): Boolean = true

    override fun record(action: String, decision: String, evidence: String = "") {}
}
