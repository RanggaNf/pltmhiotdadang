package com.aplikasidadang.ui.viewmodel

import android.util.Log
import com.aplikasidadang.data.model.DeviceStatus
import com.aplikasidadang.data.repository.DashboardRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: DashboardRepository
) : ViewModel() {

    val deviceStatus: StateFlow<DeviceStatus> = repository.deviceStatus
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DeviceStatus()
        )

    val isLoading: StateFlow<Boolean> = repository.isLoading
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = true
        )

    private val _errorState = MutableStateFlow<String?>(null)
    val errorState: StateFlow<String?> = _errorState.asStateFlow()

    val currentDate: String
        get() = SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID")).format(Date())

    fun toggleMaintenanceMode(isEnabled: Boolean) {
        viewModelScope.launch {
            try {
                repository.toggleMaintenanceMode(isEnabled)
                _errorState.value = null
            } catch (e: Exception) {
                Log.e("ViewModel", "Error saat toggle maintenance mode: ${e.message}", e)
                _errorState.value = "Gagal mengubah mode: ${e.message}"
            }
        }
    }

    // New methods for Arduino-compatible controls
    fun sendRelayOn() {
        viewModelScope.launch {
            try {
                repository.sendRelayCommand("RELAY_ON")
                _errorState.value = null
            } catch (e: Exception) {
                Log.e("ViewModel", "Error saat menghidupkan relay: ${e.message}", e)
                _errorState.value = "Gagal menghidupkan relay: ${e.message}"
            }
        }
    }

    fun sendRelayOff() {
        viewModelScope.launch {
            try {
                repository.sendRelayCommand("RELAY_OFF")
                _errorState.value = null
            } catch (e: Exception) {
                Log.e("ViewModel", "Error saat mematikan relay: ${e.message}", e)
                _errorState.value = "Gagal mematikan relay: ${e.message}"
            }
        }
    }

    fun setAutoMode() {
        viewModelScope.launch {
            try {
                repository.setAutoMode()
                _errorState.value = null
            } catch (e: Exception) {
                Log.e("ViewModel", "Error saat mengatur auto mode: ${e.message}", e)
                _errorState.value = "Gagal mengatur auto mode: ${e.message}"
            }
        }
    }

    // Helper function untuk mendapatkan warna berdasarkan kategori Arduino
    fun getCategoryColor(category: String): Pair<Float, Float> {
        return when(category) {
            "NORMAL" -> 0.3f to 1.0f      // Hijau - kondisi normal/aman
            "RENDAH" -> 0.2f to 1.0f      // Biru - tegangan/arus rendah (masih aman)
            "TINGGI" -> 0.6f to 0.9f      // Merah - tegangan/arus tinggi (berbahaya)
            "MAINTENANCE" -> 0.4f to 0.8f // Oranye - mode maintenance
            else -> 0.5f to 0.6f          // Default
        }
    }

    // Helper function to get system status display text (disesuaikan dengan Arduino)
    fun getSystemStatusDisplayText(status: String): String {
        return when(status) {
            "SISTEM_NORMAL" -> "Sistem Normal"
            "SISTEM_MATI" -> "Sistem Mati"
            "MAINTENANCE_MODE" -> "Mode Pemeliharaan"
            "MANUAL_ON" -> "Manual - Hidup"
            "MANUAL_OFF" -> "Manual - Mati"
            "TEGANGAN_KRITIS" -> "Tegangan Kritis!"
            "ARUS_KRITIS" -> "Arus Kritis!"
            "SKOR_FUZZY_TINGGI" -> "Bahaya - Skor Tinggi"
            else -> status.replace("_", " ")
        }
    }

    // Helper function to determine if system is in critical state (berdasarkan status Arduino)
    fun isSystemInCriticalState(status: String): Boolean {
        return status in listOf(
            "TEGANGAN_KRITIS",
            "ARUS_KRITIS",
            "SKOR_FUZZY_TINGGI",
            "SISTEM_MATI"
        )
    }

    // Helper function untuk menentukan apakah kategori berbahaya
    fun isCategoryDangerous(category: String): Boolean {
        return category == "TINGGI"
    }

    // Helper function untuk mendapatkan warna berdasarkan kategori Arduino
    fun getCategoryDisplayColor(category: String,
                                successColor: androidx.compose.ui.graphics.Color,
                                warningColor: androidx.compose.ui.graphics.Color,
                                dangerColor: androidx.compose.ui.graphics.Color,
                                primaryColor: androidx.compose.ui.graphics.Color): androidx.compose.ui.graphics.Color {
        return when(category) {
            "NORMAL" -> successColor    // Hijau untuk kondisi normal
            "RENDAH" -> primaryColor    // Biru untuk kondisi rendah (aman)
            "TINGGI" -> dangerColor     // Merah untuk kondisi tinggi (berbahaya)
            else -> warningColor        // Kuning untuk kondisi lainnya
        }
    }

    // Helper function to format sensor values
    fun formatSensorValue(value: Float, unit: String, decimalPlaces: Int = 2): String {
        return "%.${decimalPlaces}f %s".format(value, unit)
    }

    fun clearError() {
        _errorState.value = null
    }
}