package com.deskclock.app

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Keep screen on — the app is always-on by design
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setImmersive()

        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.wv)
        webView.webViewClient = WebViewClient()

        webView.settings.apply {
            javaScriptEnabled            = true
            domStorageEnabled            = true   // needed for localStorage (settings persistence)
            cacheMode                    = WebSettings.LOAD_NO_CACHE
            mixedContentMode             = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            mediaPlaybackRequiresUserGesture = false
            @Suppress("DEPRECATION")
            allowFileAccessFromFileURLs      = true   // allows font loading from file://
            @Suppress("DEPRECATION")
            allowUniversalAccessFromFileURLs = true
        }

        webView.loadUrl("file:///android_asset/app/index.html")
    }

    @Suppress("DEPRECATION")
    private fun setImmersive() {
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_FULLSCREEN
        )
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) setImmersive()
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        // Intentionally empty — prevents accidental exit during always-on desk use.
        // To exit: use Android's recent apps or close the app from there.
    }
}
