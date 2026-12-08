# CONTRACT.md
# CHARACTER MANAGER v0.7 – MVC TEAM CONTRACT

## 1. Informasi Proyek

- Nama Proyek: Character Manager v0.7
- Mata Kuliah: Pemrograman Visual
- Kelompok: 12
- Arsitektur: Model-View-Controller (MVC)
- Teknologi: Java 17, JavaFX 21, FXML, Maven

## 2. Pembagian Tanggung Jawab

| Role | Tanggung Jawab | Branch |
|---|---|---|
| Model Manager | Mengelola data karakter dan aturan bisnis | feature/model |
| View Manager | Membuat tampilan menggunakan FXML | feature/view |
| Controller Manager | Menghubungkan View dengan Model dan menangani event | feature/controller |

Setiap anggota hanya diperbolehkan mengubah file yang menjadi tanggung jawab role masing-masing. Perubahan terhadap file anggota lain harus disampaikan melalui Pull Request atau kesepakatan kelompok.

## 3. Model Contract

Model bertanggung jawab mengelola data dan aturan bisnis aplikasi.

File Model:
- Character.java
- CharacterType.java
- CharacterManager.java

Method Model yang dapat digunakan Controller:

| Method | Fungsi |
|---|---|
| isNameTaken(String name) | Memeriksa apakah nama karakter sudah digunakan |
| addCharacter(Character character) | Menambahkan karakter |
| getAllCharacters() | Mengambil seluruh karakter |
| getTotalCharacters() | Menghitung jumlah karakter |
| getAverageLevel() | Menghitung rata-rata level karakter |

Pembuatan karakter menggunakan constructor:

`new Character(name, type, level)`

Controller dapat membaca informasi karakter melalui getter:
- getName()
- getType()
- getLevel()
- getHitPoints()
- getAttackPower()

Ketentuan Model:
1. Model tidak boleh mengimpor JavaFX.
2. Model tidak boleh mengimpor Swing.
3. Aturan bisnis tetap mengikuti proyek Swing v0.6.
4. Penambahan method hanya diperbolehkan sesuai ketentuan tugas.

## 4. View Contract

View bertanggung jawab menampilkan antarmuka aplikasi melalui file CharacterView.fxml.

Komponen FXML yang digunakan:

| fx:id | Komponen | Fungsi |
|---|---|---|
| nameField | TextField | Input nama karakter |
| levelField | TextField | Input level karakter |
| typeComboBox | ComboBox | Memilih jenis karakter |
| characterListBox | VBox | Menampilkan daftar karakter |
| messageLabel | Label | Menampilkan pesan validasi |
| totalLabel | Label | Menampilkan jumlah karakter |
| averageLabel | Label | Menampilkan rata-rata level |
| mageOnlyCheckBox | CheckBox | Menyaring karakter MAGE |

Handler yang digunakan:
- handleSave()
- handleReset()
- refreshList()

Ketentuan View:
1. Tampilan dibuat menggunakan FXML.
2. Root layout menggunakan BorderPane.
3. Form input berada di bagian kiri.
4. Daftar karakter berada di bagian tengah.
5. Informasi jumlah dan rata-rata berada di bagian bawah.
6. View tidak boleh mengelola aturan bisnis secara langsung.

## 5. Controller Contract

Controller bertugas menghubungkan View dengan Model.

File Controller:
- CharacterController.java

Tanggung jawab Controller:
1. Menginisialisasi komponen FXML melalui initialize().
2. Menerima objek CharacterManager melalui setManager().
3. Memvalidasi input pengguna.
4. Menangani tombol Save.
5. Menangani tombol Reset.
6. Memperbarui daftar karakter melalui refreshList().
7. Menampilkan jumlah karakter dan rata-rata level.
8. Menangani filter karakter MAGE.

Alur penyimpanan karakter:

1. Pengguna mengisi nama, level, dan jenis karakter.
2. Pengguna menekan tombol Save.
3. Controller memeriksa kelengkapan input.
4. Controller memeriksa format level.
5. Controller memeriksa nama duplikat.
6. Jika valid, Controller membuat objek Character.
7. Controller memanggil addCharacter() pada Model.
8. Controller menjalankan refreshList().
9. View menampilkan karakter yang berhasil ditambahkan.

## 6. Aturan Validasi

| Kondisi | Tindakan |
|---|---|
| Nama kosong | Menampilkan pesan kesalahan |
| Nama duplikat | Menolak penambahan karakter |
| Level kosong | Menampilkan pesan kesalahan |
| Level bukan angka | Menampilkan pesan kesalahan |
| Level di luar ketentuan | Menolak input sesuai aturan Model |
| Data valid | Menambahkan karakter |

Validasi dilakukan pada Controller, sedangkan aturan bisnis tetap menjadi tanggung jawab Model.

## 7. Aturan Kolaborasi Git

Setiap anggota bekerja pada branch masing-masing:

- feature/model
- feature/view
- feature/controller

Ketentuan:
1. Tidak melakukan commit langsung ke main.
2. Setiap anggota wajib membuat minimal 5 meaningful commits.
3. Setiap anggota wajib membuat minimal 2 Pull Request.
4. Pull Request harus melalui proses review.
5. Setiap anggota wajib memberikan review sesuai rotasi kelompok.
6. Merge dilakukan setelah perubahan diperiksa.
7. Tag v0.7 dibuat setelah seluruh implementasi selesai dan diuji.

## 8. Kesepakatan Akhir

Seluruh anggota kelompok menyetujui pembagian tanggung jawab, aturan penamaan komponen, method, validasi, serta prosedur kolaborasi Git yang telah ditetapkan dalam dokumen ini.

Contract ini digunakan sebagai pedoman bersama selama pengembangan Character Manager v0.7 agar integrasi Model, View, dan Controller dapat berjalan dengan baik.