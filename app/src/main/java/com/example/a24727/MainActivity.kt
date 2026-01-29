package com.example.a24727

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Apply window insets for padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get views
        val tvHello = findViewById<TextView>(R.id.tvHello)
        val btnClickMe = findViewById<Button>(R.id.btnClickMe)
        val btnGoToSecondActivity = findViewById<Button>(R.id.btnGoToSecondActivity)

        // Set button click listener
        btnClickMe.setOnClickListener {
            tvHello.text = getString(R.string.button_clicked)
            Toast.makeText(this, "You clicked the button!", Toast.LENGTH_SHORT).show()
        }

        btnGoToSecondActivity.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("MainActivity", "******* Vaillant ****")
    }
}
