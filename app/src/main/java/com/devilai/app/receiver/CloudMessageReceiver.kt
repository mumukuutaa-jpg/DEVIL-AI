package com.devilai.app.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

/**
 * CloudMessageReceiver: independent remote job result from the CLOUD module.
 * Receives push signals from the companion worker node without waking the main app process.
 * CLOUD module owns the wire protocol and state sync; this receiver is the notification boundary.
 */
class CloudMessageReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val tag = intent.getStringExtra("tag") ?: return
        val payload = intent.getStringExtra("payload") ?: ""
        Log.d("DEVIL-AI/Cloud", "Received: tag=$tag payload=$payload")
        // CLOUD module processes the payload and updates task state; UI is notified via WorkManager LiveData.
    }
}
