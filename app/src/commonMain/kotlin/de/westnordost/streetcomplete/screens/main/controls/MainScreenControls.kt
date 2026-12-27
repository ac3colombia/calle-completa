package de.westnordost.streetcomplete.screens.main.controls

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Surface
import androidx.compose.material.Text
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_unsynced_banner
import org.jetbrains.compose.resources.stringResource
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.westnordost.streetcomplete.data.overlays.Overlay
import de.westnordost.streetcomplete.screens.main.overlays.OverlaySelectionDropdownMenu
import de.westnordost.streetcomplete.ui.common.LargeCreateIcon
import de.westnordost.streetcomplete.ui.common.StopRecordingIcon
import de.westnordost.streetcomplete.ui.common.UndoIcon

/** Map controls shown on top of the map, a.k.a. the map HUD */
@Composable
fun MainScreenControls(
    // clockwise:
    // stars counter
    starsCount: Int,
    isShowingStarsCurrentWeek: Boolean,
    isUploadingOrDownloading: Boolean,
    onToggleShowStarsCurrentWeek: () -> Unit,

    // messages button
    messagesCount: Int,
    onClickMessages: () -> Unit,

    // overlays button
    overlays: List<Overlay>,
    selectedOverlay: Overlay?,
    onSelectOverlay: (Overlay?) -> Unit,
    // Null once the tutorial is completed; the button then opens the overlay dropdown.
    onShowOverlaysTutorial: (() -> Unit)?,

    // Calle Completa: respuestas que todavía no están publicadas, y cuántas de ellas no se
    // pueden subir porque no se ha iniciado sesión (muestra un aviso sobre el mapa)
    pendingEdits: Int,
    pendingEditsNotLoggedIn: Int,
    onClickLoginBanner: () -> Unit,

    // main menu button
    shownUnsyncedEdits: Int,
    shownIndexInTeam: Int?,
    onClickMainMenu: () -> Unit,

    // zoom buttons
    showZoomButtons: Boolean,
    onClickZoomIn: () -> Unit,
    onClickZoomOut: () -> Unit,
    onZoomDrag: (Float) -> Unit,

    // compass button
    mapRotation: () -> Float,
    mapTilt: () -> Float,
    onClickCompass: () -> Unit,

    // location button
    locationState: LocationState?,
    isNavigationMode: Boolean,
    isFollowingPosition: Boolean,
    onClickLocation: () -> Unit,
    /** Calle Completa: accuracy of the GPS position in meters, shown above the location button */
    locationAccuracyMeters: Float? = null,
    /** Calle Completa: whether to warn that the compass is not calibrated */
    isCompassUncalibrated: Boolean = false,
    /** Calle Completa: whether the buildings overlay is drawn in 3D; null hides the button */
    buildings3d: Boolean? = null,
    onToggleBuildings3d: () -> Unit = {},

    // (stop) record track button
    isRecordingTracks: Boolean,
    onClickStopTrackRecording: () -> Unit,

    // create button
    isCreateNodeEnabled: Boolean,
    onClickCreate: () -> Unit,

    // undo button
    hasEdits: Boolean,
    isUndoEnabled: Boolean,
    onClickUndo: () -> Unit,

    // scale bar
    metersPerDp: () -> Double,

    modifier: Modifier = Modifier,
) {
    var showOverlaysDropdown by remember { mutableStateOf(false) }

    // color for HUD elements without a background (e.g. scalebar, attribution button)
    CompositionLocalProvider(LocalContentColor provides MaterialTheme.colors.onSurface) {
        Box(modifier
            .fillMaxSize()
        ) {
            if (isCreateNodeEnabled) {
                Crosshair()
            }

            Box(Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {

                // top-start controls
                Box(Modifier.align(Alignment.TopStart)) {
                    // stars counter
                    StarsCounter(
                        count = starsCount,
                        modifier = Modifier
                            .defaultMinSize(minWidth = 96.dp)
                            .clickable(null, null, onClick = onToggleShowStarsCurrentWeek),
                        isCurrentWeek = isShowingStarsCurrentWeek,
                        showProgress = isUploadingOrDownloading,
                        isPending = pendingEdits > 0
                    )
                }

                // Calle Completa: aviso fijo mientras haya respuestas sin subir y no haya sesión
                if (pendingEditsNotLoggedIn > 0) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(start = 16.dp, end = 16.dp, top = 64.dp)
                            .clickable(onClick = onClickLoginBanner),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colors.secondary,
                        contentColor = MaterialTheme.colors.onSecondary,
                        elevation = 4.dp,
                    ) {
                        Text(
                            text = stringResource(Res.string.ac3_unsynced_banner, pendingEditsNotLoggedIn),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            style = MaterialTheme.typography.body2,
                        )
                    }
                }

                // top-end controls
                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AnimatedVisibility(messagesCount > 0) {
                        MessagesButton(
                            onClick = onClickMessages,
                            messagesCount = messagesCount
                        )
                    }
                    if (overlays.isNotEmpty()) {
                        Box {
                            OverlaySelectionButton(
                                onClick = {
                                    if (onShowOverlaysTutorial != null) onShowOverlaysTutorial()
                                    else showOverlaysDropdown = true
                                },
                                overlay = selectedOverlay
                            )
                            OverlaySelectionDropdownMenu(
                                expanded = showOverlaysDropdown,
                                onDismissRequest = { showOverlaysDropdown = false },
                                overlays = overlays,
                                onSelect = onSelectOverlay
                            )
                        }
                    }

                    MainMenuButton(
                        onClick = onClickMainMenu,
                        unsyncedEditsCount = shownUnsyncedEdits,
                        indexInTeam = shownIndexInTeam
                    )
                }

                // bottom controls
                Column(Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomStart)
                ) {
                    Box(Modifier.fillMaxWidth()) {
                        // bottom-end controls
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(4.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            horizontalAlignment = Alignment.End,
                        ) {
                            if (buildings3d != null) {
                                co.org.ac3.callecompleta.Buildings3dButton(buildings3d, onToggleBuildings3d)
                            }
                            CompassButton(
                                onClick = onClickCompass,
                                rotation = { -mapRotation() },
                                tilt = mapTilt,
                            )
                            AnimatedVisibility(showZoomButtons) {
                                ZoomButtons(
                                    onZoomIn = onClickZoomIn,
                                    onZoomOut = onClickZoomOut,
                                    onZoomDrag = onZoomDrag
                                )
                            }
                            if (locationState != null) {
                                co.org.ac3.callecompleta.CompassUncalibratedLabel(isCompassUncalibrated)
                                co.org.ac3.callecompleta.GpsAccuracyLabel(locationAccuracyMeters)
                                LocationStateButton(
                                    onClick = onClickLocation,
                                    state = locationState,
                                    isNavigationMode = isNavigationMode,
                                    isFollowing = isFollowingPosition,
                                )
                            }
                        }

                        if (isCreateNodeEnabled) {
                            MapButton(
                                onClick = onClickCreate,
                                modifier = Modifier
                                    .align(BiasAlignment(0.333f, 1f))
                                    .padding(4.dp),
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = MaterialTheme.colors.secondaryVariant,
                                ),
                            ) {
                                LargeCreateIcon()
                            }
                        }

                        // bottom-start controls
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(4.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (isRecordingTracks) {
                                MapButton(
                                    onClick = onClickStopTrackRecording,
                                    colors = ButtonDefaults.buttonColors(
                                        backgroundColor = MaterialTheme.colors.secondaryVariant,
                                    ),
                                ) {
                                    StopRecordingIcon()
                                }
                            }

                            if (hasEdits) {
                                MapButton(
                                    onClick = onClickUndo,
                                    enabled = isUndoEnabled,
                                ) {
                                    UndoIcon()
                                }
                            }
                        }
                    }

                    // Expanded attribution can cover the scale bar and grow upwards over the map.
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(4.dp).height(48.dp),
                    ) {
                        ScaleBar(
                            metersPerDp = metersPerDp,
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .padding(horizontal = 12.dp),
                            alignment = Alignment.End,
                        )
                        AttributionButton(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .wrapContentHeight(Alignment.Bottom, unbounded = true)
                        )
                    }
                }
            }
        }
    }
}
