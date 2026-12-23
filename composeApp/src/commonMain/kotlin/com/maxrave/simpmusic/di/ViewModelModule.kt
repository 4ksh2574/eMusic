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

package com.axo.emusic.di

import com.axo.emusic.viewModel.AndroidAutoViewModel
import com.axo.emusic.ui.tips.FeatureTipCoordinator
import com.axo.emusic.viewModel.AlbumViewModel
import com.axo.emusic.utils.VersionManager
import com.axo.emusic.viewModel.AnalyticsViewModel
import com.axo.emusic.viewModel.BlockedContentViewModel
import com.axo.emusic.viewModel.ListenTogetherSettingsViewModel
import com.axo.emusic.viewModel.ListenTogetherViewModel
import com.axo.emusic.viewModel.ArtistViewModel
import com.axo.emusic.viewModel.BrowseViewModel
import com.axo.emusic.viewModel.BrowserLoginViewModel
import com.axo.emusic.viewModel.CommentsViewModel
import com.axo.emusic.viewModel.FindLyricsViewModel
import com.axo.emusic.viewModel.LyricsSourcesViewModel
import com.axo.emusic.viewModel.RadioBuilderViewModel
import com.axo.emusic.viewModel.RecognitionHistoryViewModel
import com.axo.emusic.viewModel.SoundCloudPlayerViewModel
import com.axo.emusic.viewModel.HomeViewModel
import com.axo.emusic.viewModel.ImportViewModel
import com.axo.emusic.viewModel.LibraryDynamicPlaylistViewModel
import com.axo.emusic.viewModel.LibrarySidebarViewModel
import com.axo.emusic.viewModel.LibraryViewModel
import com.axo.emusic.viewModel.LocalPlaylistViewModel
import com.axo.emusic.viewModel.LibrarySyncHostViewModel
import com.axo.emusic.viewModel.LibrarySyncPhoneViewModel
import com.axo.emusic.viewModel.LogInViewModel
import com.axo.emusic.viewModel.LoginSyncHostViewModel
import com.axo.emusic.viewModel.LoginSyncSenderViewModel
import com.axo.emusic.viewModel.MoodViewModel
import com.axo.emusic.viewModel.MoreAlbumsViewModel
import com.axo.emusic.viewModel.NotificationViewModel
import com.axo.emusic.viewModel.NowPlayingBottomSheetViewModel
import com.axo.emusic.viewModel.PlaylistViewModel
import com.axo.emusic.viewModel.PodcastViewModel
import com.axo.emusic.viewModel.SearchViewModel
import com.axo.emusic.viewModel.AutoEqViewModel
import com.axo.emusic.viewModel.SettingsViewModel
import com.axo.emusic.viewModel.SharedViewModel
import com.axo.emusic.viewModel.SongSelectionViewModel
import com.axo.emusic.viewModel.TasteViewModel
import com.axo.emusic.viewModel.WrappedViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import com.axo.emusic.viewModel.MediaQualityViewModel

val viewModelModule =
    module {
        single {
            SharedViewModel(
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
            )
        }
        // The one tooltip coordinator for every window and screen.
        single { FeatureTipCoordinator(get()) }
        single {
            SearchViewModel(
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            SongSelectionViewModel(
                get(),
                get(),
            )
        }
        // Only one of these resolves on a given platform: Desktop binds the host repository, Android the
        // sender. Koin resolves dependencies when a ViewModel is created, not when it is declared.
        viewModel { LoginSyncHostViewModel(get()) }
        viewModel { LoginSyncSenderViewModel(get(), get()) }
        viewModel { LibrarySyncHostViewModel(get()) }
        viewModel { LibrarySyncPhoneViewModel(get()) }
        viewModel { BrowserLoginViewModel(get()) }
        viewModel { CommentsViewModel(get(), get()) }
        viewModel { LyricsSourcesViewModel(get()) }
        viewModel { BlockedContentViewModel(get(), get()) }
        viewModel { RecognitionHistoryViewModel(get()) }
        viewModel { FindLyricsViewModel(get(), get()) }
        viewModel { SoundCloudPlayerViewModel(get()) }
        viewModel {
            NowPlayingBottomSheetViewModel(
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            LibraryViewModel(
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            LibraryDynamicPlaylistViewModel(
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            ImportViewModel(
                get(),
            )
        }
        viewModel {
            AlbumViewModel(
                get(),
                get(),
            )
        }
        viewModel {
            HomeViewModel(
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            AutoEqViewModel(
                get(),
                get(),
            )
        }
        viewModel {
            SettingsViewModel(
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            ArtistViewModel(
                get(),
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            PlaylistViewModel(
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            LogInViewModel(
                get(),
                get(),
            )
        }
        viewModel {
            PodcastViewModel(
                get(),
                get(),
            )
        }
        viewModel {
            MoreAlbumsViewModel(
                get(),
            )
        }
        viewModel {
            BrowseViewModel(
                get(),
            )
        }
        viewModel {
            RadioBuilderViewModel(
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            LibrarySidebarViewModel(
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            LocalPlaylistViewModel(
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            NotificationViewModel(
                get(),
            )
        }
        viewModel {
            MoodViewModel(
                get(),
                get(),
            )
        }
        viewModel {
            AnalyticsViewModel(
                get(),
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            WrappedViewModel(
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            TasteViewModel(
                get(),
                get(),
                get(),
                get(),
                get(),
                get(),
            )
        }
        viewModel {
            ListenTogetherSettingsViewModel(get())
        }
        viewModel {
            MediaQualityViewModel(get())
        }
        viewModel {
            AndroidAutoViewModel(get(), get(), get(), get(), getOrNull())
        }
        viewModel {
            ListenTogetherViewModel(
                repository = get(),
                dataStore = get(),
                bridge = get(),
            )
        }

    }
