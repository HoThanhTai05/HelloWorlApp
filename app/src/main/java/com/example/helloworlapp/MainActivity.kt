package com.example.helloworldapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @Override
    protected fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView: TextView = TextView(this)
        textView.setText("Hello World from UTE Đà Nẵng!")
        textView.setTextSize(24)

        setContentView(textView)
    }
}