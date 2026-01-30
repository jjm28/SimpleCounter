package com.example.simplecounter

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {

    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Load animated GIF background
        val bg = findViewById<ImageView>(R.id.bgGif)
        Glide.with(this)
            .asGif()
            .load(R.raw.dancing_glep)
            .into(bg)

        val textView = findViewById<TextView>(R.id.tvCounter)
        val button = findViewById<ImageButton>(R.id.btnAdd)
        val upgradeButton = findViewById<Button>(R.id.upgradeBtn)

        // Add 1 behavior
        button.setOnClickListener {
            counter++
            textView.text = counter.toString()
            if (counter >= 100) upgradeButton.visibility = View.VISIBLE
        }

        // Upgrade to Add 2
        upgradeButton.setOnClickListener {
            upgradeButton.visibility = View.INVISIBLE

            button.setOnClickListener {
                counter += 2
                textView.text = counter.toString()
            }
        }
    }
}
