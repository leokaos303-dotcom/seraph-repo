package com.kaoscorp.navigation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.kaoscorp.navigation.data.AppPreferences
import com.kaoscorp.navigation.ui.components.FrostedGlassCard
import com.kaoscorp.navigation.ui.theme.DarkBackground
import com.kaoscorp.navigation.ui.theme.ElectricBlue
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val prefs = remember { AppPreferences(context) }
    val scope = rememberCoroutineScope()

    val avoidTolls by prefs.avoidTolls.collectAsState(initial = false)
    val avoidHighways by prefs.avoidHighways.collectAsState(initial = false)
    val voiceEnabled by prefs.voiceEnabled.collectAsState(initial = true)
    val hazardAlerts by prefs.hazardAlerts.collectAsState(initial = true)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        TopAppBar(
            title = { Text("Settings", color = ElectricBlue) },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = MaterialTheme.colorScheme.onSurface)
                }
            },
            colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                containerColor = DarkBackground,
                titleContentColor = ElectricBlue
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                "Route Preferences",
                style = MaterialTheme.typography.titleMedium,
                color = ElectricBlue,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            FrostedGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SettingRow(
                        "Avoid tolls",
                        "Route around toll roads",
                        avoidTolls,
                        onCheckedChange = { scope.launch { prefs.setAvoidTolls(it) } }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    SettingRow(
                        "Avoid highways",
                        "Prefer local roads when possible",
                        avoidHighways,
                        onCheckedChange = { scope.launch { prefs.setAvoidHighways(it) } }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Voice & Alerts",
                style = MaterialTheme.typography.titleMedium,
                color = ElectricBlue,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            FrostedGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SettingRow(
                        "Voice guidance",
                        "Turn-by-turn voice instructions",
                        voiceEnabled,
                        onCheckedChange = { scope.launch { prefs.setVoiceEnabled(it) } }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    SettingRow(
                        "Hazard alerts",
                        "Police, construction, traffic warnings",
                        hazardAlerts,
                        onCheckedChange = { scope.launch { prefs.setHazardAlerts(it) } }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Map Theme",
                style = MaterialTheme.typography.titleMedium,
                color = ElectricBlue,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            FrostedGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Dark mode (default)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
    }
}

@Composable
private fun SettingRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
