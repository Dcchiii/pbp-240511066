# LKP 5A — Aplikasi JavaFX "Halo, JavaFX!"

Praktikum **Pertemuan 9: Konsep Event-Driven Programming & JavaFX** (Pemrograman Base Platform).
Aplikasi desktop berformulir: pengguna mengetik nama, menekan tombol **Sapa!**, lalu aplikasi menampilkan sapaan. Jika nama kosong, aplikasi menampilkan pesan kesalahan berwarna merah.

**Nama:** AHMAD RIFQI
**NIM:** 240511057

## 1. Isi Folder

```
lpk-5a/
├── pom.xml                              -> konfigurasi Maven (dependensi JavaFX dan plugin)
├── .gitignore                           -> mengecualikan target/, .idea/, dan file IDE dari Git
├── src/main/java/com/umc/
│   ├── MainApp.java                     -> aplikasi utama (Stage, Scene, layout, event handler)
│   └── Launcher.java                    -> peluncur untuk tombol Run di IntelliJ
├── screenshot/                          -> tempat 2 screenshot Anda (lihat bagian 5)
└── README.md                            -> dokumen ini
```

Nama project Maven (`artifactId`) adalah `lpk-5a-javafx` sesuai modul. Nama folder yang di-commit adalah `lpk-5a`, sesuai perintah `git add lpk-5a/` pada modul.

## 2. Persiapan

1. **Java JDK 21.** Buka terminal, ketik `java --version`. Jika muncul versi 21 (atau lebih baru), siap dipakai. JavaFX 21 membutuhkan minimal JDK 17.
2. **IntelliJ IDEA** (Community juga bisa). Maven sudah ada di dalam IntelliJ, jadi Anda **tidak perlu menginstal Maven** jika memakai Jalur A di bawah.
3. **Koneksi internet** pada saat pertama kali menjalankan, karena Maven mengunduh JavaFX.

## 3. Cara Menjalankan

### Jalur A: lewat IntelliJ IDEA (disarankan, tanpa instal Maven)

1. Ekstrak file zip sampai muncul folder `lpk-5a`.
2. Buka IntelliJ IDEA. Pilih **File > Open**, lalu pilih folder `lpk-5a` (folder yang berisi `pom.xml`). Jika ditanya, pilih **Open as Project** dan **Trust Project**.
3. Tunggu sampai bagian bawah IntelliJ selesai memuat (muncul tulisan seperti "Resolving dependencies" lalu selesai). Pada pertama kali ini JavaFX diunduh, jadi butuh internet.
4. Pastikan JDK 21 terpilih: **File > Project Structure > Project**, lalu pada **SDK** pilih JDK 21. Klik **OK**.
5. Jalankan aplikasi dengan **salah satu** cara berikut:
   - **Cara 1 (paling mudah):** di panel kiri, buka `src/main/java/com/umc`, klik kanan `Launcher.java`, lalu pilih **Run 'Launcher.main()'**.
   - **Cara 2 (sesuai modul):** buka panel **Maven** di sisi kanan (atau **View > Tool Windows > Maven**). Buka **lpk-5a-javafx > Plugins > javafx**, lalu klik dua kali **javafx:run**.
6. Jendela **Halo JavaFX** akan muncul.

### Jalur B: lewat terminal (perintah di modul)

Jalur ini hanya bisa dipakai jika Maven sudah terpasang di komputer dan `mvn -v` berjalan.

```bash
cd lpk-5a
mvn clean javafx:run
```

**Jika Maven belum terpasang:** gunakan Jalur A, atau instal Maven dari maven.apache.org (unduh Binary zip, ekstrak, lalu tambahkan folder `bin`-nya ke PATH dan pastikan variabel `JAVA_HOME` mengarah ke JDK).

## 4. Penjelasan Kode

### Struktur JavaFX (Stage, Scene, Node)

| Konsep | Pada kode | Penjelasan |
|---|---|---|
| **Stage** | `Stage stage` pada `start()` | Jendela aplikasi. Diberi judul "Halo JavaFX" dan ditampilkan dengan `stage.show()` |
| **Scene** | `new Scene(root, 400, 320)` | Isi jendela berukuran 400 x 320 |
| **Node** | `Label`, `TextField`, `Button` | Elemen tampilan: judul, label nama, kolom input, tombol, dan label hasil |
| **Layout** | `VBox root = new VBox(12)` | Menyusun elemen secara vertikal dengan jarak 12 px, padding 24, dan rata tengah |

### Event-Driven Programming

| Komponen EDP | Pada kode |
|---|---|
| Event Source | `tombolSapa` (Button) dan `inputNama` (TextField) |
| Event Object | `ActionEvent e` |
| Event Handler | lambda `e -> sapa(inputNama, hasil)` |
| Response | teks dan warna `hasil` berubah |

Alurnya: **klik tombol, lalu event ActionEvent dibuat, lalu handler berjalan, lalu label hasil berubah.**

### Validasi
Pada method `sapa()`: nama diambil dengan `getText().trim()`. Jika hasilnya kosong (termasuk jika hanya berisi spasi), tampil **"Nama tidak boleh kosong!"** berwarna **merah**. Jika terisi, tampil **"Halo, [nama]! Selamat datang di JavaFX."** berwarna **biru**.

## 5. Cara Menguji dan Mengambil 2 Screenshot

Jalankan aplikasi (bagian 3), lalu lakukan dua skenario berikut.

