package com.aplikasidadang.ui.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.aplikasidadang.data.model.DeviceStatus
import com.aplikasidadang.ui.viewmodel.DashboardViewModel

@Composable
fun DashboardScreen(
    navController: NavHostController,
    isDarkMode: Boolean,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val deviceStatus by viewModel.deviceStatus.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorState by viewModel.errorState.collectAsState()

    // Color scheme based on theme
    val backgroundColor = if (isDarkMode) Color(0xFF121212) else Color(0xFFFAFAFA)
    val surfaceColor = if (isDarkMode) Color(0xFF1E1E1E) else Color.White
    val primaryColor = Color(0xFF2196F3)
    val successColor = Color(0xFF4CAF50)
    val warningColor = Color(0xFFFF9800)
    val dangerColor = Color(0xFFF44336)
    val textPrimaryColor = if (isDarkMode) Color.White else Color(0xFF212121)
    val textSecondaryColor = if (isDarkMode) Color(0xFFB0B0B0) else Color(0xFF757575)

    // Show error snackbar
    errorState?.let { error ->
        LaunchedEffect(error) {
            // You can show snackbar here if needed
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Section
            item {
                HeaderSection(
                    currentDate = viewModel.currentDate,
                    textPrimaryColor = textPrimaryColor,
                    textSecondaryColor = textSecondaryColor
                )
            }

            // System Status Card
            item {
                SystemStatusCard(
                    deviceStatus = deviceStatus,
                    viewModel = viewModel,
                    surfaceColor = surfaceColor,
                    textPrimaryColor = textPrimaryColor,
                    textSecondaryColor = textSecondaryColor,
                    successColor = successColor,
                    warningColor = warningColor,
                    dangerColor = dangerColor,
                    primaryColor = primaryColor
                )
            }

            // Sensor Readings Row
            item {
                SensorReadingsRow(
                    deviceStatus = deviceStatus,
                    viewModel = viewModel,
                    surfaceColor = surfaceColor,
                    textPrimaryColor = textPrimaryColor,
                    textSecondaryColor = textSecondaryColor,
                    successColor = successColor,
                    warningColor = warningColor,
                    dangerColor = dangerColor,
                    primaryColor = primaryColor
                )
            }

            // Fuzzy Logic Scores
            item {
                FuzzyScoresCard(
                    deviceStatus = deviceStatus,
                    viewModel = viewModel,
                    surfaceColor = surfaceColor,
                    textPrimaryColor = textPrimaryColor,
                    textSecondaryColor = textSecondaryColor,
                    successColor = successColor,
                    warningColor = warningColor,
                    dangerColor = dangerColor,
                    primaryColor = primaryColor
                )
            }

            // Control Panel
            item {
                ControlPanelCard(
                    deviceStatus = deviceStatus,
                    viewModel = viewModel,
                    surfaceColor = surfaceColor,
                    textPrimaryColor = textPrimaryColor,
                    textSecondaryColor = textSecondaryColor,
                    primaryColor = primaryColor,
                    successColor = successColor,
                    dangerColor = dangerColor
                )
            }

            // Add bottom spacing for navigation bar
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Loading Overlay
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.padding(32.dp),
                    shape = RoundedCornerShape(16.dp),
                    backgroundColor = surfaceColor
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator(color = primaryColor)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Memuat data...",
                            color = textPrimaryColor,
                            style = MaterialTheme.typography.body1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderSection(
    currentDate: String,
    textPrimaryColor: Color,
    textSecondaryColor: Color
) {
    Column {
        Text(
            text = "Monitoring Sistem",
            style = MaterialTheme.typography.h4.copy(
                fontWeight = FontWeight.Bold,
                color = textPrimaryColor
            )
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = currentDate,
            style = MaterialTheme.typography.body2,
            color = textSecondaryColor
        )
    }
}

@Composable
private fun SystemStatusCard(
    deviceStatus: DeviceStatus,
    viewModel: DashboardViewModel,
    surfaceColor: Color,
    textPrimaryColor: Color,
    textSecondaryColor: Color,
    successColor: Color,
    warningColor: Color,
    dangerColor: Color,
    primaryColor: Color
) {
    val statusColor = when {
        viewModel.isSystemInCriticalState(deviceStatus.systemStatus) -> dangerColor
        deviceStatus.maintenanceMode -> warningColor
        else -> successColor
    }

    val animatedColor by animateColorAsState(
        targetValue = statusColor,
        animationSpec = tween(durationMillis = 300)
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        backgroundColor = surfaceColor,
        elevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Status Sistem",
                        style = MaterialTheme.typography.h6.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = textPrimaryColor
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = viewModel.getSystemStatusDisplayText(deviceStatus.systemStatus),
                        style = MaterialTheme.typography.body1,
                        color = animatedColor,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Status Indicator
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(animatedColor.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = when {
                            viewModel.isSystemInCriticalState(deviceStatus.systemStatus) -> Icons.Filled.Warning
                            deviceStatus.maintenanceMode -> Icons.Filled.Build
                            else -> Icons.Filled.CheckCircle
                        },
                        contentDescription = null,
                        tint = animatedColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Additional Status Info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatusInfoItem(
                    label = "Mode Kontrol",
                    value = deviceStatus.controlMode,
                    textPrimaryColor = textPrimaryColor,
                    textSecondaryColor = textSecondaryColor
                )

                StatusInfoItem(
                    label = "Status Relay",
                    value = if (deviceStatus.relayStatus == "LOW") "Hidup" else "Mati",
                    textPrimaryColor = textPrimaryColor,
                    textSecondaryColor = textSecondaryColor
                )
            }

            if (deviceStatus.formattedTime.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Terakhir diperbarui: ${deviceStatus.formattedTime}",
                    style = MaterialTheme.typography.caption,
                    color = textSecondaryColor
                )
            }
        }
    }
}

@Composable
private fun StatusInfoItem(
    label: String,
    value: String,
    textPrimaryColor: Color,
    textSecondaryColor: Color
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.caption,
            color = textSecondaryColor
        )
        Text(
            text = value,
            style = MaterialTheme.typography.body2.copy(
                fontWeight = FontWeight.Medium
            ),
            color = textPrimaryColor
        )
    }
}

