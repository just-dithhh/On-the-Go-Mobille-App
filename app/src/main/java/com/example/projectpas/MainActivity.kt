package com.example.projectpas

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout
import com.example.projectpas.SettingActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chat)

        // INSETS


        // EVENT KLIK UNTUK BUKA PENGUMUMAN
        val btnPengumuman = findViewById<LinearLayout>(R.id.btnPengumuman)

        btnPengumuman.setOnClickListener {
            val intent = Intent(this, PengumumanActivity::class.java)
            startActivity(intent)
        }

        val btnProses = findViewById<LinearLayout>(R.id.btnProses)

        btnProses.setOnClickListener {
            val intent = Intent(this, LandingActivity::class.java)
            startActivity(intent)
        }

        val btnMap = findViewById<LinearLayout>(R.id.btnMap)

        btnMap.setOnClickListener {
            val intent = Intent(this, MapActivity::class.java)
            startActivity(intent)
        }

        val btnOrder = findViewById<LinearLayout>(R.id.btnOrder)

        btnOrder.setOnClickListener {
            val intent = Intent(this, OrderActivity::class.java)
            startActivity(intent)
        }

        val btnSetting = findViewById<LinearLayout>(R.id.btnSetting)

        btnSetting.setOnClickListener {
            val intent = Intent(this, SettingActivity::class.java)
            startActivity(intent)
        }

    }
}
