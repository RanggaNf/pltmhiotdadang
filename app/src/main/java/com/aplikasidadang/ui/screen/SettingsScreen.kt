package com.aplikasidadang.ui.screen

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aplikasidadang.ui.theme.ProteksiIotTheme

@Composable
fun SettingsScreen(
    navController: NavController,
    isDarkMode: Boolean = isSystemInDarkTheme(),
    onThemeToggle: (Boolean) -> Unit
) {
    // State untuk pengaturan
    var notificationsEnabled by remember { mutableStateOf(true) }
    var languageIndex by remember { mutableStateOf(0) }
    var autoUpdateEnabled by remember { mutableStateOf(true) }
    var isDevModeEnabled by remember { mutableStateOf(false) }

    // Daftar bahasa
    val languages = listOf("Indonesia", "English")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Pengaturan",
                        style = MaterialTheme.typography.h6,
                        color = MaterialTheme.colors.onBackground
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = MaterialTheme.colors.onBackground
                        )
                    }
                },
                backgroundColor = MaterialTheme.colors.background,
                elevation = 0.dp
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            // Tema Aplikasi
            item {
                SettingSection(title = "Tampilan") {
                    SettingItem(
                        icon = if (isDarkMode) Icons.Filled.DarkMode else Icons.Filled.LightMode,
                        title = "Mode ${if (isDarkMode) "Gelap" else "Terang"}",
                        description = "Ubah tampilan aplikasi"
                    ) {
                        onThemeToggle(!isDarkMode)
                    }
                }
            }

            // Pengaturan Notifikasi
            item {
                SettingSection(title = "Notifikasi") {
                    SettingToggleItem(
                        icon = Icons.Filled.Notifications,
                        title = "Aktifkan Notifikasi",
                        description = "Terima pemberitahuan tentang pemupukan dan status tanaman",
                        checked = notificationsEnabled,
                        onCheckedChange = { notificationsEnabled = it }
                    )
                }
            }

            // Pengaturan Bahasa
            item {
                SettingSection(title = "Bahasa") {
                    SettingSelectItem(
                        icon = Icons.Filled.Language,
                        title = "Pilih Bahasa",
                        description = "Bahasa saat ini: ${languages[languageIndex]}",
                        options = languages,
                        selectedIndex = languageIndex,
                        onOptionSelected = { languageIndex = it }
                    )
                }
            }

            // Pengaturan Pembaruan
            item {
                SettingSection(title = "Pembaruan") {
                    SettingToggleItem(
                        icon = Icons.Filled.SystemUpdateAlt,
                        title = "Pembaruan Otomatis",
                        description = "Aktifkan pembaruan otomatis untuk aplikasi",
                        checked = autoUpdateEnabled,
                        onCheckedChange = { autoUpdateEnabled = it }
                    )
                }
            }

            // Pengaturan Pengembang
            item {
                SettingSection(title = "Pengembang") {
                    SettingToggleItem(
                        icon = Icons.Filled.DeveloperMode,
                        title = "Mode Pengembang",
                        description = "Aktifkan fitur untuk pengembang",
                        checked = isDevModeEnabled,
                        onCheckedChange = { isDevModeEnabled = it }
                    )
                }
            }

            // Informasi Aplikasi
            item {
                SettingSection(title = "Tentang Aplikasi") {
                    SettingItem(
                        icon = Icons.Filled.Info,
                        title = "Versi Aplikasi",
                        description = "Versi 1.0.0"
                    ) {
                        // Bisa menampilkan dialog detail versi
                    }
                }
            }
        }
    }
}

@Composable
fun SettingSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.subtitle1,
            color = MaterialTheme.colors.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = 4.dp,
            backgroundColor = MaterialTheme.colors.surface
        ) {
            content()
        }
    }
}

@Composable
fun SettingItem(
    icon: ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colors.primary,
            modifier = Modifier.size(24.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.subtitle1,
                color = MaterialTheme.colors.onSurface
            )
            Text(
                text = description,
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
            )
        }

        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = "Pilih",
            tint = MaterialTheme.colors.onSurface.copy(alpha = 0.5f)
        )
    }
}

@Composable
fun SettingToggleItem(
    icon: ImageVector,
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colors.primary,
            modifier = Modifier.size(24.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.subtitle1,
                color = MaterialTheme.colors.onSurface
            )
            Text(
                text = description,
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = MaterialTheme.colors.primary,
                checkedTrackColor = MaterialTheme.colors.primary.copy(alpha = 0.5f)
            )
        )
    }
}

@Composable
fun SettingSelectItem(
    icon: ImageVector,
    title: String,
    description: String,
    options: List<String>,
    selectedIndex: Int,
    onOptionSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = true }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colors.primary,
            modifier = Modifier.size(24.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.subtitle1,
                color = MaterialTheme.colors.onSurface
            )
            Text(
                text = description,
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
            )
        }

        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = "Pilih",
            tint = MaterialTheme.colors.onSurface.copy(alpha = 0.5f)
        )

        // Dropdown untuk memilih bahasa
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEachIndexed { index, option ->
                DropdownMenuItem(
                    onClick = {
                        onOptionSelected(index)
                        expanded = false
                    }
                ) {
                    Text(
                        text = option,
                        color = if (index == selectedIndex)
                            MaterialTheme.colors.primary
                        else
                            MaterialTheme.colors.onSurface
                    )
                }
            }
        }
    }
}

// Preview untuk mode terang
@Preview(showBackground = true, name = "Light Mode")
@Composable
fun SettingsScreenLightPreview() {
    ProteksiIotTheme(darkTheme = false) {
        SettingsScreen(
            navController = rememberNavController(),
            onThemeToggle = {}
        )
    }
}

// Preview untuk mode gelap
@Preview(showBackground = true, name = "Dark Mode")
@Composable
fun SettingsScreenDarkPreview() {
    ProteksiIotTheme(darkTheme = true) {
        SettingsScreen(
            navController = rememberNavController(),
            onThemeToggle = {}
        )
    }
}