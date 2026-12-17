package com.mz.autodrop

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40,60,40,40)
        }

        val title = TextView(this).apply {
            text = "MZ AUTO DROP\n\n1 Letter likho = Khud Drop"
            textSize = 22f
        }

        val btn1 = Button(this).apply {
            text = "1. Keyboard ON Karo"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
            }
        }

        val btn2 = Button(this).apply {
            text = "2. MZ Keyboard Select Karo"
            setOnClickListener {
                (getSystemService(INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager).showInputMethodPicker()
            }
        }

        val info = TextView(this).apply {
            text = "\nPhir Yalla kholo, neeche MZ Keyboard aaye ga.\nUpar 1 dabao, phir 1 letter likho = khud drop!"
            textSize = 16f
        }

        layout.addView(title)
        layout.addView(btn1)
        layout.addView(btn2)
        layout.addView(info)
        setContentView(layout)
    }
}
