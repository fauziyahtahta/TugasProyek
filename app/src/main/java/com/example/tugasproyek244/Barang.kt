package com.example.tugasproyek244

data class Barang(
    var id: String = "",
    var namaBarang: String = "",  // <-- Tambahan baru
    var waktu: String = "",       // <-- Tambahan baru
    var lokasi: String = "",      // <-- Ini yang tadinya 'keterangan'
    var gambarUrl: String = ""
)