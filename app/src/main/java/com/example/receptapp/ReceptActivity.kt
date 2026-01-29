package com.example.receptapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReceptActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recept)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val back: Button = findViewById<Button>(R.id.button9)
        back.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        
        val dessert: Button = findViewById<Button>(R.id.button4)
        dessert.setOnClickListener {
            val intent = Intent(this, DessertActivity::class.java)
            startActivity(intent)
        }
        val matratt: Button = findViewById<Button>(R.id.button5)
        matratt.setOnClickListener {
            val intent = Intent(this, MatratterActivity::class.java)
            startActivity(intent)
        }

        val farratt: Button = findViewById<Button>(R.id.button6)
        farratt.setOnClickListener {
            val intent = Intent(this, FarraterActivity::class.java)
            startActivity(intent)
        }
    }
}