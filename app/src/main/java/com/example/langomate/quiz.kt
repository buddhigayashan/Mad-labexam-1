package com.example.langomate

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class quiz : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imageView: ImageView = findViewById(R.id.imageView688)
        imageView.setOnClickListener {
            val intent = Intent(this, leaderboard::class.java)
            startActivity(intent)
        }

        val imageView1: ImageView = findViewById(R.id.imageView59)
        imageView1.setOnClickListener {
            val intent1 = Intent(this, homepage::class.java)
            startActivity(intent1)
        }

        val imageView2: ImageView = findViewById(R.id.imageView610)
        imageView2.setOnClickListener {
            val intent2 = Intent(this, practice::class.java)
            startActivity(intent2)

        }
        val imageView3: ImageView = findViewById(R.id.imageView39)
        imageView3.setOnClickListener {
            val intent3 = Intent(this, practice::class.java)
            startActivity(intent3)

        }
    }
}