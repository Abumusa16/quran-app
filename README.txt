QURAN HAFALAN LOKAL - UPDATE V7

Isi folder:
- index.html: aplikasi utama
- data/quran.json: teks Arab dan metadata 114 surat / 6.236 ayat (dipertahankan dari V6)
- fonts/: font UI dan font mushaf

Perubahan V7:
1. Kalender Hijriah menggunakan 7 kolom hari dan tepat 35 kotak tanggal (5 baris tanggal). Tanggal bulan berikutnya mengisi sisa kotak setelah bulan aktif.
2. Navigasi kalender Hijriah dapat menggunakan tombol bulan sebelumnya/berikutnya, pilihan bulan/tahun, dan usap kiri/kanan. Perbaikan konversi tahun Hijriah numerik membuat pemilihan bulan/tahun bekerja.
3. Jadwal salat tetap dimulai dari tanggal hari ini. Tanggal dapat diganti memakai pemilih tanggal (hari/bulan/tahun), tombol kiri/kanan, atau usap kiri/kanan. Perhitungan waktu salat tetap offline berdasarkan koordinat yang tersimpan.
4. Ukuran teks Arab halaman utama dan Murojaah diubah menjadi 40 px.
5. Ikon terjemahan ditambahkan pada halaman baca dan Murojaah. Terjemahan Indonesia dimuat dari AlQuran Cloud saat pertama kali diminta dan disimpan di penyimpanan perangkat agar pemakaian berikutnya dapat offline. Koneksi internet diperlukan untuk pemuatan pertama jika belum ada cache.
6. Salin ayat mengikuti status terjemahan: Arab saja jika terjemahan tidak aktif; Arab dan terjemahan jika aktif.
7. Pemilihan massal tetap menyediakan Juz, Surat, dan Ayat. Alur Ayat meminta Surat terlebih dahulu, lalu menampilkan daftar ayat pada surat itu.

Catatan pengujian:
- JavaScript diperiksa dengan node --check.
- File data Quran dipertahankan tanpa perubahan.
- Belum dilakukan pengujian langsung pada perangkat Android/WebView. Uji pada aplikasi APK sebelum dipakai sehari-hari.
