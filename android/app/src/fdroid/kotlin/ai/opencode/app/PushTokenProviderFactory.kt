package ai.opencode.app

import ai.opencode.feature.system.notifications.PushTokenProvider
import android.content.Context

internal fun createPushTokenProvider(context: Context): PushTokenProvider = PushTokenProvider { _, onFailure -> onFailure() }
