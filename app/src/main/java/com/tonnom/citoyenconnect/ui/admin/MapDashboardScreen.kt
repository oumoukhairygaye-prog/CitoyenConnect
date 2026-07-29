package com.tonnom.citoyenconnect.ui.admin

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import com.tonnom.citoyenconnect.viewmodel.AdminViewModel
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.BoundingBox
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@Composable
fun MapDashboardScreen(
    viewModel: AdminViewModel = hiltViewModel()
) {
    val incidents by viewModel.allIncidents.collectAsState()
    val context = LocalContext.current

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = {
            MapView(context).apply {
                setTileSource(TileSourceFactory.MAPNIK)
                setMultiTouchControls(true)
                controller.setZoom(6.0)
                controller.setCenter(GeoPoint(14.4974, -14.4524))
            }
        },
        update = { mapView ->
            mapView.overlays.clear()

            val validIncidents = incidents.filter { it.latitude != 0.0 || it.longitude != 0.0 }

            validIncidents.forEach { incident ->
                val marker = Marker(mapView)
                marker.position = GeoPoint(incident.latitude, incident.longitude)
                marker.title = incident.category
                marker.snippet = incident.description
                mapView.overlays.add(marker)
            }

            if (validIncidents.isNotEmpty()) {
                if (validIncidents.size == 1) {
                    val only = validIncidents.first()
                    mapView.controller.setCenter(GeoPoint(only.latitude, only.longitude))
                    mapView.controller.setZoom(14.0)
                } else {
                    val lats = validIncidents.map { it.latitude }
                    val lons = validIncidents.map { it.longitude }
                    val box = BoundingBox(
                        lats.max(), lons.max(),
                        lats.min(), lons.min()
                    )
                    mapView.zoomToBoundingBox(box, true, 100)
                }
            }

            mapView.invalidate()
        }
    )
}