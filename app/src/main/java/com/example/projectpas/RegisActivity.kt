package com.example.projectpas

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class RegisActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register) // ganti dengan nama layout kamu

        // bind views
        val etNama = findViewById<EditText>(R.id.etNama)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etKtp = findViewById<EditText>(R.id.etKtp)
        val etAlamat = findViewById<EditText>(R.id.etAlamat)
        val etSim = findViewById<EditText>(R.id.etSim)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val noHp = etKtp.text.toString().trim()
            val alamat = etAlamat.text.toString().trim()
            val sim = etSim.text.toString().trim()

            when {
                nama.isEmpty() -> { etNama.error = "Nama harus diisi"; etNama.requestFocus(); return@setOnClickListener }
                email.isEmpty() -> { etEmail.error = "Email harus diisi"; etEmail.requestFocus(); return@setOnClickListener }
                password.isEmpty() -> { etPassword.error = "Password harus diisi"; etPassword.requestFocus(); return@setOnClickListener }
                noHp.isEmpty() -> { etKtp.error = "Nomor KTP harus diisi"; etKtp.requestFocus(); return@setOnClickListener }
                alamat.isEmpty() -> { etAlamat.error = "Alamat harus diisi"; etAlamat.requestFocus(); return@setOnClickListener }
                sim.isEmpty() -> { etAlamat.error = "SIM harus diisi"; etAlamat.requestFocus(); return@setOnClickListener }
                else -> {
                    Toast.makeText(this, "Pendaftaran Berhasil!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
            }
        }
    }
}
