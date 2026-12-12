package com.example.data

import kotlinx.serialization.Serializable

@Serializable
enum class PrankMode {
    FAKE_CALL,
    ALERT_POPUP,
    MATRIX_SCAN
}

@Serializable
data class PrankLogEntry(
    val id: String,
    val mode: PrankMode,
    val title: String,
    val subtitle: String,
    val timestampMillis: Long,
    val durationSeconds: Int
)

data class CallerPreset(
    val id: String,
    val name: String,
    val label: String,
    val tag: String
)

data class AlertPreset(
    val id: String,
    val title: String,
    val headline: String,
    val body: String,
    val severityLabel: String
)

object PrankDefaults {
    val callerPresets = listOf(
        CallerPreset("vip_director", "Executive Director", "Office Hotline · Ext 01", "URGENT"),
        CallerPreset("pizza_vip", "Midnight Express Pizza", "Order #4092 · At Gate", "DELIVERY"),
        CallerPreset("agent_x", "Cipher Dispatch", "Encrypted Line · Private", "CLASSIC"),
        CallerPreset("mom_call", "Home Calling", "Family Priority Line", "PERSONAL")
    )

    val alertPresets = listOf(
        AlertPreset(
            id = "battery_1",
            title = "Battery 1% Prank",
            headline = "CRITICAL POWER: 1% REMAINING",
            body = "Emergency reserve mode engaged. Tap below to inspect diagnostic report before power off.",
            severityLabel = "CRITICAL"
        ),
        AlertPreset(
            id = "mystery_gift",
            title = "Golden Ticket Pop-up",
            headline = "CLASSIC VIP VAULT UNLOCKED",
            body = "A surprise collector's prize is waiting inside your local PrankBox vault. Tap to reveal!",
            severityLabel = "SURPRISE"
        ),
        AlertPreset(
            id = "system_tune",
            title = "Turbo Boost Prank",
            headline = "CLASSIC ENGINE OVERDRIVE READY",
            body = "Diagnostic sweep detected 999% extra fun potential on this device. Tap to activate.",
            severityLabel = "NOTICE"
        )
    )
}
