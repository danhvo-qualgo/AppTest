package com.vn.test

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.vn.text.feed.api.router.FeedDeepLink
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(Intent.ACTION_VIEW, FeedDeepLink.entryPoint()))
        finish()
    }
}
