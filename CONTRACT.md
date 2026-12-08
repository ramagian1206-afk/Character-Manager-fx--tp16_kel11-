# MVC Integration Contract — Character Manager v0.7 (Sprint #7)

**Repository:** `Character-Manager-fx--tp16_kel11-`  
**Kelompok:** 11  
**Aturan Utama:** Hanya pemilik peran yang boleh mengubah file miliknya. Perubahan titik sambung di dokumen ini harus disepakati bersama sebelum di-merge ke `main`.

---

## 1. Pembagian Peran & Hak Akses Berkas

| Peran | Nama & NIM | Branch | Berkas / Folder Milik Peran |
| :--- | :--- | :--- | :--- |
| **Model Manager** | [Nama Anggota 1] ([NIM]) | `feature/model` | `src/main/java/com/unpri/charactermanager/model/*`, `ModelCheck.java` |
| **View Manager** | [Nama Anggota 2] ([NIM]) | `feature/view` | `src/main/resources/com/unpri/charactermanager/CharacterView.fxml` |
| **Controller Manager** | [Nama Anggota 3] ([NIM]) | `feature/controller` | `pom.xml`, `CharacterManagerApp.java`, `CharacterController.java` |

*(Catatan: Sesuaikan path `com/unpri/charactermanager` dengan struktur package project Maven kelompok kalian).*

---

## 2. Kontrak Layer Model (`package model`)

Aturan bisnis tetap sama seperti v0.6. **Dilarang keras** mengimpor `javafx.*` atau `javax.swing.*` di dalam package ini.

### A. Enum `CharacterType`
Nilai konstanta yang tersedia untuk diisi ke `ComboBox` oleh Controller:
* `WARRIOR`
* `MAGE`
* `ARCHER`
* `ROGUE` *(sesuaikan dengan enum v0.6 kelompok kalian)*

### B. Class `Character`
* **Constructor:** `public Character(String name, CharacterType type, int level)`
  * Melempar `IllegalArgumentException` jika `name` null/kosong, `type` null, atau `level < 1` / `level > 99`.
* **Getter yang digunakan View/Controller:**
  * `public String getName()`
  * `public CharacterType getType()`
  * `public int getLevel()`
  * `public int getHitPoints()`
  * `public int getAttackPower()`

### C. Class `CharacterManager`
Method yang boleh dipanggil oleh `CharacterController` di Sprint #7:

| Method Signature | Return Type | Keterangan & Perilaku |
| :--- | :--- | :--- |
| `isNameTaken(String name)` | `boolean` | Mengecek apakah nama karakter sudah terdaftar (case-insensitive). |
| `addCharacter(Character c)` | `boolean` | Menambahkan karakter ke daftar. Mengembalikan `false` jika duplikat. |
| `getAllCharacters()` | `List<Character>` | Mengembalikan salinan (*defensive copy*) seluruh karakter. |
| `getTotalCharacters()` | `int` | Mengembalikan total karakter saat ini. |
| `getAverageLevel()` | `double` | Menghitung rata-rata level seluruh karakter. Mengembalikan `0.0` jika daftar kosong. |

---

## 3. Kontrak Layer View (`CharacterView.fxml`)

Struktur root menggunakan `BorderPane` yang dirancang di Scene Builder. Semua `fx:id` di bawah ini bersifat **case-sensitive** dan wajib sama persis dengan anotasi `@FXML` di `CharacterController`.

### A. Daftar `fx:id` Komponen UI

| Posisi Layout | Tipe Komponen JavaFX | `fx:id` | Keterangan Fungsi |
| :--- | :--- | :--- | :--- |
| **Left (`VBox` Form)** | `TextField` | `nameField` | Input nama karakter |
| **Left (`VBox` Form)** | `ComboBox<CharacterType>` | `typeComboBox` | Pilihan class/role karakter |
| **Left (`VBox` Form)** | `TextField` | `levelField` | Input angka level (1–99) |
| **Left (`VBox` Form)** | `Button` | `saveButton` | Tombol simpan karakter baru |
| **Left (`VBox` Form)** | `Button` | `resetButton` | Tombol bersihkan form & pesan error |
| **Left (`VBox` Form)** | `Label` | `messageLabel` | Menampilkan pesan error validasi atau status sukses |
| **Center (`ScrollPane` > `VBox`)** | `VBox` | `characterListVBox` | Container vertikal tempat kartu karakter dirender |
| **Center (`VBox` / Top)** | `Label` | `emptyStateLabel` | *(Opsional)* Pesan saat daftar karakter masih kosong |
| **Top (`HBox`)** | `CheckBox` | `filterMageCheckBox` | **Fitur Tambahan Kelompok:** Filter tampilkan hanya karakter bertipe `MAGE` |
| **Bottom (`HBox` Status)** | `Label` | `statusTotalLabel` | Menampilkan jumlah total karakter (contoh: `Total: 0`) |
| **Bottom (`HBox` Status)** | `Label` | `statusAvgLabel` | Menampilkan rata-rata level (contoh: `Rata-rata Level: 0.0`) |

### B. Daftar Event Handler (`onAction`)

| Komponen (`fx:id`) | Atribut FXML (`onAction`) | Nama Method di `CharacterController` |
| :--- | :--- | :--- |
| `saveButton` | `onAction="#handleSave"` | `@FXML private void handleSave()` |
| `resetButton` | `onAction="#handleReset"` | `@FXML private void handleReset()` |
| `filterMageCheckBox` | `onAction="#handleFilterChange"` | `@FXML private void handleFilterChange()` |

---

## 4. Kontrak Layer Controller (`CharacterController.java` & `CharacterManagerApp.java`)

1. **Injeksi Dependency:** `CharacterManagerApp` memuat `CharacterView.fxml`, mengambil instance controller lewat `loader.getController()`, lalu memanggil `controller.setManager(manager)`.
2. **Inisialisasi (`initialize()`):** Hanya mengisi opsi `typeComboBox` (`CharacterType.values()`) dan mengatur state awal UI. Pemanggilan `refreshList()` dilakukan di dalam `setManager()`, bukan `initialize()`.
3. **Alur Simpan (`handleSave()`):**
   * Membaca `nameField.getText().trim()`, `typeComboBox.getValue()`, dan `levelField.getText().trim()`.
   * Menangkap `NumberFormatException` saat parsing level dengan `Integer.parseInt()`.
   * Memanggil `manager.isNameTaken()` sebelum membuat objek `new Character(...)`.
   * Menangkap `IllegalArgumentException` dari konstruktor `Character`.
   * Jika sukses disimpan lewat `manager.addCharacter()`, bersihkan form dan panggil `refreshList()`.
4. **Alur Reset (`handleReset()`):**
   * Mengosongkan `nameField`, `levelField`, mereset pilihan `typeComboBox`, dan mengosongkan teks `messageLabel` tanpa mengubah data di `CharacterManager`.
5. **Pembaruan Tampilan (`refreshList()`):**
   * Mengosongkan `characterListVBox`, mengambil data dari `manager.getAllCharacters()`, menerapkan filter jika `filterMageCheckBox.isSelected()`, lalu merender kartu karakter.
   * Memperbarui `statusTotalLabel` dari `manager.getTotalCharacters()` dan `statusAvgLabel` dari `manager.getAverageLevel()`.