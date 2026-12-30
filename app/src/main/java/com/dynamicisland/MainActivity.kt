
package com.dynamicisland

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createInterface()
    }

    private fun createInterface() {

        val root = FrameLayout(this).apply {
            setBackgroundColor(Color.rgb(10, 10, 12))
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }

        val title = TextView(this).apply {
            text = "DYNAMIC ISLAND"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            letterSpacing = 0.12f
        }

        val subtitle = TextView(this).apply {
            text = "27  |  ANDROID ENVIRONMENT"
            textSize = 11f
            setTextColor(Color.rgb(150, 150, 155))
            gravity = Gravity.CENTER
            letterSpacing = 0.15f
        }

        val status = TextView(this).apply {
            text = "SYSTEM INITIALIZED"
            textSize = 12f
            setTextColor(Color.rgb(90, 200, 130))
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 0)
        }

        content.addView(title)
        content.addView(subtitle)
        content.addView(status)

        root.addView(
            content,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )

        setContentView(root)
    }
}
