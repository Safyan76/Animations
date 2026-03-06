package com.example.animation

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val animtext = findViewById<TextView>(R.id.textView)
        val fadein = findViewById<Button>(R.id.fade_in)
        val fadeout = findViewById<Button>(R.id.fade_out)
        val zoomin = findViewById<Button>(R.id.zoom_in)
        val zoomout = findViewById<Button>(R.id.zoom_out)
        val slideup = findViewById<Button>(R.id.slide_up)
        val slidedown = findViewById<Button>(R.id.slide_down)
        val bounce = findViewById<Button>(R.id.bounce)
        val rotate = findViewById<Button>(R.id.rotate)

        fadein.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this,R.anim.fade_in)
            animtext.startAnimation(animation)
        }
        fadeout.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this,R.anim.fade_out)
            animtext.startAnimation(animation)
        }
        zoomin.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this,R.anim.zoom_in)
            animtext.startAnimation(animation)
        }
        zoomout.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this,R.anim.zoom_out)
            animtext.startAnimation(animation)
        }
        slideup.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this,R.anim.slide_up)
            animtext.startAnimation(animation)
        }
        slidedown.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this,R.anim.slide_down)
            animtext.startAnimation(animation)
        }
        bounce.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this,R.anim.bounce)
            animtext.startAnimation(animation)
        }
        rotate.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this,R.anim.rotate)
            animtext.startAnimation(animation)
        }
    }
}