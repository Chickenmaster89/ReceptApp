package com.example.receptapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentContainerView

class FarraterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_farrater2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val sharedPref = getSharedPreferences("MinaFavoriter", MODE_PRIVATE)
        if (sharedPref.getBoolean("Champ_status", false)) {
            findViewById<android.view.View>(R.id.textView8).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Vitlok_status", false)) {
            findViewById<android.view.View>(R.id.textView6).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Capreses_status", false)) {
            findViewById<android.view.View>(R.id.textView7).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Tomat_status", false)) {
            findViewById<android.view.View>(R.id.textView5).visibility = android.view.View.VISIBLE
        }
        val btntomat = findViewById<Button>(R.id.button8)
        val btnvitlok = findViewById<Button>(R.id.button10)
        val btncaprese= findViewById<Button>(R.id.button11)
        val btnchamp = findViewById<Button>(R.id.button12)

        val fragTomatsoppa = findViewById<FragmentContainerView>(R.id.Tomatsoppa)
        val fragCaprese = findViewById<FragmentContainerView>(R.id.Caprese)
        val fragvitlaksbrod = findViewById<FragmentContainerView>(R.id.Vitlok)
        val fragChampinjoner = findViewById<FragmentContainerView>(R.id.Champinjoners)
        val back: Button = findViewById<Button>(R.id.button2)

        back.setOnClickListener {
            val intent = Intent(this, ReceptActivity::class.java)
            startActivity(intent)
        }

        btntomat.setOnClickListener {
            fragTomatsoppa.visibility = View.VISIBLE
        }

        btnchamp.setOnClickListener {
            fragChampinjoner.visibility = View.VISIBLE
        }

        btnvitlok.setOnClickListener {
            fragvitlaksbrod.visibility = View.VISIBLE
        }

        btncaprese.setOnClickListener {
            fragCaprese.visibility = View.VISIBLE
        }

    }


}