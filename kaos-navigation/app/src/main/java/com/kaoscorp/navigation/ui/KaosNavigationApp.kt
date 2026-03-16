package com.kaoscorp.navigation.ui

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.kaoscorp.navigation.data.AppPreferences
import com.kaoscorp.navigation.ui.components.HoldHarmlessScreen
import com.kaoscorp.navigation.ui.screens.MapScreen
import com.kaoscorp.navigation.ui.screens.SettingsScreen
import kotlinx.coroutines.launch

@Composable
fun KaosNavigationApp(context: Context) {
    val prefs = remember { AppPreferences(context) }
    val scope = rememberCoroutineScope()
    val agreementAccepted by prefs.agreementAccepted.collectAsState(initial = false)

    if (!agreementAccepted) {
        HoldHarmlessScreen(onAgree = {
            scope.launch {
                prefs.acceptAgreement()
            }
        })
    } else {
        KaosNavigationContent(context = context)
    }
}

@Composable
private fun KaosNavigationContent(context: Context) {
    var showSettings by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(false) }

    if (showSettings) {
        SettingsScreen(onBack = { showSettings = false })
    } else {
        MapScreen(
            context = context,
            onSettingsClick = { showSettings = true }
        )
    }
}
