package com.aplikasidadang.data.model

data class DeviceStatus(
    val current: Float = 0f,  // Arus dalam Ampere (dari Arduino)
    val currentCategory: String = "NORMAL",  // RENDAH, NORMAL, TINGGI
    val currentScore: Float = 0f,  // Skor fuzzy arus
    val formattedTime: String = "",  // Waktu dari sistem
    val maintenanceMode: Boolean = false,  // Mode maintenance
    val power: Float = 0f,  // Daya dalam Watt (dihitung Arduino)
    val relayStatus: String = "LOW",  // LOW = sistem hidup, HIGH = sistem mati
    val systemStatus: String = "SISTEM_NORMAL",  // Status dari Arduino
    val timestamp: Long = System.currentTimeMillis() / 1000,
    val voltage: Float = 0f,  // Tegangan dalam Volt
    val voltageCategory: String = "NORMAL",  // RENDAH, NORMAL, TINGGI
    val voltageScore: Float = 0f,  // Skor fuzzy tegangan
    val combinedCategory: String = "NORMAL",  // RENDAH, NORMAL, TINGGI (gabungan)
    val combinedScore: Float = 0f,  // Skor fuzzy gabungan
    val controlMode: String = "AUTO"  // AUTO, MANUAL, MAINTENANCE
)