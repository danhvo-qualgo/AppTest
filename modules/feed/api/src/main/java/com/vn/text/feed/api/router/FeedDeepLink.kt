package com.vn.text.feed.api.router

import android.net.Uri

object FeedDeepLink {
    private const val INTERNAL_SCHEME = "internal"

    fun entryPoint(): Uri {
        return Uri.Builder()
            .scheme(INTERNAL_SCHEME)
            .authority(FeedRouterConst.HOST)
            .build()
    }
}

object FeedRouterConst {
    const val HOST = "feed"
}