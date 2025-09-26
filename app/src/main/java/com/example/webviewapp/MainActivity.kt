package com.example.webviewapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)

        // Базовая настройка WebView
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = WebViewClient()

        // Загрузка страницы
        webView.loadUrl("https://developer.android.com")
    }

    // Обработка кнопки "Назад"
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack() // Возврат по истории WebView
        } else {
            super.onBackPressed() // Закрытие приложения
        }
    }
}