package com.example.cppgame

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.graphics.Color
import android.graphics.Typeface

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this).apply {
            setTextColor(Color.GREEN)
            setBackgroundColor(Color.BLACK)
            typeface = Typeface.MONOSPACE
            textSize = 16f
            setPadding(40, 40, 40, 40)
            text = "Booting C++ Engine...\n\n" + getGameString()
        }
        setContentView(textView)
    }

    external fun getGameString(): String

    companion object {
        init {
            System.loadLibrary("game-lib")
        }
    }
}
