package com.example.caa_app.Home.Pertemuan10

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.caa_app.R

class MenuCategoryFragment : Fragment() {

    private var category: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        category = arguments?.getString(ARG_CATEGORY)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_menu_category, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        // MENERAPKAN MODE GRID VERTIKAL DENGAN 2 KOLOM
        recyclerView.layoutManager =
            GridLayoutManager(requireContext(), 2) // <--- KUNCI UTAMANYA DI SINI

        // Dummy Data & filter (tetap sama, cuma data gambar-nya diubah jadi URL)
        val allItems = getDummyData()
        val filteredItems = allItems.filter { it.category == category }

        val adapter = MenuAdapter(filteredItems)
        recyclerView.adapter = adapter

        return view
    }

    private fun getDummyData(): List<HukumItem> {
        return listOf(

            // === KATEGORI PELAYANAN ===
            HukumItem("Pengaduan Pelayanan Publik", "Laporkan pelayanan publik yang tidak sesuai", "https://picsum.photos/seed/service1/400/300", "Pelayanan"),
            HukumItem("Konsultasi Hukum", "Layanan konsultasi hukum bagi masyarakat", "https://picsum.photos/seed/service2/400/300", "Pelayanan"),
            HukumItem("Informasi Bantuan Hukum", "Panduan memperoleh bantuan hukum gratis", "https://picsum.photos/seed/service3/400/300", "Pelayanan"),
            HukumItem("Pelaporan Sengketa", "Ajukan laporan sengketa pelayanan publik", "https://picsum.photos/seed/service4/400/300", "Pelayanan"),
            HukumItem("Layanan Pengaduan Online", "Sampaikan keluhan secara digital", "https://picsum.photos/seed/service5/400/300", "Pelayanan"),
            HukumItem("Jadwal Konsultasi", "Informasi jadwal konsultasi hukum", "https://picsum.photos/seed/service6/400/300", "Pelayanan"),
            HukumItem("Pendampingan Masyarakat", "Pendampingan hukum bagi masyarakat", "https://picsum.photos/seed/service7/400/300", "Pelayanan"),
            HukumItem("Layanan Mediasi", "Fasilitasi penyelesaian sengketa", "https://picsum.photos/seed/service8/400/300", "Pelayanan"),
            HukumItem("Hak Pelayanan Publik", "Informasi hak masyarakat dalam pelayanan", "https://picsum.photos/seed/service9/400/300", "Pelayanan"),
            HukumItem("Kewajiban Instansi", "Informasi kewajiban penyelenggara layanan", "https://picsum.photos/seed/service10/400/300", "Pelayanan"),

            // === KATEGORI DOKUMEN ===
            HukumItem("Undang-Undang Pelayanan Publik", "Dokumen UU No. 25 Tahun 2009", "https://picsum.photos/seed/document1/400/300", "Dokumen"),
            HukumItem("Peraturan Pemerintah", "Kumpulan peraturan pemerintah terbaru", "https://picsum.photos/seed/document2/400/300", "Dokumen"),
            HukumItem("Peraturan Daerah", "Dokumen Perda terkait pelayanan", "https://picsum.photos/seed/document3/400/300", "Dokumen"),
            HukumItem("Standar Operasional Prosedur", "SOP pelayanan publik", "https://picsum.photos/seed/document4/400/300", "Dokumen"),
            HukumItem("Formulir Pengaduan", "Template formulir pengaduan masyarakat", "https://picsum.photos/seed/document5/400/300", "Dokumen"),
            HukumItem("Panduan Pelayanan", "Dokumen panduan pelayanan masyarakat", "https://picsum.photos/seed/document6/400/300", "Dokumen"),
            HukumItem("Surat Edaran", "Informasi surat edaran terbaru", "https://picsum.photos/seed/document7/400/300", "Dokumen"),
            HukumItem("Peraturan Menteri", "Dokumen peraturan kementerian", "https://picsum.photos/seed/document8/400/300", "Dokumen"),
            HukumItem("Keputusan Kepala Daerah", "Kumpulan keputusan resmi", "https://picsum.photos/seed/document9/400/300", "Dokumen"),
            HukumItem("Dokumen Kebijakan", "Dokumen kebijakan pelayanan publik", "https://picsum.photos/seed/document10/400/300", "Dokumen"),

            // === KATEGORI BERKAS ===
            HukumItem("Berkas Pengaduan", "Status berkas pengaduan masyarakat", "https://picsum.photos/seed/file1/400/300", "Berkas"),
            HukumItem("Berkas Konsultasi", "Riwayat konsultasi hukum", "https://picsum.photos/seed/file2/400/300", "Berkas"),
            HukumItem("Surat Permohonan", "Berkas permohonan layanan hukum", "https://picsum.photos/seed/file3/400/300", "Berkas"),
            HukumItem("Surat Kuasa", "Dokumen surat kuasa hukum", "https://picsum.photos/seed/file4/400/300", "Berkas"),
            HukumItem("Identitas Pelapor", "Berkas identitas masyarakat", "https://picsum.photos/seed/file5/400/300", "Berkas"),
            HukumItem("Lampiran Bukti", "Unggah bukti pendukung pengaduan", "https://picsum.photos/seed/file6/400/300", "Berkas"),
            HukumItem("Status Verifikasi", "Informasi verifikasi berkas", "https://picsum.photos/seed/file7/400/300", "Berkas"),
            HukumItem("Riwayat Pengajuan", "Daftar seluruh pengajuan", "https://picsum.photos/seed/file8/400/300", "Berkas"),
            HukumItem("Arsip Berkas", "Penyimpanan dokumen digital", "https://picsum.photos/seed/file9/400/300", "Berkas"),
            HukumItem("Berkas Selesai", "Dokumen yang telah diproses", "https://picsum.photos/seed/file10/400/300", "Berkas")
        )
    }

    companion object {
        private const val ARG_CATEGORY = "category"

        fun newInstance(category: String) = MenuCategoryFragment().apply {
            arguments = Bundle().apply {
                putString(ARG_CATEGORY, category)
            }
        }
    }
}