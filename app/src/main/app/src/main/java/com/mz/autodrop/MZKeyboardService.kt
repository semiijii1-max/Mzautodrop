package com.mz.autodrop

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import android.widget.*
import android.graphics.Color

class MZKeyboardService : InputMethodService() {

    var sendAfter = 1
    var typedCount = 0
    var autoOn = true

    override fun onCreateInputView(): View {
        val ctx = this
        val root = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#111111"))
            setPadding(8,8,8,8)
        }

        // Upar wala panel - bilkul video jaisa
        val top = TextView(ctx).apply {
            text = "MZ AUTO DROP - 1 Letter = 1 Drop"
            setTextColor(Color.parseColor("#2ECC71"))
            textSize = 15f
            setPadding(10,12,10,12)
        }
        root.addView(top)

        // 1 / 2 / 3 wala button - kitne letter baad drop ho
        val rowBtn = LinearLayout(ctx).apply{ orientation = LinearLayout.HORIZONTAL }
        for(n in listOf(1,2,3,5)){
            val b = Button(ctx).apply{
                text = "$n"
                setOnClickListener { sendAfter = n; top.text = "MZ AUTO DROP - $n Letter = 1 Drop"; typedCount=0 }
            }
            rowBtn.addView(b, LinearLayout.LayoutParams(0,120,1f))
        }
        root.addView(rowBtn)

        // Keyboard rows
        val rows = listOf("QWERTYUIOP","ASDFGHJKL","ZXCVBNM")
        for(rowStr in rows){
            val row = LinearLayout(ctx).apply{ orientation = LinearLayout.HORIZONTAL }
            for(ch in rowStr){
                val b = Button(ctx).apply{
                    text = ch.lowercase()
                    setTextColor(Color.WHITE)
                    setBackgroundColor(Color.parseColor("#333333"))
                    setOnClickListener { onKeyPress(ch.lowercase()) }
                }
                row.addView(b, LinearLayout.LayoutParams(0,140,1f))
            }
            root.addView(row)
        }

        // Space + Delete + ON/OFF
        val bottom = LinearLayout(ctx).apply{ orientation = LinearLayout.HORIZONTAL }
        val space = Button(ctx).apply{ text="SPACE"; setOnClickListener{ onKeyPress(" ") } }
        val del = Button(ctx).apply{ text="⌫"; setOnClickListener{ currentInputConnection?.deleteSurroundingText(1,0); typedCount=0 } }
        val onOff = Button(ctx).apply{ text="AUTO: ON"; setOnClickListener{ autoOn = !autoOn; text = if(autoOn) "AUTO: ON" else "AUTO: OFF" } }
        bottom.addView(space, LinearLayout.LayoutParams(0,140,2f))
        bottom.addView(onOff, LinearLayout.LayoutParams(0,140,2f))
        bottom.addView(del, LinearLayout.LayoutParams(0,140,1f))
        root.addView(bottom)
        return root
    }

    fun onKeyPress(s: String){
        val ic = currentInputConnection ?: return
        ic.commitText(s, 1)
        if(s.matches(Regex("[a-zA-Z]"))){
            typedCount++
            if(autoOn && typedCount >= sendAfter){
                // Yahi Auto Drop hai
                ic.performEditorAction(EditorInfo.IME_ACTION_SEND)
                ic.sendKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER))
                ic.sendKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_ENTER))
                typedCount = 0
            }
        } else { typedCount = 0 }
    }
}
