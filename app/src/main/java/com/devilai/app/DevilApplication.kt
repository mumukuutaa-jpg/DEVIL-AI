package com.devilai.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * DEVIL AI application root.
 * Lifecycle: constructs Hilt graph, loads validated configuration (configured spending
 * limit, timezone, autonomy mode), and guards against cold-start unsupported states.
 */
@HiltAndroidApp
class DevilApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // App-level init is deferred to explicit, verifiable init points (Guardian/Config)
        // rather than hidden background work at startup. See ConfigModule.
    }
}
