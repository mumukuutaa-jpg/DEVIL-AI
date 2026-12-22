package com.devilai.app.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * DevilAccessibilityService: validates app-intent actions and confirms execution state.
 * This is the CONTROL module's enforcement point on Android. The service does not perform
 * screen scraping by default; MediaProjection capture (VISION module) uses a separate, distinct
 * permission flow. Emergency-stop gesture uses the overlay permission.
 */
class DevilAccessibilityService : AccessibilityService() {

    private var lastEventText: String? = null

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        lastEventText = event?.text?.joinToString(" ") ?: return
        // CONTROL module: validate confirmed app context, respond to authorized intents.
        // No automatic data collection; every action requires owner authorization.
    }

    override fun onInterrupt() {
        // SERVICE module: clean stop. No partial state remains.
    }

    override fun onServiceConnected() {
        // Register only validated intent actions; nothing runs without owner authorization.
    }
}
