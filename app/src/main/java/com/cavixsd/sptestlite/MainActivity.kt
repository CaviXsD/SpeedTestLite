package com.cavixsd.sptestlite

import android.os.Bundle
import android.view.View
import android.webkit.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.activity.OnBackPressedCallback

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var menuLayout: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)
        menuLayout = findViewById(R.id.menuLayout)
        val spinner: Spinner = findViewById(R.id.themeSpinner)

        setupTheme(spinner)

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            useWideViewPort = true
            loadWithOverviewMode = true
        }
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                webView.animate().alpha(1f).setDuration(500).start()
            }
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.visibility == View.VISIBLE) {
                    webView.animate().alpha(0f).setDuration(300).withEndAction {
                        webView.visibility = View.GONE
                        webView.loadUrl("about:blank")
                        menuLayout.visibility = View.VISIBLE
                        menuLayout.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(500).start()
                    }
                } else { finish() }
            }
        })
    }

    private fun setupTheme(spinner: Spinner) {
        val options = arrayOf("📱 Auto", "☀️ Light", "🌙 Dark")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, options)
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, pos: Int, p3: Long) {
                when (pos) {
                    0 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
                    1 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                    2 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                }
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {}
        }
    }

    fun startSpeedTest(v: View) = loadPage("https://www.speedtest.net")
    fun openRadio(v: View) = loadPage("https://radio.garden/")
    fun openWeather(v: View) = loadPage("https://pogoda.interia.pl/prognoza-dlugoterminowa-torun,cId,36999")

    private fun loadPage(url: String) {
        menuLayout.animate().alpha(0f).scaleX(0.9f).scaleY(0.9f).setDuration(300).withEndAction {
            menuLayout.visibility = View.GONE
            webView.visibility = View.VISIBLE
            webView.alpha = 0f
            webView.loadUrl(url)
        }.start()
    }
}