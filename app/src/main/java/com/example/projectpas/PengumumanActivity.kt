package com.example.projectpas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView

class PengumumanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pengunguman)

        // Tombol back
        val back = findViewById<ImageView>(R.id.btnBack)
        back.setOnClickListener {
            finish() // kembali ke halaman sebelumnya
        }
    }
}
