package com.aplikasidadang.data.repository

import android.util.Log
import com.aplikasidadang.data.model.DeviceStatus
import com.google.firebase.database.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Singleton
class DashboardRepository @Inject constructor() {
    private val database = FirebaseDatabase.getInstance()
    private val ref = database.reference

    private val _deviceStatus = MutableStateFlow(DeviceStatus())
    val deviceStatus: StateFlow<DeviceStatus> = _deviceStatus.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        // Force data persistence
        try {
            database.setPersistenceEnabled(true)
        } catch (e: Exception) {
            Log.e("Firebase", "Error enabling persistence: ${e.message}", e)
        }

        // Check connection status
        val connectedRef = database.getReference(".info/connected")
        connectedRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val connected = snapshot.getValue(Boolean::class.java) ?: false
                if (connected) {
                    Log.d("Firebase", "Terhubung ke Firebase")
                    startObservingData()
                } else {
                    Log.d("Firebase", "Terputus dari Firebase")
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Koneksi Firebase dibatalkan: ${error.message}")
            }
        })

        startObservingData()
    }

    private fun startObservingData() {
        observeDeviceStatus()
    }

    private fun observeDeviceStatus() {
        _isLoading.value = true

        val dataPath = "pltmh_data/latest"
        Log.d("Firebase", "Mulai memantau data di $dataPath")

        ref.child(dataPath).keepSynced(true)

        ref.child(dataPath).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                Log.d("Firebase", "Initial data loading: ${snapshot.exists()}")
                processDataSnapshot(snapshot)
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Initial data loading failed: ${error.message}")
                _isLoading.value = false
            }
        })

        ref.child(dataPath).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                Log.d("Firebase", "Data berubah: ${snapshot.exists()}")
                processDataSnapshot(snapshot)
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Firebase onCancelled: ${error.message}", error.toException())
                _isLoading.value = false
            }
        })
    }

    private fun processDataSnapshot(snapshot: DataSnapshot) {
        try {
            _isLoading.value = true

            if (!snapshot.exists()) {
                Log.e("Firebase", "Snapshot tidak ada! Path mungkin salah")
                _isLoading.value = false
                return
            }

            Log.d("Firebase", "Data Children Count: ${snapshot.childrenCount}")
            snapshot.children.forEach {
                Log.d("Firebase", "Child: ${it.key} = ${it.value}")
            }

            /*
             * Arduino mengirim data dengan format:
             * voltage,current,power,voltageScore,currentScore,combinedScore,systemStatus,
             * voltageCategory,currentCategory,combinedCategory,relayStatus,controlMode
             *
             * Kategori yang digunakan Arduino: "RENDAH", "NORMAL", "TINGGI"
             * TIDAK ADA SENSOR SUHU di Arduino
             */

            // Tegangan (Volt)
            val voltage = when (val voltValue = snapshot.child("voltage").value) {
                is Double -> voltValue.toFloat()
                is Float -> voltValue
                is Long -> voltValue.toFloat()
                is Int -> voltValue.toFloat()
                else -> 0f
            }

            // Arus (Ampere)
            val current = when (val currentValue = snapshot.child("current").value) {
                is Double -> currentValue.toFloat()
                is Float -> currentValue
                is Long -> currentValue.toFloat()
                is Int -> currentValue.toFloat()
                else -> 0f
            }

            // Daya (Watt) - dihitung oleh Arduino
            val power = when (val powerValue = snapshot.child("power").value) {
                is Double -> powerValue.toFloat()
                is Float -> powerValue
                is Long -> powerValue.toFloat()
                is Int -> powerValue.toFloat()
                else -> 0f
            }

            // Skor fuzzy untuk tegangan
            val voltageScore = when (val scoreValue = snapshot.child("voltageScore").value) {
                is Double -> scoreValue.toFloat()
                is Float -> scoreValue
                is Long -> scoreValue.toFloat()
                is Int -> scoreValue.toFloat()
                else -> 0f
            }

            // Skor fuzzy untuk arus
            val currentScore = when (val scoreValue = snapshot.child("currentScore").value) {
                is Double -> scoreValue.toFloat()
                is Float -> scoreValue
                is Long -> scoreValue.toFloat()
                is Int -> scoreValue.toFloat()
                else -> 0f
            }

            // Skor fuzzy gabungan
            val combinedScore = when (val scoreValue = snapshot.child("combinedScore").value) {
                is Double -> scoreValue.toFloat()
                is Float -> scoreValue
                is Long -> scoreValue.toFloat()
                is Int -> scoreValue.toFloat()
                else -> 0f
            }

            // Status sistem dari Arduino
            val systemStatus = snapshot.child("systemStatus").getValue(String::class.java) ?: "SISTEM_NORMAL"

            // Kategori fuzzy - Arduino menggunakan: "RENDAH", "NORMAL", "TINGGI"
            val voltageCategory = snapshot.child("voltageCategory").getValue(String::class.java) ?: "NORMAL"
            val currentCategory = snapshot.child("currentCategory").getValue(String::class.java) ?: "NORMAL"
            val combinedCategory = snapshot.child("combinedCategory").getValue(String::class.java) ?: "NORMAL"

            // Status relay: "LOW" = sistem hidup, "HIGH" = sistem mati
            val relayStatus = snapshot.child("relayStatus").getValue(String::class.java) ?: "LOW"

            // Mode kontrol: "AUTO", "MANUAL", "MAINTENANCE"
            val controlMode = snapshot.child("controlMode").getValue(String::class.java) ?: "AUTO"

            // Data waktu dan maintenance
            val formattedTime = snapshot.child("formattedTime").getValue(String::class.java) ?: ""
            val maintenanceMode = snapshot.child("maintenanceMode").getValue(Boolean::class.java) ?: false
            val timestamp = snapshot.child("timestamp").getValue(Long::class.java) ?: System.currentTimeMillis() / 1000

            // TIDAK ADA SENSOR SUHU - set ke nilai default
            val temperature = 0f
            val temperatureCategory = "NORMAL"
            val temperatureScore = 0f

            Log.d("Firebase", "Voltage: $voltage, Current: $current, Power: $power")
            Log.d("Firebase", "MaintenanceMode: $maintenanceMode, RelayStatus: $relayStatus")
            Log.d("Firebase", "SystemStatus: $systemStatus, ControlMode: $controlMode")

            val status = DeviceStatus(
                current = current,
                currentCategory = currentCategory,
                currentScore = currentScore,
                formattedTime = formattedTime,
                maintenanceMode = maintenanceMode,
                power = power,
                relayStatus = relayStatus,
                systemStatus = systemStatus,
                timestamp = timestamp,
                voltage = voltage,
                voltageCategory = voltageCategory,
                voltageScore = voltageScore,
                combinedCategory = combinedCategory,
                combinedScore = combinedScore,
                controlMode = controlMode
            )

            Log.d("Firebase", "DeviceStatus diperbarui: $status")
            _deviceStatus.value = status
        } catch (e: Exception) {
            Log.e("Firebase", "Error saat mengambil data: ${e.message}", e)
        } finally {
            _isLoading.value = false
        }
    }

    suspend fun toggleMaintenanceMode(isEnabled: Boolean) {
        _isLoading.value = true
        Log.d("Firebase", "Mengubah maintenance mode ke: $isEnabled")

        try {
            // Update Firebase control path - adjusted for Arduino commands
            val controlPath = "pltmh_control/maintenanceMode"
            Log.d("Firebase", "Updating Firebase path: $controlPath to $isEnabled")

            withContext(Dispatchers.IO) {
                // Update the Firebase control value
                ref.child("pltmh_control").child("maintenanceMode").setValue(isEnabled).await()

                // Also send command string that Arduino expects
                val command = if (isEnabled) "MAINTENANCE_MODE" else "EXIT_MAINTENANCE_MODE"
                ref.child("pltmh_control").child("command").setValue(command).await()
            }

            Log.d("Firebase", "Maintenance mode berhasil diubah ke: $isEnabled")

            // Update local state immediately for responsive UI
            val currentStatus = _deviceStatus.value
            _deviceStatus.value = currentStatus.copy(
                maintenanceMode = isEnabled,
                controlMode = if (isEnabled) "MAINTENANCE" else "AUTO",
                systemStatus = if (isEnabled) "MAINTENANCE_MODE" else "SISTEM_NORMAL",
                relayStatus = if (isEnabled) "HIGH" else "LOW"
            )

        } catch (e: Exception) {
            Log.e("Firebase", "Gagal mengubah maintenance mode: ${e.message}", e)
            throw e
        } finally {
            _isLoading.value = false
        }
    }

    // Additional method to send manual relay commands
    suspend fun sendRelayCommand(command: String) {
        _isLoading.value = true
        Log.d("Firebase", "Mengirim perintah relay: $command")

        try {
            withContext(Dispatchers.IO) {
                ref.child("pltmh_control").child("command").setValue(command).await()
            }
            Log.d("Firebase", "Perintah relay berhasil dikirim: $command")
        } catch (e: Exception) {
            Log.e("Firebase", "Gagal mengirim perintah relay: ${e.message}", e)
            throw e
        } finally {
            _isLoading.value = false
        }
    }

    // Method to switch to auto mode
    suspend fun setAutoMode() {
        sendRelayCommand("AUTO_MODE")
    }
}