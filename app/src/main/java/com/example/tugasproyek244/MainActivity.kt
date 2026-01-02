package com.example.tugasproyek244

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- 1. SETUP TOMBOL TENGAH (FAB) ---
        val fab: FloatingActionButton = findViewById(R.id.fab)
        fab.setOnClickListener {
            val intent = Intent(this, AmbilGambarActivity::class.java)
            startActivity(intent)
        }

        // --- 2. SETUP MENU BAWAH ---
        val bottomNav: BottomNavigationView = findViewById(R.id.bottom_navigation)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                // --- BERANDA ---
                R.id.navigation_home -> {
                    loadFragment(BerandaFragment())
                    true
                }

                // --- BARANG ---
                R.id.navigation_barang -> {
                    loadFragment(BarangFragment())
                    true
                }

                // --- PESAN ---
                R.id.navigation_pesan -> {
                    Toast.makeText(this, "Fitur Pesan menyusul ya! 🚀", Toast.LENGTH_SHORT).show()
                    // Jika ingin tetap di halaman sebelumnya, biarkan false.
                    // Jika ingin buat fragment pesan nanti, ubah ke loadFragment dan return true.
                    false
                }

                // --- AKUN (PERBAIKAN DI SINI) ---
                R.id.navigation_profile -> {
                    // Panggil ProfileFragment agar tampilan profil muncul
                    loadFragment(ProfileFragment())
                    // Return true agar item menu terlihat terpilih/aktif
                    true
                }

                else -> false
            }
        }

        // --- 3. TAMPILAN AWAL ---
        if (savedInstanceState == null) {
            loadFragment(BerandaFragment())
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}