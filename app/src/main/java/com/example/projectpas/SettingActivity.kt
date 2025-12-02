package com.example.projectpas

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity
import com.example.projectpas.LandingActivity
import com.example.projectpas.MainActivity
import com.example.projectpas.MapActivity
import com.example.projectpas.OrderActivity
import com.example.projectpas.R

class SettingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setting)

        val switchNotif = findViewById<Switch>(R.id.switchOrderNotif)

        switchNotif.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Aktifkan notifikasi
            } else {
                // Nonaktifkan notifikasi
            }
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

        val btnChat = findViewById<LinearLayout>(R.id.btnChat)
        btnChat.setOnClickListener{
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}
