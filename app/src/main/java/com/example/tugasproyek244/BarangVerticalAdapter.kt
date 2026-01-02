package com.example.tugasproyek244

import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Base64
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class BarangVerticalAdapter(private val listBarang: ArrayList<Barang>) :
    RecyclerView.Adapter<BarangVerticalAdapter.BarangViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BarangViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_barang_vertical, parent, false)
        return BarangViewHolder(view)
    }

    override fun onBindViewHolder(holder: BarangViewHolder, position: Int) {
        val barang = listBarang[position]

        // 1. SET NAMA BARANG
        holder.tvNama.text = if (barang.namaBarang.isNotEmpty()) barang.namaBarang else "Tanpa Nama"

        // 2. SET LOKASI (Bukan Waktu)
        // Kalau user ngerasa ini isinya Waktu, berarti data di BarangFragment kebalik.
        // Tapi secara kode, ini kita suruh nampilin Lokasi.
        holder.tvLokasi.text = if (barang.lokasi.isNotEmpty()) barang.lokasi else "-"

        // 3. SET GAMBAR (LOGIC BARU BIAR GAK KOSONG)
        try {
            if (barang.gambarUrl.isNotEmpty()) {
                val imageBytes = Base64.decode(barang.gambarUrl, Base64.DEFAULT)
                val options = BitmapFactory.Options()
                options.inSampleSize = 2
                val decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size, options)
                holder.ivGambar.setImageBitmap(decodedImage)
            } else {
                // KALAU URL KOSONG, PAKE GAMBAR DEFAULT (Hijau/Android)
                holder.ivGambar.setImageResource(R.drawable.ic_launcher_background)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            // Kalau error, pake gambar default juga
            holder.ivGambar.setImageResource(R.drawable.ic_launcher_background)
        }

        // 4. KLIK -> GANTI FRAGMENT + UPDATE WARNA MENU
        holder.itemView.setOnClickListener {
            val activity = holder.itemView.context as? AppCompatActivity

            if (activity != null) {
                val fragment = DetailBarangFragment()
                val bundle = Bundle()

                // --- PERBAIKAN DATA KE DETAIL ---
                bundle.putString("nama_barang", barang.namaBarang)
                bundle.putString("waktu", barang.waktu)
                bundle.putString("lokasi", barang.lokasi)
                bundle.putString("gambar", barang.gambarUrl)
                fragment.arguments = bundle

                // Update Menu Bawah jadi Oren
                val bottomNav = activity.findViewById<BottomNavigationView>(R.id.bottom_navigation)
                if (bottomNav != null) {
                    bottomNav.selectedItemId = R.id.navigation_barang
                }

                // Pindah Layar
                activity.supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit()
            }
        }
    }

    override fun getItemCount(): Int = listBarang.size

    class BarangViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivGambar: ImageView = itemView.findViewById(R.id.id_gambar_final)
        val tvNama: TextView = itemView.findViewById(R.id.id_teks_final)
        val tvLokasi: TextView = itemView.findViewById(R.id.tv_lokasi_final) // Pastikan ID ini ada di XML item_barang_vertical
    }
}