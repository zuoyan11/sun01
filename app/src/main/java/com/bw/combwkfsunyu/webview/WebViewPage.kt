package com.bw.combwkfsunyu.webview

import android.webkit.WebView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController

@Composable
fun WebViewPage(navHostController: NavHostController) {
    AndroidView(factory = {
        val webView=WebView(it)
        webView.loadUrl("https://www.baidu.com/")
        webView
    }, modifier = Modifier.fillMaxSize())
}