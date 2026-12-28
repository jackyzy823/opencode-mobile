package ai.opencode.feature.system.notifications

import android.content.Context

internal fun createPushTokenProvider(context: Context): PushTokenProvider = PushTokenProvider { _, onFailure -> onFailure() }
