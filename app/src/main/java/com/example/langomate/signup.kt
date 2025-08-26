package com.example.langomate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val getStartedButton: Button = findViewById(R.id.button46)
        getStartedButton.setOnClickListener {
            // Create an Intent to start the NextActivity
            val intent = Intent(this, signin::class.java)
            startActivity(intent)

        }

        val getStartedButton1: Button = findViewById(R.id.button50)
        getStartedButton1.setOnClickListener {
            // Create an Intent to start the NextActivity
            val intent1 = Intent(this, sucess::class.java)
            startActivity(intent1)


        }
    }
}