**Skenario 1: input kosong**
1. Biarkan kolom nama kosong.
2. Klik tombol **Sapa!**.
3. Pesan merah **"Nama tidak boleh kosong!"** harus muncul.
4. Ambil screenshot jendela aplikasi (tekan `Alt + PrintScreen`, atau `Windows + Shift + S` lalu potret jendelanya). Simpan sebagai **`screenshot/01-nama-kosong.png`**.

**Skenario 2: input valid**
1. Ketik `Budi` di kolom nama.
2. Klik tombol **Sapa!**.
3. Sapaan biru **"Halo, Budi! Selamat datang di JavaFX."** harus muncul.
4. Ambil screenshot jendela aplikasi. Simpan sebagai **`screenshot/02-nama-valid.png`**.

Tips: pastikan seluruh jendela aplikasi terlihat, termasuk judul jendela dan pesan hasilnya. Anda boleh memakai nama Anda sendiri pada skenario 2.

## 6. Perbaikan di Luar Contoh Modul

1. **`pom.xml` dilengkapi.** Ditambahkan `<properties>` (Java 21, UTF-8), `groupId`, `artifactId`, `version`, dan versi `maven-compiler-plugin` yang dikunci. Pada modul hanya ada potongan dependensi dan plugin.
2. **Kelas `Launcher`.** `MainApp` yang langsung `extends Application` bisa gagal dijalankan dari tombol Run IntelliJ dengan pesan `JavaFX runtime components are missing`. `Launcher` tidak `extends Application`, sehingga bisa dijalankan langsung.
3. **Kode ditulis ulang tanpa baris terpotong.** Pada PDF modul, beberapa string terputus ke baris baru (misalnya `"...Selamat datang di` lalu `JavaFX."`). Jika disalin mentah-mentah, kode tidak bisa dikompilasi.
4. **Logika dipisah ke method `sapa()`** dan gaya warna disimpan dalam konstanta `GAYA_SUKSES` dan `GAYA_ERROR`, sehingga tidak ada kode yang berulang.
5. **Tombol Enter.** Menekan Enter di kolom nama juga menjalankan sapaan.
6. **Nama panjang rapi.** Label hasil memakai `wrapText` dan `maxWidth`, sehingga nama yang panjang turun ke baris berikutnya dan tidak terpotong. Teks tetap terpusat.

Perilaku inti (pesan, warna, ukuran jendela, dan layout) tetap sama dengan modul.

## 7. Masalah Umum dan Solusinya

| Masalah | Penyebab dan solusi |
|---|---|
| `JavaFX runtime components are missing` | `MainApp` dijalankan langsung. Jalankan **`Launcher`** (Cara 1), atau pakai **javafx:run** (Cara 2). |
| `release version 21 not supported` atau `invalid target release` | JDK yang dipakai bukan 21. Atur **File > Project Structure > Project > SDK** ke JDK 21. Atur juga **Settings > Build, Execution, Deployment > Build Tools > Maven > Runner > JRE** ke JDK 21. |
| `mvn` tidak dikenali di terminal | Maven belum terpasang atau belum masuk PATH. Gunakan Jalur A (IntelliJ). |
| Gagal mengunduh dependensi (`Could not transfer artifact`) | Koneksi internet bermasalah. Periksa koneksi, lalu klik tombol **Reload All Maven Projects** (ikon refresh di panel Maven). |
| Kode merah-merah di IntelliJ (`javafx` tidak dikenali) | Maven belum selesai memuat. Klik **Reload All Maven Projects** di panel Maven. |
| `Unsupported major.minor version` | Versi Java yang menjalankan Maven lebih lama dari yang dibutuhkan. Samakan JDK seperti pada baris kedua. |

## 8. Yang Sudah dan Belum Saya Uji

**Sudah diuji:**
- Seluruh kode dikompilasi dan dijalankan dengan JavaFX pada layar virtual. Perilakunya diperiksa secara otomatis: judul jendela, ukuran scene, layout VBox, input kosong, input hanya spasi, input valid, spasi di awal dan akhir nama dibuang, pergantian warna merah dan biru, tombol Enter, dan nama panjang. **16 dari 16 pemeriksaan lulus.**
- Tampilan diperiksa secara visual: judul, label, input, tombol, dan hasil terpusat dan rapi.
- `pom.xml` lolos validasi struktur Maven (`mvn validate`).

**Belum bisa diuji:**
- Perintah `mvn clean javafx:run` secara penuh. Lingkungan pengujian saya tidak dapat mengunduh JavaFX 21 dari Maven Central, dan pengujian memakai JavaFX versi 11 dengan API yang sama. Jadi pengunduhan dependensi dan jalannya build Maven di komputer Anda adalah yang pertama kali dijalankan. Jika ada galat, lihat bagian 7.

## 9. Mengumpulkan Tugas (Git)

Setelah kedua screenshot tersimpan di folder `screenshot/`, jalankan dari folder induk repository:

```bash
git add lpk-5a/
git commit -m "LKP 5A: Aplikasi JavaFX form sapaan"
git push
```

Folder `target/` (hasil build) otomatis tidak ikut karena sudah ada di `.gitignore`.

## 10. Checklist Rubrik

| Kriteria | Bobot | Sudah dipenuhi lewat |
|---|---|---|
| Struktur JavaFX | 30 | `Stage`, `Scene`, dan `Node` pada `MainApp.start()` |
| Layout VBox dan styling | 20 | `VBox(12)` dengan padding 24, rata tengah, dan gaya label |
| Event handler | 30 | `setOnAction` pada tombol (dan Enter) memanggil `sapa()` |
| Validasi input | 20 | Nama kosong menghasilkan pesan merah, nama terisi menghasilkan sapaan biru; **2 screenshot Anda ambil sendiri** (bagian 5) |
