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

class MatratterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_matratter)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val sharedPref = getSharedPreferences("MinaFavoriter", MODE_PRIVATE)
        if (sharedPref.getBoolean("Pasta_status", false)) {
            findViewById<android.view.View>(R.id.textView5).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Kyckling_status", false)) {
            findViewById<android.view.View>(R.id.textView6).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Korv_status", false)) {
            findViewById<android.view.View>(R.id.textView7).visibility = android.view.View.VISIBLE
        }
        if (sharedPref.getBoolean("Omelette_status", false)) {
            findViewById<android.view.View>(R.id.textView8).visibility = android.view.View.VISIBLE
        }
        val btnPasta = findViewById<Button>(R.id.button8)
        val btnkycklingOris = findViewById<Button>(R.id.button10)
        val btnkorvOpotatis= findViewById<Button>(R.id.button11)
        val btnOmelette = findViewById<Button>(R.id.button12)

        val fragkycklingOris = findViewById<FragmentContainerView>(R.id.kyckling)
        val fragPastaOtomatsas = findViewById<FragmentContainerView>(R.id.pasta)
        val fragOmelette = findViewById<FragmentContainerView>(R.id.omelette)
        val fragkorvOpotatis = findViewById<FragmentContainerView>(R.id.korv)
        val back: Button = findViewById<Button>(R.id.button2)

        back.setOnClickListener {
            val intent = Intent(this, ReceptActivity::class.java)
            startActivity(intent)
        }

        btnPasta.setOnClickListener {
            fragPastaOtomatsas.visibility = View.VISIBLE
        }

        btnkycklingOris.setOnClickListener {
            fragkycklingOris.visibility = View.VISIBLE
        }

        btnkorvOpotatis.setOnClickListener {
            fragkorvOpotatis.visibility = View.VISIBLE
        }

        btnOmelette.setOnClickListener {
            fragOmelette.visibility = View.VISIBLE
        }

    }


}