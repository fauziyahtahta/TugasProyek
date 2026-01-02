package com.example.tugasproyek244

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class BarangFragment : Fragment() {

    // Kita bikin variabel buat Adapter biar bisa di-update nanti
    private lateinit var adapter: BarangVerticalAdapter
    private val listBarang = ArrayList<Barang>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_barang, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvBarang: RecyclerView = view.findViewById(R.id.rv_semua_barang)

        // 1. SIAPIN ADAPTER KOSONG DULU
        adapter = BarangVerticalAdapter(listBarang)
        rvBarang.adapter = adapter
        rvBarang.layoutManager = LinearLayoutManager(context)

        // 2. PANGGIL DATA DARI FIREBASE (Ini Kuncinya!)
        ambilDataDariFirebase()
    }

    private fun ambilDataDariFirebase() {
        // Konek ke "daftar_barang" di Firebase
        val databaseRef = FirebaseDatabase.getInstance().getReference("daftar_barang")

        // Pasang "CCTV" (Listener) buat pantau data
        databaseRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // A. Kosongin list lama biar gak dobel
                listBarang.clear()

                // B. Ambil setiap barang yang ada di database
                if (snapshot.exists()) {
                    for (data in snapshot.children) {
                        // Ambil satu-satu isinya
                        val id = data.child("id").getValue(String::class.java) ?: ""
                        val nama = data.child("namaBarang").getValue(String::class.java) ?: ""
                        val waktu = data.child("waktu").getValue(String::class.java) ?: ""
                        val lokasi = data.child("lokasi").getValue(String::class.java) ?: ""
                        val gambar = data.child("gambarUrl").getValue(String::class.java) ?: ""

                        // Masukin ke list
                        val barangBaru = Barang(id, nama, waktu, lokasi, gambar)

                        // Taruh di urutan paling atas (index 0) biar yang baru nongol duluan
                        listBarang.add(0, barangBaru)
                    }
                }

                // C. Kabarin Adapter: "Woy, data baru udah siap!"
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Gagal ambil data: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}