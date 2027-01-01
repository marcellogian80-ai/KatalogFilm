package com.prares.katalogfilm.data

import com.prares.katalogfilm.model.Film

// Poster contoh disimpan di app/src/main/assets/posters (dipakai mulai Modul 6).
private fun poster(name: String) = "file:///android_asset/posters/$name.jpg"

/** Data contoh. Judul, sinopsis, dan rating adalah karangan. */
val sampleFilms = listOf(
    Film(
        "F001", "Senja di Pelabuhan", "Drama", 112, 2024, 8.4,
        "Seorang juru mudi pulang ke kota kecilnya setelah sepuluh tahun melaut. Ia harus memilih antara kapal warisan ayahnya dan keluarga yang dulu ia tinggalkan.",
        poster("senja_di_pelabuhan")
    ),
    Film(
        "F002", "Robot Penjaga Kota", "Fiksi Ilmiah", 128, 2026, 8.9,
        "Robot patroli tua menemukan bahwa sistem yang ia lindungi diam-diam mengawasi seluruh warga. Bersama seorang teknisi muda, ia mencoba mematikannya.",
        poster("robot_penjaga_kota")
    ),
    Film(
        "F003", "Misteri Rumah Kaca", "Horor", 97, 2023, 7.6,
        "Empat mahasiswa biologi menginap di rumah kaca terbengkalai. Setiap pagi jumlah tanamannya bertambah satu, dan jumlah mereka berkurang satu.",
        poster("misteri_rumah_kaca")
    ),
    Film(
        "F004", "Kejar Paket Terakhir", "Aksi", 105, 2025, 8.1,
        "Kurir motor punya waktu dua jam untuk mengantar paket misterius melintasi kota. Masalahnya, semua orang tampaknya menginginkan isi paket itu.",
        poster("kejar_paket_terakhir")
    ),
    Film(
        "F005", "Warung Tanpa Nama", "Komedi", 94, 2022, 7.9,
        "Tiga sahabat membuka warung makan tanpa bisa memasak. Ulasan buruk mereka justru viral dan pelanggan datang berbondong-bondong.",
        poster("warung_tanpa_nama")
    ),
    Film(
        "F006", "Naga Kecil dari Merapi", "Animasi", 88, 2026, 9.0,
        "Seekor naga kecil yang takut api berteman dengan anak penjaga gunung. Keduanya harus menenangkan Merapi sebelum festival desa dimulai.",
        poster("naga_kecil_dari_merapi")
    ),
    Film(
        "F007", "Peta Pulau Hilang", "Petualangan", 118, 2021, 7.8,
        "Kakak beradik menemukan peta tua di loteng rumah nenek. Peta itu menunjukkan pulau yang hanya muncul saat air laut surut.",
        poster("peta_pulau_hilang")
    ),
    Film(
        "F008", "Penjaga Gerbang Bulan", "Fantasi", 134, 2025, 8.6,
        "Setiap seratus tahun gerbang menuju bulan terbuka selama satu malam. Penjaga baru harus memutuskan siapa yang boleh melewatinya.",
        poster("penjaga_gerbang_bulan")
    ),
    Film(
        "F009", "Surat untuk Kakek", "Drama", 101, 2023, 8.2,
        "Seorang anak menulis surat setiap minggu untuk kakeknya yang mulai pelupa. Suatu hari, surat balasan datang dari alamat yang tidak ia kenal.",
        poster("surat_untuk_kakek")
    ),
    Film(
        "F010", "Stasiun Orbit 9", "Fiksi Ilmiah", 121, 2024, 8.0,
        "Awak stasiun luar angkasa kehilangan kontak dengan Bumi. Pesan pertama yang masuk kembali ternyata dikirim oleh diri mereka sendiri.",
        poster("stasiun_orbit_9")
    )
)
