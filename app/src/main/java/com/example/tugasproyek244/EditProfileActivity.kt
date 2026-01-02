package com.example.tugasproyek244

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        // Inisialisasi EditText untuk Nama dan Email
        val etNama = findViewById<EditText>(R.id.et_edit_nama)
        val etEmail = findViewById<EditText>(R.id.et_edit_email)
        val btnSimpan = findViewById<Button>(R.id.btn_simpan_perubahan)

        btnSimpan.setOnClickListener {
            val namaBaru = etNama.text.toString()
            val emailBaru = etEmail.text.toString()

            if (namaBaru.isNotEmpty() && emailBaru.isNotEmpty()) {
                // Simpan kedua data ke SharedPreferences
                val sharedPref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
                val editor = sharedPref.edit()
                editor.putString("nama_key", namaBaru)
                editor.putString("email_key", emailBaru)
                editor.apply()

                Toast.makeText(this, "Data Berhasil Diperbarui!", Toast.LENGTH_SHORT).show()
                finish() // Kembali ke ProfileFragment
            } else {
                Toast.makeText(this, "Nama dan Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }
}