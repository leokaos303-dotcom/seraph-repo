package com.kaoscorp.navigation.ui.screens

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.kaoscorp.navigation.data.HazardMarker
import com.kaoscorp.navigation.data.HazardType
import com.kaoscorp.navigation.data.Maneuver
import com.kaoscorp.navigation.data.MockData
import com.kaoscorp.navigation.data.RouteOption
import com.kaoscorp.navigation.data.RerouteNotification
import com.kaoscorp.navigation.data.SavedLocation
import com.kaoscorp.navigation.ui.components.FrostedGlassCard
import com.kaoscorp.navigation.ui.theme.AlertRed
import com.kaoscorp.navigation.ui.theme.DarkBackground
import com.kaoscorp.navigation.ui.theme.ElectricBlue
import com.kaoscorp.navigation.ui.theme.MutedGray
import com.kaoscorp.navigation.ui.theme.TrafficGreen
import com.kaoscorp.navigation.ui.theme.TrafficRed
import com.kaoscorp.navigation.ui.theme.TrafficYellow
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView

@Composable
fun MapScreen(
    context: Context,
    onSettingsClick: () -> Unit
) {
    var showRouteOptions by remember { mutableStateOf(true) }
    var showRerouteNotification by remember { mutableStateOf(true) }
    var selectedRoute by remember { mutableStateOf(0) }
    val routes = remember { MockData.routeOptions() }
    val hazards = remember { MockData.hazardMarkers() }
    val maneuvers = remember { MockData.maneuvers() }
    val savedLocations = remember { MockData.savedLocations() }
    val rerouteNotification = remember { MockData.rerouteNotification() }

    Box(modifier = Modifier.fillMaxSize()) {
        // Map - Full screen
        MapView(
            context = context,
            modifier = Modifier.fillMaxSize()
        )

        // Top bar
        FrostedGlassCard(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(16.dp),
            cornerRadius = 12.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "KAOS Navigation",
                    style = MaterialTheme.typography.titleMedium,
                    color = ElectricBlue
                )
                Row {
                    IconButton(onClick = { /* Voice command */ }) {
                        Icon(Icons.Default.Mic, "Voice", tint = MaterialTheme.colorScheme.onSurface)
                    }
                    IconButton(onClick = onSettingsClick) {
                        Icon(Icons.Default.Settings, "Settings", tint = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }

        // Reroute notification
        AnimatedVisibility(
            visible = showRerouteNotification,
            enter = slideInVertically() + fadeIn(),
            exit = slideOutVertically() + fadeOut()
        ) {
            FrostedGlassCard(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 80.dp),
                cornerRadius = 12.dp,
                borderColor = AlertRed
            ) {
                RerouteNotificationCard(
                    notification = rerouteNotification,
                    onDismiss = { showRerouteNotification = false }
                )
            }
        }

        // ETA & Speed widgets - Left side
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DashboardWidget(
                label = "ETA",
                value = "2:45 PM",
                subValue = "28 min"
            )
            DashboardWidget(
                label = "Speed",
                value = "45",
                subValue = "mph",
                warning = true
            )
            DashboardWidget(
                label = "Limit",
                value = "55",
                subValue = "mph"
            )
        }

        // Bottom sheet content - Maneuver + Route options + Nav stacked
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Maneuver preview
            FrostedGlassCard(modifier = Modifier.fillMaxWidth()) {
                ManeuverPreviewCard(maneuver = maneuvers.first())
            }
            Spacer(modifier = Modifier.height(8.dp))
            // Route options - Expandable
            FrostedGlassCard(modifier = Modifier.animateContentSize()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showRouteOptions = !showRouteOptions },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "3 Alternative Routes",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Icon(
                            imageVector = if (showRouteOptions) Icons.Default.Navigation else Icons.Default.DirectionsCar,
                            contentDescription = null,
                            tint = ElectricBlue
                        )
                    }
                    if (showRouteOptions) {
                        Spacer(modifier = Modifier.height(12.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(routes) { route ->
                                RouteOptionCard(
                                    route = route,
                                    isSelected = route.id == selectedRoute + 1,
                                    onClick = { selectedRoute = route.id - 1 }
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            // Bottom nav - Thumb-friendly
            FrostedGlassCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                BottomNavBar()
            }
        }

        // Hazard count badge
        FrostedGlassCard(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp, 80.dp),
            cornerRadius = 8.dp,
            pulsing = true
        ) {
            HazardSummaryCard(hazards = hazards)
        }

        // Saved locations - Quick access
        FrostedGlassCard(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(16.dp),
            cornerRadius = 12.dp
        ) {
            SavedLocationsQuickAccess(locations = savedLocations)
        }

    }
}

@Composable
private fun DashboardWidget(
    label: String,
    value: String,
    subValue: String,
    warning: Boolean = false
) {
    FrostedGlassCard(cornerRadius = 12.dp) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = if (warning) TrafficYellow else ElectricBlue
            )
            Text(
                text = subValue,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
private fun RouteOptionCard(
    route: RouteOption,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    FrostedGlassCard(
        modifier = Modifier
            .width(140.dp)
            .clickable(onClick = onClick),
        cornerRadius = 12.dp,
        borderColor = if (isSelected) ElectricBlue else null
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = route.name,
                style = MaterialTheme.typography.titleSmall,
                color = if (isSelected) ElectricBlue else MutedGray
            )
            Text(text = route.eta, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(text = route.distance, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
            Text(text = "Fuel: ${route.fuelEfficiency}", style = MaterialTheme.typography.labelSmall, color = TrafficGreen)
        }
    }
}

@Composable
private fun ManeuverPreviewCard(maneuver: Maneuver) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Navigation, null, tint = ElectricBlue, modifier = Modifier.size(32.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(maneuver.instruction, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(maneuver.distance, style = MaterialTheme.typography.bodyMedium, color = MutedGray)
            maneuver.laneInfo?.let { Text(it, style = MaterialTheme.typography.labelSmall, color = ElectricBlue) }
        }
    }
}

@Composable
private fun RerouteNotificationCard(
    notification: RerouteNotification,
    onDismiss: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Warning, null, tint = AlertRed, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Route Changed", style = MaterialTheme.typography.titleMedium, color = AlertRed)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(notification.reason, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
        Text("New ETA: ${notification.newEta} (+${notification.delayMinutes} min)", style = MaterialTheme.typography.bodySmall, color = MutedGray)
    }
}

