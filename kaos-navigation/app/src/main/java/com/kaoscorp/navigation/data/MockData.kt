package com.kaoscorp.navigation.data

object MockData {
    fun routeOptions() = listOf(
        RouteOption(1, "Fastest", "2:45 PM", "12.4 mi", "28 min", "85%", TrafficLevel.LIGHT, true),
        RouteOption(2, "Avoid Traffic", "2:52 PM", "14.1 mi", "35 min", "92%", TrafficLevel.LIGHT, false),
        RouteOption(3, "Scenic", "3:05 PM", "18.2 mi", "48 min", "78%", TrafficLevel.MODERATE, false)
    )

    fun hazardMarkers() = buildList {
        // 15-20 police locations
        repeat(18) { i ->
            add(HazardMarker(
                "police_$i",
                HazardType.POLICE,
                37.7749 + (i * 0.002),
                -122.4194 + (i * 0.003),
                if (i % 3 == 0) SeverityLevel.HIGH else SeverityLevel.MEDIUM,
                "Speed enforcement"
            ))
        }
        // 8-12 construction zones
        repeat(10) { i ->
            add(HazardMarker(
                "construction_$i",
                HazardType.CONSTRUCTION,
                37.7849 + (i * 0.0015),
                -122.4094 - (i * 0.002),
                SeverityLevel.MEDIUM,
                "Lane closure"
            ))
        }
        // Traffic jams
        repeat(5) { i ->
            add(HazardMarker(
                "jam_$i",
                HazardType.TRAFFIC_JAM,
                37.7699 - (i * 0.001),
                -122.4294 + (i * 0.001),
                if (i < 2) SeverityLevel.HIGH else SeverityLevel.MEDIUM,
                "Congestion ahead"
            ))
        }
    }

    fun maneuvers() = listOf(
        Maneuver(1, "Turn right onto Market St", "0.2 mi", "turn_right", "Use right 2 lanes"),
        Maneuver(2, "Merge onto I-280 S", "1.4 mi", "merge", "Keep left"),
        Maneuver(3, "Take exit 52 toward Cesar Chavez", "4.2 mi", "exit", null),
        Maneuver(4, "Turn left onto Mission St", "0.1 mi", "turn_left", null)
    )

    fun savedLocations() = listOf(
        SavedLocation("1", "Home", "123 Main St", 37.7749, -122.4194),
        SavedLocation("2", "Work", "456 Market St", 37.7849, -122.4094),
        SavedLocation("3", "Gym", "789 Fitness Ave", 37.7699, -122.4294)
    )

    fun rerouteNotification() = RerouteNotification(
        "Accident detected on I-280",
        "2:45 PM",
        "2:58 PM",
        13
    )
}
