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

package com.axo.emusic.ios

import com.axo.emusic.MetricsBridge
import com.axo.emusic.WebViewLinkBridge
import com.axo.emusic.cast.CastBridge

fun iosAppDidLaunch() = com.axo.emusic.iosAppDidLaunch()

fun iosAppDidBecomeActive() = com.axo.emusic.iosAppDidBecomeActive()

fun iosAppDidEnterBackground() = com.axo.emusic.iosAppDidEnterBackground()

fun iosHandleBackgroundSessionEvents(
    identifier: String,
    completion: () -> Unit,
) = com.axo.emusic.iosHandleBackgroundSessionEvents(identifier, completion)

fun iosSetCastBridge(bridge: CastBridge) = com.axo.emusic.iosSetCastBridge(bridge)

fun iosSetMetricsBridge(bridge: MetricsBridge) = com.axo.emusic.iosSetMetricsBridge(bridge)

fun iosSetWebViewLinkBridge(bridge: WebViewLinkBridge) = com.axo.emusic.iosSetWebViewLinkBridge(bridge)

/** What Swift's GoogleCast listeners report (CastBridge.swift); composeApp's own object is not exported. */
object CastEvents {
    fun devicesChanged(
        ids: List<String>,
        names: List<String>,
        connectedId: String?,
    ) = com.axo.emusic.cast.CastEvents.devicesChanged(ids, names, connectedId)

    fun sessionChanged(deviceName: String?) = com.axo.emusic.cast.CastEvents.sessionChanged(deviceName)

    fun statusChanged(
        playing: Boolean,
        buffering: Boolean,
        positionMs: Long,
        durationMs: Long,
        finished: Boolean,
    ) = com.axo.emusic.cast.CastEvents.statusChanged(playing, buffering, positionMs, durationMs, finished)
}
