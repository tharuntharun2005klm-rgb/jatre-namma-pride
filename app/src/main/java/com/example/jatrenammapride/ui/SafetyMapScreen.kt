package com.example.jatrenammapride.ui

import android.Manifest
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun SafetyMapScreen() {
    val locationPermissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    
    // Mock Center: A hypothetical Jatra ground center
    val jatraCenter = LatLng(12.9716, 77.5946) 
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(jatraCenter, 15f)
    }

    val markers = listOf(
        MapMarker("Main Parking", LatLng(12.9720, 77.5950), MapMarkerType.PARKING),
        MapMarker("Overflow Parking", LatLng(12.9705, 77.5930), MapMarkerType.PARKING),
        MapMarker("Primary Medical Camp", LatLng(12.9716, 77.5946), MapMarkerType.MEDICAL),
        MapMarker("Emergency Exit A", LatLng(12.9730, 77.5960), MapMarkerType.EXIT),
        MapMarker("Emergency Exit B", LatLng(12.9700, 77.5920), MapMarkerType.EXIT),
    )

    Box(modifier = Modifier.fillMaxSize()) {
        if (locationPermissionState.status.isGranted) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(isMyLocationEnabled = true),
                uiSettings = MapUiSettings(myLocationButtonEnabled = true)
            ) {
                markers.forEach { marker ->
                    Marker(
                        state = MarkerState(position = marker.position),
                        title = marker.title,
                        snippet = marker.type.name,
                    )
                }
            }
        } else {
            PermissionRequestScreen(
                onRequestPermission = { locationPermissionState.launchPermissionRequest() }
            )
        }

        // Overlay Info
        MapLegendOverlay(modifier = Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
fun PermissionRequestScreen(onRequestPermission: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Icon(Icons.Rounded.LocationOff, contentDescription = null, modifier = Modifier.size(64.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Location Permission Required", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("We need your location to show you nearby parking and safety camps.", style = MaterialTheme.typography.bodyMedium, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onRequestPermission) {
                Text("Grant Permission")
            }
        }
    }
}

@Composable
fun MapLegendOverlay(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .padding(16.dp)
            .padding(bottom = 16.dp) // Extra padding for bottom bar
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            LegendItem(Icons.Rounded.LocalParking, "Parking", Color(0xFF1976D2))
            LegendItem(Icons.Rounded.MedicalServices, "Medical", Color(0xFFD32F2F))
            LegendItem(Icons.Rounded.ExitToApp, "Exits", Color(0xFF388E3C))
        }
    }
}

@Composable
fun LegendItem(icon: ImageVector, label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}

data class MapMarker(val title: String, val position: LatLng, val type: MapMarkerType)
enum class MapMarkerType { PARKING, MEDICAL, EXIT }
