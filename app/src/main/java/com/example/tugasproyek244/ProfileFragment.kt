package com.example.tugasproyek244

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    private lateinit var tvNama: TextView
    private lateinit var tvEmail: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Pastikan layout resource ini sesuai
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inisialisasi View
        tvNama = view.findViewById(R.id.tv_nama_user)
        tvEmail = view.findViewById(R.id.tv_email_user)
        val btnEdit = view.findViewById<Button>(R.id.btn_edit_profile)
        val btnLogout = view.findViewById<Button>(R.id.btn_logout)

        // Update tampilan saat pertama kali fragmen dibuat
        updateUI()

        btnEdit.setOnClickListener {
            val intent = Intent(requireActivity(), EditProfileActivity::class.java)
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            Toast.makeText(requireContext(), "Berhasil Keluar", Toast.LENGTH_SHORT).show()
            val intent = Intent(requireActivity(), SplashActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }

    // Fungsi ini wajib ada agar data ter-refresh saat kembali dari halaman Edit
    override fun onResume() {
        super.onResume()
        updateUI()
    }

    private fun updateUI() {
        val sharedPref = requireActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        val namaTersimpan = sharedPref.getString("nama_key", "Nama Pengguna")
        val emailTersimpan = sharedPref.getString("email_key", "user@kampus.ac.id")

        tvNama.text = namaTersimpan
        tvEmail.text = emailTersimpan
    }
}