@Composable
private fun HazardSummaryCard(hazards: List<HazardMarker>) {
    val policeCount = hazards.count { it.type == HazardType.POLICE }
    val constructionCount = hazards.count { it.type == HazardType.CONSTRUCTION }
    val jamCount = hazards.count { it.type == HazardType.TRAFFIC_JAM }
    Column(modifier = Modifier.padding(12.dp)) {
        Text("Hazards", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface)
        HazardChip(icon = Icons.Default.Person, count = policeCount, "Police")
        HazardChip(icon = Icons.Default.Construction, count = constructionCount, "Construction")
        HazardChip(icon = Icons.Default.DirectionsCar, count = jamCount, "Traffic")
    }
}

@Composable
private fun HazardChip(icon: ImageVector, count: Int, label: String) {
    Row(
        modifier = Modifier.padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, modifier = Modifier.size(14.dp), tint = MaterialTheme.colorScheme.onSurface)
        Spacer(modifier = Modifier.width(4.dp))
        Text("$count $label", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun SavedLocationsQuickAccess(locations: List<SavedLocation>) {
    Column(modifier = Modifier.padding(12.dp)) {
        locations.take(3).forEach { loc ->
            Row(
                modifier = Modifier.padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.LocationOn, null, modifier = Modifier.size(20.dp), tint = ElectricBlue)
                Spacer(modifier = Modifier.width(8.dp))
                Text(loc.name, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}

@Composable
private fun BottomNavBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        NavBarItem(Icons.Default.LocationOn, "Search")
        NavBarItem(Icons.Default.Navigation, "Navigate", selected = true)
        NavBarItem(Icons.Default.DirectionsCar, "Routes")
    }
}

@Composable
private fun NavBarItem(icon: ImageVector, label: String, selected: Boolean = false) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, label, tint = if (selected) ElectricBlue else MutedGray)
        Text(label, style = MaterialTheme.typography.labelSmall, color = if (selected) ElectricBlue else MutedGray)
    }
}

@Composable
private fun MapView(
    context: Context,
    modifier: Modifier = Modifier
) {
    // MapLibre MapView - requires Android View interop
    androidx.compose.ui.viewinterop.AndroidView(
        factory = { ctx ->
            MapView(ctx).apply {
                getMapAsync { map ->
                    val darkStyleUrl = "https://basemaps.cartocdn.com/gl/dark-matter-gl-style/style.json"
                    map.setStyle(org.maplibre.android.maps.Style.Builder().fromUri(darkStyleUrl)) { style ->
                        map.cameraPosition = CameraPosition.Builder()
                            .target(LatLng(37.7749, -122.4194))
                            .zoom(14.0)
                            .build()
                    }
                }
            }
        },
        modifier = modifier
    )
}
