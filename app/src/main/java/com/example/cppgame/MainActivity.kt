package com.example.cppgame

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.LinearLayout
import android.graphics.Color
import android.graphics.Typeface

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
            setPadding(40, 40, 40, 40)
        }

        val textView = TextView(this).apply {
            setTextColor(Color.GREEN)
            typeface = Typeface.MONOSPACE
            textSize = 18f
            text = "NETRUNNER OS v1.0\n\n"
            text += "SYSTEM ONLINE.\n"
            text += "C++ Engine disconnected for debugging.\n"
            text += "UI is working."
        }

        layout.addView(textView)
        setContentView(layout)
    }
}
