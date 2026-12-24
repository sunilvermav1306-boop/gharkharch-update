package com.example.gharkarcha

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

/**
 * App internet se khulti hai, isliye design aur page ke badlav apne aap aate hain.
 * Purani app (jo phone ke andar band thi) ka data phone mein waisa hi pada rehta hai, use chhua nahi jaata.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var web: WebView
    private var cacheTried = false

    private val onlineUrl = "https://ghar-kharch-217f3.web.app/"
    private val offlinePage = "file:///android_asset/offline.html"

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        val box = FrameLayout(this)
        box.setBackgroundColor(Color.parseColor("#07473a"))
        box.addView(
            web,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )
        setContentView(box)

        // Status bar, neeche ke button aur keyboard ke liye jagah chhodo
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowCompat.getInsetsController(window, box).isAppearanceLightStatusBars = false
        ViewCompat.setOnApplyWindowInsetsListener(box) { v, insets ->
            val b = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or
                    WindowInsetsCompat.Type.displayCutout() or
                    WindowInsetsCompat.Type.ime()
            )
            v.setPadding(b.left, b.top, b.right, b.bottom)
            WindowInsetsCompat.CONSUMED
        }

        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true

        web.webViewClient = object : WebViewClient() {
            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                if (!request.isForMainFrame || !request.url.toString().startsWith(onlineUrl)) return
                if (!cacheTried) {
                    // Pehle pichhli baar wali copy khol kar dekho
                    cacheTried = true
                    view.settings.cacheMode = WebSettings.LOAD_CACHE_ELSE_NETWORK
                    view.post { view.loadUrl(onlineUrl) }
                } else {
                    view.post { view.loadUrl(offlinePage) }
                }
            }

            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                if (request.url.toString().startsWith(onlineUrl)) {
                    // offline page ka "Dobara kholein" button
                    openOnline()
                    return true
                }
                return false
            }
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val here = web.url ?: ""
                if (here.startsWith(onlineUrl) && web.canGoBack()) web.goBack() else finish()
            }
        })

        openOnline()
    }

    private fun openOnline() {
        cacheTried = false
        web.settings.cacheMode =
            if (isOnline()) WebSettings.LOAD_DEFAULT else WebSettings.LOAD_CACHE_ELSE_NETWORK
        web.clearHistory()
        web.loadUrl(onlineUrl)
    }

    private fun isOnline(): Boolean {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}
