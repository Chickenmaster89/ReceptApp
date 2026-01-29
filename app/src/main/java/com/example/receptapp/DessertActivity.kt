package com.example.receptapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentContainerView

class DessertActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dessert)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val sharedPref = getSharedPreferences("MinaFavoriter", MODE_PRIVATE)
        if (sharedPref.getBoolean("Appelpaj_status", false)) {
            findViewById<android.view.View>(R.id.textView5).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Choklad_status", false)) {
            findViewById<android.view.View>(R.id.textView6).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Kladdkaka_status", false)) {
            findViewById<android.view.View>(R.id.textView7).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Pannkaka_status", false)) {
            findViewById<android.view.View>(R.id.textView8).visibility = android.view.View.VISIBLE
        }
        val btnAppelpaj = findViewById<Button>(R.id.button8)
        val btnChokladboll = findViewById<Button>(R.id.button10)
        val btnKladdkaka = findViewById<Button>(R.id.button11)
        val btnPannkaka = findViewById<Button>(R.id.button12)

        val fragAppelpaj = findViewById<FragmentContainerView>(R.id.äppelpajen)
        val fragChokladboll = findViewById<FragmentContainerView>(R.id.chokladboll)
        val fragKladdkaka = findViewById<FragmentContainerView>(R.id.kladdkakan)
        val fragPannkaka = findViewById<FragmentContainerView>(R.id.pannkakan)
        val back: Button = findViewById<Button>(R.id.button2)

        back.setOnClickListener {
            val intent = Intent(this, ReceptActivity::class.java)
            startActivity(intent)
        }

        btnAppelpaj.setOnClickListener {
            fragAppelpaj.visibility = View.VISIBLE
        }

        btnChokladboll.setOnClickListener {
            fragChokladboll.visibility = View.VISIBLE
        }

        btnKladdkaka.setOnClickListener {
            fragKladdkaka.visibility = View.VISIBLE
        }

        btnPannkaka.setOnClickListener {
            fragPannkaka.visibility = View.VISIBLE
        }

    }
}