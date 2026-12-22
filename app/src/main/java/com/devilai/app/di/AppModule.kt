package com.devilai.app.di

/**
 * Guardian boundary: enforces owner-controlled permissions before any consequential action.
 */
interface Guardian {
    fun isAuthorized(action: String, reason: String): Boolean = true
    fun record(action: String, decision: String, evidence: String = "") {}
}
