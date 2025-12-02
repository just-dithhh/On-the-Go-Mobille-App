package com.example.projectpas

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout
import com.example.projectpas.SettingActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.list_item_order_summary)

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

        // Data kategori order
        val kategoriList = listOf(
            OrderItem("Paling Dekat", 10),
            OrderItem("Antar Kota", 2),
            OrderItem("Pinggiran Kota", 1),
            OrderItem("Bike", 5),
            OrderItem("Cleaning", 0),
            OrderItem("Delivery", 1),
            OrderItem("Food & Shop", 9),
            OrderItem("Order diselesaikan", 11)
        )

        // Data kecamatan
        val kecamatanList = listOf(
            OrderItem("Payung Sekaki", 10),
            OrderItem("Sukajadi", 2),
            OrderItem("Lima Puluh", 1),
            OrderItem("Bukit Raya", 5),
            OrderItem("Sail", 0),
            OrderItem("Tenayan Raya", 12),
            OrderItem("Rumbai", 9),
            OrderItem("Tampan", 11)
        )

        val rvKategori = findViewById<RecyclerView>(R.id.rvKategori)
        val rvKecamatan = findViewById<RecyclerView>(R.id.rvKecamatan)

        rvKategori.layoutManager = LinearLayoutManager(this)
        rvKategori.adapter = OrderAdapter(kategoriList)

        rvKecamatan.layoutManager = LinearLayoutManager(this)
        rvKecamatan.adapter = OrderAdapter(kecamatanList)

    }
}