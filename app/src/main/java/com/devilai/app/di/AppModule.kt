package com.devilai.app.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module wiring the validated runtime configuration.
 * Secrets (API keys, tokens, keystores) are never provided here: they are read at runtime
 * from Android Keystore / local user configuration via the Guardian module, never committed.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideConfigStore(): ConfigStore = ConfigStore()
}

// --- Guardian: permission and credentials boundary (kept separate from provider wiring) ---

/** Guardian boundary: enforces owner-controlled permissions before any consequential action. */
interface Guardian {
    /** Returns true when the given action scope is authorized under current config. */
    fun isAuthorized(action: String, reason: String): Boolean
    /** Records a reversible decision for the audit trail. */
    fun record(action: String, decision: String, evidence: String = "")
}
