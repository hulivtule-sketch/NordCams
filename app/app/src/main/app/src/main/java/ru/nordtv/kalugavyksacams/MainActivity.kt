
package ru.nordtv.kalugavyksacams

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

data class CameraItem(
    val city: String,
    val name: String,
    val url: String
)

class MainActivity : Activity() {

    private lateinit var player: WebView
    private lateinit var status: TextView

    private val cameras = listOf(
        CameraItem("КАЛУГА", "Обзор Калуги",
            "https://camrealtime.ru/kaluga-veb-kamery/"),

        CameraItem("КАЛУГА", "Калужские термы",
            "https://termo40.ru/onlajn-translyacziya/"),

        CameraItem("КАЛУГА", "Улица Кирова",
            "https://webcam-live.ru/russia/kaluga_oblast/kaluga/kaluga_ul_kirova"),

        CameraItem("КАЛУГА", "Генерала Попова",
            "https://webcam-live.ru/russia/kaluga_oblast/kaluga/generala_popova_5"),

        CameraItem("ВЫКСА", "Обзор города",
            "https://camrealtime.ru/vyksa-veb-kamery/"),

        CameraItem("ВЫКСА", "Иверский сквер",
            "https://camrealtime.ru/vyksa-veb-kamery/"),

        CameraItem("ВЫКСА", "Площадь и пляж",
            "https://camrealtime.ru/vyksa-veb-kamery/"),

        CameraItem("ВЫКСА", "Другие камеры",
            "https://xn----7sbbswbkfldgw7l.xn--p1ai/viksa.html")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setBackgroundColor(Color.rgb(9, 13, 22))
        }

        val menu = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 20, 16, 20)
            setBackgroundColor(Color.rgb(17, 24, 38))
        }

        val title = TextView(this).apply {
            text = "NORD CAMS"
            textSize = 26f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(8, 8, 8, 12)
        }

        menu.addView(title)

        status = TextView(this).apply {
            text = "КАЛУГА • ВЫКСА"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            setPadding(8, 0, 8, 16)
        }

        menu.addView(status)

        player = WebView(this).apply {
            setBackgroundColor(Color.BLACK)

            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.mediaPlaybackRequiresUserGesture = false
            settings.loadsImagesAutomatically = true
            settings.mixedContentMode =
                WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
            settings.useWideViewPort = true
            settings.loadWithOverviewMode = true

            webChromeClient = WebChromeClient()
            webViewClient = WebViewClient()
        }

        cameras.forEach { camera ->

            val button = Button(this).apply {
                text = "${camera.city}  |  ${camera.name}"
                textSize = 13f
                isAllCaps = false
                gravity = Gravity.CENTER_VERTICAL
                setTextColor(Color.WHITE)

                setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                        Color.rgb(35, 48, 69)
                    )
                )

                setOnFocusChangeListener { view, focused ->
                    view.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                            if (focused)
                                Color.rgb(0, 115, 220)
                            else
                                Color.rgb(35, 48, 69)
                        )
                    )
                }

                setOnClickListener {
                    status.text = camera.name
                    player.loadUrl(camera.url)
                }
            }

            menu.addView(
                button,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    52
                ).apply {
                    bottomMargin = 6
                }
            )
        }

        root.addView(
            menu,
            LinearLayout.LayoutParams(350,
                LinearLayout.LayoutParams.MATCH_PARENT)
        )

        root.addView(
            player,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.MATCH_PARENT,
                1f
            )
        )

        setContentView(root)
        menu.getChildAt(2).requestFocus()
    }

    override fun onBackPressed() {
        if (::player.isInitialized && player.canGoBack()) {
            player.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        if (::player.isInitialized) {
            player.destroy()
        }
        super.onDestroy()
    }
}