@Composable
private fun SensorReadingsRow(
    deviceStatus: DeviceStatus,
    viewModel: DashboardViewModel,
    surfaceColor: Color,
    textPrimaryColor: Color,
    textSecondaryColor: Color,
    successColor: Color,
    warningColor: Color,
    dangerColor: Color,
    primaryColor: Color
) {
    val sensorData = listOf(
        SensorData(
            title = "Tegangan",
            value = viewModel.formatSensorValue(deviceStatus.voltage, "V"),
            category = deviceStatus.voltageCategory,
            icon = Icons.Filled.ElectricBolt
        ),
        SensorData(
            title = "Arus",
            value = viewModel.formatSensorValue(deviceStatus.current, "A"),
            category = deviceStatus.currentCategory,
            icon = Icons.Filled.FlashAuto
        ),
        SensorData(
            title = "Daya",
            value = viewModel.formatSensorValue(deviceStatus.power, "W"),
            category = deviceStatus.combinedCategory,
            icon = Icons.Filled.Power
        )
    )

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 0.dp)
    ) {
        items(sensorData) { sensor ->
            SensorCard(
                sensor = sensor,
                viewModel = viewModel,
                surfaceColor = surfaceColor,
                textPrimaryColor = textPrimaryColor,
                textSecondaryColor = textSecondaryColor,
                successColor = successColor,
                warningColor = warningColor,
                dangerColor = dangerColor,
                primaryColor = primaryColor
            )
        }
    }
}

@Composable
private fun SensorCard(
    sensor: SensorData,
    viewModel: DashboardViewModel,
    surfaceColor: Color,
    textPrimaryColor: Color,
    textSecondaryColor: Color,
    successColor: Color,
    warningColor: Color,
    dangerColor: Color,
    primaryColor: Color
) {
    val categoryColor = viewModel.getCategoryDisplayColor(
        sensor.category,
        successColor,
        warningColor,
        dangerColor,
        primaryColor
    )

    Card(
        modifier = Modifier
            .width(120.dp)
            .height(100.dp),
        shape = RoundedCornerShape(12.dp),
        backgroundColor = surfaceColor,
        elevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = sensor.icon,
                    contentDescription = null,
                    tint = categoryColor,
                    modifier = Modifier.size(20.dp)
                )

                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(categoryColor)
                )
            }

            Column {
                Text(
                    text = sensor.value,
                    style = MaterialTheme.typography.body1.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = textPrimaryColor
                )
                Text(
                    text = sensor.title,
                    style = MaterialTheme.typography.caption,
                    color = textSecondaryColor
                )
            }
        }
    }
}

