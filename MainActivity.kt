package com.marcelwallet

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
  private lateinit var web: WebView

  @SuppressLint("SetJavaScriptEnabled")
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    web = WebView(this)
    setContentView(web)

    val s = web.settings
    s.javaScriptEnabled = true
    s.domStorageEnabled = true
    s.cacheMode = WebSettings.LOAD_DEFAULT

    web.webChromeClient = WebChromeClient()
    web.webViewClient = object : WebViewClient() {}

    // Local assets (offline) — same UI as GitHub Pages
    web.loadUrl("file:///android_asset/github-site/index.html")
  }

  override fun onDestroy() {
    web.destroy()
    super.onDestroy()
  }
}
