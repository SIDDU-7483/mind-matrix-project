package com.grameenlight.ui.screen.map

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import com.grameenlight.ui.screen.report.QuickReportBottomSheet
import com.grameenlight.util.MarkerDrawableFactory
import kotlinx.coroutines.launch
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PoleMapScreen(
    onNavigateToRepairTracker: () -> Unit,
    onNavigateToEnergyGoal: () -> Unit,
    onNavigateToProfile: () -> Unit,
    viewModel: PoleMapViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val selectedPole by viewModel.selectedPole.collectAsState()
    val context = LocalContext.current
    var showReportSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Map, "Map") },
                    label = { Text("Map") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToRepairTracker,
                    icon = { Icon(Icons.Default.Build, "Tracker") },
                    label = { Text("Tracker") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToEnergyGoal,
                    icon = { Icon(Icons.Default.BarChart, "Energy") },
                    label = { Text("Energy") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToProfile,
                    icon = { Icon(Icons.Default.Person, "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            val mapView = remember { MapView(context) }

            DisposableEffect(Unit) {
                mapView.setTileSource(TileSourceFactory.MAPNIK)
                mapView.setMultiTouchControls(true)
                mapView.controller.setZoom(15.0)
                mapView.controller.setCenter(GeoPoint(20.5937, 78.9629))
                onDispose {
                    mapView.onDetach()
                }
            }

            AndroidView(
                factory = { mapView },
                modifier = Modifier.fillMaxSize(),
                update = { map ->
                    map.overlays.clear()
                    if (uiState is MapUiState.Success) {
                        val poles = (uiState as MapUiState.Success).poles
                        poles.forEach { pole ->
                            val marker = Marker(map)
                            marker.position = GeoPoint(pole.latitude, pole.longitude)
                            marker.title = pole.poleId
                            marker.snippet = "Status: ${pole.currentStatus}"
                            marker.icon = MarkerDrawableFactory.createMarkerDrawable(
                                context,
                                pole.currentStatus
                            )
                            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                            marker.setOnMarkerClickListener { _, _ ->
                                viewModel.selectPole(pole)
                                showReportSheet = true
                                true
                            }
                            map.overlays.add(marker)
                        }
                        map.invalidate()

                        if (poles.isNotEmpty()) {
                            map.controller.setCenter(
                                GeoPoint(poles.first().latitude, poles.first().longitude)
                            )
                        }
                    }
                }
            )

            when (uiState) {
                is MapUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        androidx.compose.material3.CircularProgressIndicator()
                    }
                }
                is MapUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = (uiState as MapUiState.Error).message,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                else -> {}
            }
        }

        if (showReportSheet && selectedPole != null) {
            ModalBottomSheet(
                onDismissRequest = {
                    showReportSheet = false
                    viewModel.clearSelectedPole()
                },
                sheetState = sheetState
            ) {
                QuickReportBottomSheet(
                    pole = selectedPole!!,
                    onDismiss = {
                        scope.launch {
                            sheetState.hide()
                            showReportSheet = false
                            viewModel.clearSelectedPole()
                        }
                    }
                )
            }
        }
    }
}