@Composable
private fun FuzzyScoresCard(
    deviceStatus: DeviceStatus,
    viewModel: DashboardViewModel,
    surfaceColor: Color,
    textPrimaryColor: Color,
    textSecondaryColor: Color,
    successColor: Color,
    warningColor: Color,
    dangerColor: Color,
    primaryColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        backgroundColor = surfaceColor,
        elevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Analisis Fuzzy Logic",
                style = MaterialTheme.typography.h6.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = textPrimaryColor
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            FuzzyScoreItem(
                label = "Skor Tegangan",
                score = deviceStatus.voltageScore,
                category = deviceStatus.voltageCategory,
                textPrimaryColor = textPrimaryColor,
                textSecondaryColor = textSecondaryColor,
                primaryColor = primaryColor
            )

            Spacer(modifier = Modifier.height(12.dp))

            FuzzyScoreItem(
                label = "Skor Arus",
                score = deviceStatus.currentScore,
                category = deviceStatus.currentCategory,
                textPrimaryColor = textPrimaryColor,
                textSecondaryColor = textSecondaryColor,
                primaryColor = primaryColor
            )

            Spacer(modifier = Modifier.height(12.dp))

            FuzzyScoreItem(
                label = "Skor Gabungan",
                score = deviceStatus.combinedScore,
                category = deviceStatus.combinedCategory,
                textPrimaryColor = textPrimaryColor,
                textSecondaryColor = textSecondaryColor,
                primaryColor = primaryColor,
                isCombined = true
            )
        }
    }
}

@Composable
private fun FuzzyScoreItem(
    label: String,
    score: Float,
    category: String,
    textPrimaryColor: Color,
    textSecondaryColor: Color,
    primaryColor: Color,
    isCombined: Boolean = false
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.body2.copy(
                    fontWeight = if (isCombined) FontWeight.SemiBold else FontWeight.Normal
                ),
                color = textPrimaryColor
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = String.format("%.2f", score),
                    style = MaterialTheme.typography.body2.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    color = textPrimaryColor
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = category,
                    style = MaterialTheme.typography.caption.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    color = when (category) {
                        "NORMAL" -> Color(0xFF4CAF50)
                        "RENDAH" -> primaryColor
                        "TINGGI" -> Color(0xFFF44336)
                        else -> textSecondaryColor
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Progress bar
        val animatedProgress by animateFloatAsState(
            targetValue = (score / 100f).coerceIn(0f, 1f),
            animationSpec = tween(durationMillis = 500)
        )

        LinearProgressIndicator(
            progress = animatedProgress,
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp)),
            color = when (category) {
                "NORMAL" -> Color(0xFF4CAF50)
                "RENDAH" -> primaryColor
                "TINGGI" -> Color(0xFFF44336)
                else -> textSecondaryColor
            },
            backgroundColor = textSecondaryColor.copy(alpha = 0.2f)
        )
    }
}

@Composable
private fun ControlPanelCard(
    deviceStatus: DeviceStatus,
    viewModel: DashboardViewModel,
    surfaceColor: Color,
    textPrimaryColor: Color,
    textSecondaryColor: Color,
    primaryColor: Color,
    successColor: Color,
    dangerColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        backgroundColor = surfaceColor,
        elevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Panel Kontrol",
                style = MaterialTheme.typography.h6.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = textPrimaryColor
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Maintenance Mode Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Mode Pemeliharaan",
                        style = MaterialTheme.typography.body1.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = textPrimaryColor
                    )
                    Text(
                        text = if (deviceStatus.maintenanceMode) "Aktif" else "Nonaktif",
                        style = MaterialTheme.typography.body2,
                        color = textSecondaryColor
                    )
                }

                Switch(
                    checked = deviceStatus.maintenanceMode,
                    onCheckedChange = { isEnabled ->
                        viewModel.toggleMaintenanceMode(isEnabled)
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = primaryColor,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = textSecondaryColor.copy(alpha = 0.5f)
                    )
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Control Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { viewModel.sendRelayOn() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = successColor,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    enabled = !deviceStatus.maintenanceMode
                ) {
                    Icon(
                        imageVector = Icons.Filled.PowerSettingsNew,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Hidupkan")
                }

                Button(
                    onClick = { viewModel.sendRelayOff() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = dangerColor,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    enabled = !deviceStatus.maintenanceMode
                ) {
                    Icon(
                        imageVector = Icons.Filled.PowerOff,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Matikan")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { viewModel.setAutoMode() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = primaryColor
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.AutoMode,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Mode Otomatis")
            }
        }
    }
}

// Data class for sensor information
private data class SensorData(
    val title: String,
    val value: String,
    val category: String,
    val icon: ImageVector
)