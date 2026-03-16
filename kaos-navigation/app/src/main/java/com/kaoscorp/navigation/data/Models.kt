package com.kaoscorp.navigation.data

import androidx.compose.ui.graphics.Color
import com.kaoscorp.navigation.ui.theme.AlertGreen
import com.kaoscorp.navigation.ui.theme.AlertAmber
import com.kaoscorp.navigation.ui.theme.AlertRed

data class RouteOption(
    val id: Int,
    val name: String,
    val eta: String,
    val distance: String,
    val duration: String,
    val fuelEfficiency: String,
    val trafficLevel: TrafficLevel,
    val isSelected: Boolean = false
)

enum class TrafficLevel { LIGHT, MODERATE, HEAVY }

data class HazardMarker(
    val id: String,
    val type: HazardType,
    val lat: Double,
    val lng: Double,
    val severity: SeverityLevel,
    val description: String?
)

enum class HazardType { POLICE, CONSTRUCTION, TRAFFIC_JAM, ROAD_CLOSURE }

enum class SeverityLevel(val color: Color) {
    LOW(AlertGreen),
    MEDIUM(AlertAmber),
    HIGH(AlertRed)
}

data class Maneuver(
    val id: Int,
    val instruction: String,
    val distance: String,
    val icon: String,
    val laneInfo: String?
)

data class TrafficSegment(
    val startLat: Double,
    val startLng: Double,
    val endLat: Double,
    val endLng: Double,
    val level: TrafficLevel
)

data class SavedLocation(
    val id: String,
    val name: String,
    val address: String,
    val lat: Double,
    val lng: Double
)

data class RerouteNotification(
    val reason: String,
    val oldEta: String,
    val newEta: String,
    val delayMinutes: Int
)
