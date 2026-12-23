/*
 * SimpMusic - https://github.com/maxrave-dev/SimpMusic
 * Copyright (C) 2023-present maxrave-dev and contributors
 *
 * Licensed under the GNU General Public License v3.0 with additional terms
 * under section 7 (see the LICENSE file). In short:
 * - Do not use this code in closed-source or non-GPL software. Any software
 *   that includes it and is distributed must be released, with its full
 *   source code, under the GPL v3.
 * - Keep this notice intact and show "Based on SimpMusic by maxrave-dev"
 *   in the app's About or Credits screen.
 * - Give modified versions a different name, application ID and icon, and do
 *   not use the SimpMusic name or logo.
 * - Do not use this code to train, fine-tune or evaluate AI models.
 *
 * Violations will be reported, including DMCA takedown notices to the
 * hosting service or app store.
 */

package com.axo.emusic.ui.component.selection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.axo.emusic.ui.component.ActionButton
import com.axo.emusic.ui.component.EndOfModalBottomSheet
import com.axo.emusic.ui.component.SheetSurface
import com.axo.emusic.ui.component.addToQueueLabel
import com.axo.emusic.ui.component.rememberAddToQueueBlock
import com.axo.emusic.ui.component.rememberSurfaceDarkColors
import com.axo.emusic.ui.icon.Download
import com.axo.emusic.ui.icon.Favorite
import com.axo.emusic.ui.icon.PlaylistAdd
import com.axo.emusic.ui.icon.QueueMusic
import com.axo.emusic.ui.icon.SimpIcons
import com.axo.emusic.ui.icon.SkipNext
import com.axo.emusic.ui.theme.SheetTheme
import com.axo.emusic.ui.theme.typo
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import com.axo.emusic.composeapp.generated.resources.Res
import com.axo.emusic.composeapp.generated.resources.add_to_a_playlist
import com.axo.emusic.composeapp.generated.resources.download
import com.axo.emusic.composeapp.generated.resources.favorite
import com.axo.emusic.composeapp.generated.resources.n_songs_selected
import com.axo.emusic.composeapp.generated.resources.play_next

/**
 * One row in [SelectedSongsBottomSheet] that only some screens have — "remove from playlist"
 * means nothing on an album or in search results, so it is passed in rather than hardcoded here.
 */
data class SongSelectionAction(
    val icon: ImageVector,
    val label: String,
    val tint: Color? = null,
    val onClick: () -> Unit,
)

/**
 * Actions for the current selection, opened from the overflow button in [SongSelectionTopAppBar].
 * A null callback hides its row, so a screen only offers what it can actually do.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectedSongsBottomSheet(
    count: Int,
    onDismiss: () -> Unit,
    onPlayNext: (() -> Unit)? = null,
    onAddToQueue: (() -> Unit)? = null,
    onAddToPlaylist: (() -> Unit)? = null,
    onDownload: (() -> Unit)? = null,
    onAddToFavorite: (() -> Unit)? = null,
    extraActions: List<SongSelectionAction> = emptyList(),
) {
    SheetTheme {
        val coroutineScope = rememberCoroutineScope()
        val colors = rememberSurfaceDarkColors()
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val hideThen: (() -> Unit) -> Unit = { action ->
            coroutineScope.launch {
                sheetState.hide()
                onDismiss()
                action()
            }
        }

        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = sheetState,
            containerColor = Color.Transparent,
            contentColor = Color.Transparent,
            dragHandle = null,
            scrimColor = Color.Black.copy(alpha = .5f),
            contentWindowInsets = { WindowInsets(0, 0, 0, 0) },
        ) {
            SheetSurface {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Spacer(modifier = Modifier.height(5.dp))
                    Card(
                        modifier =
                            Modifier
                                .width(60.dp)
                                .height(4.dp),
                        colors = CardDefaults.cardColors().copy(containerColor = colors.handle),
                        shape = RoundedCornerShape(50),
                    ) {}
                    Spacer(modifier = Modifier.height(5.dp))
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.Top,
                    ) {
                        Text(
                            text = stringResource(Res.string.n_songs_selected, count),
                            style = typo().bodySmall,
                            color = colors.subtitle,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                        )
                        if (onPlayNext != null) {
                            ActionButton(
                                icon = SimpIcons.SkipNext,
                                text = Res.string.play_next,
                            ) { hideThen(onPlayNext) }
                        }
                        if (onAddToQueue != null) {
                            val addToQueueBlock = rememberAddToQueueBlock()
                            ActionButton(
                                icon = SimpIcons.QueueMusic,
                                text = addToQueueBlock.addToQueueLabel(),
                                enable = addToQueueBlock == null,
                            ) { hideThen(onAddToQueue) }
                        }
                        if (onAddToPlaylist != null) {
                            ActionButton(
                                icon = SimpIcons.PlaylistAdd,
                                text = Res.string.add_to_a_playlist,
                            ) { hideThen(onAddToPlaylist) }
                        }
                        if (onDownload != null) {
                            ActionButton(
                                icon = SimpIcons.Download,
                                text = Res.string.download,
                            ) { hideThen(onDownload) }
                        }
                        if (onAddToFavorite != null) {
                            ActionButton(
                                icon = SimpIcons.Favorite,
                                text = Res.string.favorite,
                            ) { hideThen(onAddToFavorite) }
                        }
                        extraActions.forEach { action ->
                            ActionButton(
                                icon = action.icon,
                                text = null,
                                textString = action.label,
                                textColor = action.tint,
                                iconColor = action.tint ?: Color.Unspecified,
                            ) { hideThen(action.onClick) }
                        }
                        EndOfModalBottomSheet()
                    }
                }
            }
        }
    }
}
