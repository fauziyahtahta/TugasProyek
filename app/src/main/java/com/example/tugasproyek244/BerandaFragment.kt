package com.example.tugasproyek244

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
// Import FloatingActionButton udah gak kepake, dihapus aja biar bersih
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class BerandaFragment : Fragment() {

    private lateinit var rvBarangHariIni: RecyclerView
    private lateinit var rvBarangTemuan: RecyclerView
    private val listBarangFirebase = ArrayList<Barang>()
    private lateinit var barangVerticalAdapter: BarangVerticalAdapter
    private lateinit var barangHorizontalAdapter: BarangHorizontalAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Sambungin sama layout fragment_beranda.xml
        return inflater.inflate(R.layout.fragment_beranda, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Kita cuma butuh RecyclerView aja sekarang
        rvBarangTemuan = view.findViewById(R.id.rv_barang_temuan)
        rvBarangHariIni = view.findViewById(R.id.rv_hari_ini)

        // --- BAGIAN TOMBOL FAB SUDAH DIHAPUS DARI SINI ---
        // Karena tombolnya sekarang diurus sama MainActivity

        // Setup RecyclerView Vertical
        rvBarangTemuan.setHasFixedSize(true)
        rvBarangTemuan.layoutManager = LinearLayoutManager(requireContext())
        barangVerticalAdapter = BarangVerticalAdapter(listBarangFirebase)
        rvBarangTemuan.adapter = barangVerticalAdapter

        // Setup RecyclerView Horizontal
        rvBarangHariIni.setHasFixedSize(true)
        rvBarangHariIni.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        barangHorizontalAdapter = BarangHorizontalAdapter(listBarangFirebase)
        rvBarangHariIni.adapter = barangHorizontalAdapter

        // Ambil Data Firebase
        ambilDataFirebase()
    }

    private fun ambilDataFirebase() {
        val ref = FirebaseDatabase.getInstance().getReference("daftar_barang")

        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (!isAdded) return // Cek biar gak crash kalo fragment udah ditutup

                listBarangFirebase.clear()
                for (childSnapshot in snapshot.children) {
                    val barang = childSnapshot.getValue(Barang::class.java)
                    if (barang != null) {
                        listBarangFirebase.add(0, barang)
                    }
                }
                barangVerticalAdapter.notifyDataSetChanged()
                barangHorizontalAdapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                if (isAdded) {
                    Toast.makeText(requireContext(), "Gagal: ${error.message}", Toast.LENGTH_SHORT).show()
                }
            }
        })
    }
}