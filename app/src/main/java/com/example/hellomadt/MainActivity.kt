package com.example.hellomadt

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private var isTextColorPrimary = true
    private var isBgPrimary = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val root = findViewById<ConstraintLayout>(R.id.root)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        val btnChangeText = findViewById<Button>(R.id.btnChangeText)
        val btnChangeColor = findViewById<Button>(R.id.btnChangeColor)
        val btnChangeBackground = findViewById<Button>(R.id.btnChangeBackground)

        // First button: change text
        btnChangeText.setOnClickListener {
            tvMessage.text = "Button clicked! Hello World 👋"
        }

        // Second button: change text color
        btnChangeColor.setOnClickListener {
            val newColor = if (isTextColorPrimary) {
                ContextCompat.getColor(this, android.R.color.holo_red_dark)
            } else {
                ContextCompat.getColor(this, android.R.color.black)
            }
            tvMessage.setTextColor(newColor)
            isTextColorPrimary = !isTextColorPrimary
        }

        // Third button: change background
        btnChangeBackground.setOnClickListener {
            val newBg = if (isBgPrimary) {
                ContextCompat.getColor(this, android.R.color.holo_blue_light)
            } else {
                ContextCompat.getColor(this, android.R.color.white)
            }
            root.setBackgroundColor(newBg)
            isBgPrimary = !isBgPrimary
        }
    }
    // Code for revert

}
