package com.aplikasidadang.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aplikasidadang.ui.theme.ProteksiIotTheme
import com.aplikasidadang.Screen

@Composable
fun OnboardingScreen(
    navController: NavController,
    isDarkMode: Boolean = isSystemInDarkTheme()
) {
    // Warna tema
    val primaryColor = if (isDarkMode) Color(0xFF8ECAE6) else Color(0xFF219EBC)
    val secondaryColor = if (isDarkMode) Color(0xFFFFB703) else Color(0xFFFB8500)
    val dangerColor = if (isDarkMode) Color(0xFFFF6B6B) else Color(0xFFE63946)
    val successColor = if (isDarkMode) Color(0xFF8DC56E) else Color(0xFF40916C)

    // State untuk mengatur langkah onboarding
    var currentStep by remember { mutableStateOf(0) }

    // Data onboarding untuk PLTMH
    val onboardingSteps = listOf(
        OnboardingStep(
            title = "Selamat Datang di Sistem PLTMH",
            description = "Aplikasi monitoring dan proteksi pembangkit listrik tenaga mikro hidro. Pantau status pembangkit Anda kapan saja, di mana saja.",
            icon = Icons.Filled.ElectricBolt,
            backgroundColor = MaterialTheme.colors.background
        ),
        OnboardingStep(
            title = "Monitoring Real-Time",
            description = "Dapatkan data suhu, tegangan, dan arus sistem PLTMH secara real-time. Monitor kondisi dengan sistem peringatan dini.",
            icon = Icons.Filled.Sensors,
            backgroundColor = MaterialTheme.colors.background
        ),
        OnboardingStep(
            title = "Sistem Proteksi Otomatis",
            description = "Dilengkapi sistem fuzzy logic untuk evaluasi kondisi sistem. Mode pemeliharaan otomatis untuk keamanan perangkat.",
            icon = Icons.Filled.Shield,
            backgroundColor = MaterialTheme.colors.background
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(onboardingSteps[currentStep].backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Header
            Text(
                text = "PLTMH MONITOR",
                color = MaterialTheme.colors.primary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Icon besar di tengah
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .clip(CircleShape)
                    .background(
                        when (currentStep) {
                            0 -> primaryColor.copy(alpha = 0.2f)
                            1 -> successColor.copy(alpha = 0.2f)
                            else -> secondaryColor.copy(alpha = 0.2f)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = onboardingSteps[currentStep].icon,
                    contentDescription = "Onboarding Icon",
                    modifier = Modifier.size(100.dp),
                    tint = when (currentStep) {
                        0 -> primaryColor
                        1 -> successColor
                        else -> secondaryColor
                    }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Judul
            Text(
                text = onboardingSteps[currentStep].title,
                color = MaterialTheme.colors.onBackground,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Deskripsi
            Text(
                text = onboardingSteps[currentStep].description,
                color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f),
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Indikator Progress
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                onboardingSteps.forEachIndexed { index, _ ->
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (index == currentStep) 14.dp else 10.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    index == currentStep && index == 0 -> primaryColor
                                    index == currentStep && index == 1 -> successColor
                                    index == currentStep && index == 2 -> secondaryColor
                                    else -> MaterialTheme.colors.onBackground.copy(alpha = 0.3f)
                                }
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Tombol Navigasi
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Tombol Lewati
                TextButton(
                    onClick = {
                        navController.navigate(Screen.Main.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                inclusive = true
                            }
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colors.onBackground.copy(alpha = 0.7f)
                    )
                ) {
                    Text(
                        text = "Lewati",
                        fontSize = 16.sp
                    )
                }

                // Tombol Selanjutnya/Mulai
                Button(
                    onClick = {
                        if (currentStep < onboardingSteps.size - 1) {
                            currentStep++
                        } else {
                            navController.navigate(Screen.Main.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    inclusive = true
                                }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = when (currentStep) {
                            0 -> primaryColor
                            1 -> successColor
                            else -> secondaryColor
                        },
                        contentColor = MaterialTheme.colors.onPrimary
                    ),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = if (currentStep < onboardingSteps.size - 1) "Selanjutnya" else "Mulai",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Icon(
                            imageVector = if (currentStep < onboardingSteps.size - 1)
                                Icons.Filled.ArrowForward
                            else
                                Icons.Filled.CheckCircle,
                            contentDescription = "Next",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

// Data class untuk menyimpan informasi setiap langkah onboarding
data class OnboardingStep(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val backgroundColor: Color
)

// Preview untuk mode terang dan gelap
@Preview(showBackground = true, name = "Light Mode")
@Composable
fun OnboardingScreenLightPreview() {
    ProteksiIotTheme(darkTheme = false) {
        OnboardingScreen(navController = rememberNavController())
    }
}

@Preview(showBackground = true, name = "Dark Mode")
@Composable
fun OnboardingScreenDarkPreview() {
    ProteksiIotTheme(darkTheme = true) {
        OnboardingScreen(navController = rememberNavController())
    }
}