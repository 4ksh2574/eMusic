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

package com.axo.emusic.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.axo.emusic.ui.icon.SimpIcons
import com.axo.emusic.ui.icon.ThumbDown
import com.axo.emusic.ui.icon.ThumbUp
import com.axo.emusic.ui.theme.typo
import com.axo.emusic.viewModel.VoteData
import com.axo.emusic.viewModel.VoteState
import org.jetbrains.compose.resources.stringResource
import com.axo.emusic.composeapp.generated.resources.Res
import com.axo.emusic.composeapp.generated.resources.cancel
import com.axo.emusic.composeapp.generated.resources.downvote
import com.axo.emusic.composeapp.generated.resources.rate_lyrics
import com.axo.emusic.composeapp.generated.resources.rate_translated_lyrics
import com.axo.emusic.composeapp.generated.resources.upvote
import com.axo.emusic.composeapp.generated.resources.vote_for_lyrics

@Composable
fun VoteLyricsDialog(
    canVoteLyrics: Boolean,
    canVoteTranslatedLyrics: Boolean,
    lyricsVoteState: VoteData?,
    translatedLyricsVoteState: VoteData?,
    onVoteLyrics: (upvote: Boolean) -> Unit,
    onVoteTranslatedLyrics: (upvote: Boolean) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        containerColor = rememberSurfaceDarkColors().container,
        titleContentColor = rememberSurfaceDarkColors().content,
        textContentColor = rememberSurfaceDarkColors().content,
        onDismissRequest = onDismiss,
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    stringResource(Res.string.cancel),
                    style = typo().bodySmall,
                )
            }
        },
        title = {
            Text(
                stringResource(Res.string.vote_for_lyrics),
                style = typo().labelSmall,
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Vote for original lyrics
                if (canVoteLyrics && lyricsVoteState != null) {
                    VoteRow(
                        label = stringResource(Res.string.rate_lyrics),
                        voteState = lyricsVoteState,
                        onUpvote = { onVoteLyrics(true) },
                        onDownvote = { onVoteLyrics(false) },
                    )
                }

                // Vote for translated lyrics
                if (canVoteTranslatedLyrics && translatedLyricsVoteState != null) {
                    VoteRow(
                        label = stringResource(Res.string.rate_translated_lyrics),
                        voteState = translatedLyricsVoteState,
                        onUpvote = { onVoteTranslatedLyrics(true) },
                        onDownvote = { onVoteTranslatedLyrics(false) },
                    )
                }
            }
        },
    )
}

@Composable
private fun VoteRow(
    label: String,
    voteState: VoteData,
    onUpvote: () -> Unit,
    onDownvote: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text(
                text = label,
                style = typo().bodySmall,
            )
            Text(
                text = "ID: ${voteState.id}",
                style = typo().bodySmall,
            )
        }
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "Vote: ${voteState.vote}",
                style = typo().bodySmall,
            )
            when (voteState.state) {
                is VoteState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        strokeWidth = 2.dp,
                    )
                }

                is VoteState.Success -> {
                    Icon(
                        imageVector = if (voteState.state.upvote) SimpIcons.ThumbUp else SimpIcons.ThumbDown,
                        contentDescription = null,
                        tint = Color.Cyan,
                        modifier = Modifier.size(24.dp),
                    )
                }

                is VoteState.Error -> {
                    Text(
                        text = voteState.state.message,
                        style = typo().bodySmall,
                        color = Color.Red,
                    )
                }

                is VoteState.Idle -> {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        IconButton(
                            onClick = onUpvote,
                            modifier = Modifier.size(36.dp),
                        ) {
                            Icon(
                                imageVector = SimpIcons.ThumbUp,
                                contentDescription = stringResource(Res.string.upvote),
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        IconButton(
                            onClick = onDownvote,
                            modifier = Modifier.size(36.dp),
                        ) {
                            Icon(
                                imageVector = SimpIcons.ThumbDown,
                                contentDescription = stringResource(Res.string.downvote),
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}