# Tantangan Segitiga: Unit Test dengan JUnit 5

Tugas kelompok mata kuliah **CAK3BAB3 Implementasi dan Pengujian Perangkat Lunak** (Minggu 12: Pengantar Pengujian & Unit Testing).

Proyek ini menguji fungsi `Segitiga.klasifikasi(a, b, c)` yang menentukan jenis segitiga dari tiga angka. Fokusnya adalah **test case**: input apa yang diuji dan expected output dari spesifikasi.

## Spesifikasi

Fungsi menerima tiga sisi `a`, `b`, `c` lalu mengembalikan salah satu hasil berikut:

| Kondisi | Output |
|---|---|
| Ada nilai 0 atau negatif | `BUKAN SEGITIGA` |
| Sisi terbesar ≥ jumlah dua sisi lain | `BUKAN SEGITIGA` |
| a = b = c | `SAMA SISI` |
| Tepat dua sisi sama | `SAMA KAKI` |
| Kuadrat sisi terbesar = jumlah kuadrat dua sisi lain | `SIKU-SIKU` |
| Selain itu (dan valid) | `SEMBARANG` |
| Input bukan angka atau jumlahnya bukan 3 | `INPUT TIDAK VALID` |

Dua kasus: (1) bilangan bulat, (2) pecahan dengan toleransi 1% (mis. 2,99; 3,01; 3,00 dianggap sama sisi).

## Asumsi

1. **Toleransi 1%**: dua sisi dianggap sama jika selisihnya ≤ 1% dari sisi yang lebih besar. Slide tidak mendefinisikan ini secara persis.
2. **`a + b = c` tepat** dianggap `BUKAN SEGITIGA`, mengikuti aturan "sisi terbesar ≥ jumlah dua sisi lain".
3. `INPUT TIDAK VALID` dipilih sendiri oleh kelompok untuk input bukan angka atau kurang dari 3 nilai, karena spesifikasi tidak menyebut outputnya.
4. **Expected output ditulis dari spesifikasi, bukan dari hasil program.** Jika ada test merah, bisa jadi class `Segitiga` yang salah.

## Struktur proyek

```
segitiga-IMPAL/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/kelompok/segitiga/
    │   └── Segitiga.java
    └── test/java/com/kelompok/segitiga/
        ├── SegitigaNormalTest.java       (Julio Chrysanto Tanlain)
        ├── SegitigaSikuPecahanTest.java  (A’ilah Nailul Fa’izah)
        ├── SegitigaInvalidTest.java      (Misael Arafian Fonataba)
        ├── SegitigaBatasTest.java        (Fathir Al Farih)
        └── SegitigaInputTest.java        (Bethari Nevyta Amaries)
```

Jangan membuat folder `src` di dalam `src`. Maven hanya membaca `src/main/java` dan `src/test/java`.

## Pembagian tugas

| Anggota | File | Cakupan |
|---|---|---|
| Julio Chrysanto Tanlain | `SegitigaNormalTest.java` | Sembarang, sama sisi, sama kaki (3 urutan) |
| A’ilah Nailul Fa’izah | `SegitigaSikuPecahanTest.java` | Siku-siku (beberapa urutan), pecahan dalam dan luar toleransi |
| Misael Arafian Fonataba | `SegitigaInvalidTest.java` | Sisi 0, sisi negatif, semua sisi 0 |
| Fathir Al Farih | `SegitigaBatasTest.java` | `a + b = c` dan `a + b < c` (3 urutan), nilai tepat di atas batas |
| Bethari Nevyta Amaries | `Segitiga.java`, `SegitigaInputTest.java`, `pom.xml`, README, laporan | Class utama, input bukan angka / kurang dari 3 nilai, integrasi |

## Prasyarat

- JDK 17 atau lebih baru
- Maven (sudah termasuk di Apache NetBeans; di VS Code pasang Extension Pack for Java)
- Internet pada build pertama untuk mengunduh dependensi

## Cara menjalankan

**Terminal** (dari folder yang berisi `pom.xml`):

```
mvn clean test
```

**Apache NetBeans**: klik kanan proyek, lalu **Clean and Build** (`Shift+F11`), kemudian **Test** (`Alt+F6`). Hasil ada di **Window > Output > Test Results**.

**VS Code**: buka ikon Testing (beaker) di sidebar lalu tekan ▶, atau jalankan `mvn clean test` di terminal.

Hasil yang diharapkan:

```
Tests run: 33, Failures: 0, Errors: 0
BUILD SUCCESS
```

## Menambah file test

1. Buat file `.java` di `src/test/java/com/kelompok/segitiga/`.
2. Baris pertama harus `package com.kelompok.segitiga;`.
3. Tambahkan import:

```java
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
```

4. Jalankan `mvn clean test`.

## Masalah umum

| Gejala | Penyebab dan solusi |
|---|---|
| `No sources to compile` / `Tests run: 0` | Folder test salah tempat (mis. `src/src/test`). Pindahkan ke `src/test/java`. |
| Error `declared package ... does not match expected package` | Sisa kompilasi lama di `target`. Jalankan `mvn clean test`. |
| `@ParameterizedTest` merah | Dependensi belum terunduh. Reload POM atau download dependencies. |
| Test tidak terdeteksi | Pastikan `maven-surefire-plugin` versi 3.x di `pom.xml`. |
| Hasil aneh setelah ganti IDE | Jangan jalankan VS Code dan NetBeans bersamaan pada folder yang sama. Hapus `target`. |

## Referensi

- G. J. Myers, C. Sandler, T. Badgett, *The Art of Software Testing*, ed. 3, Wiley, 2011, Bab 1.
- Materi kuliah W12: Pengantar Pengujian & Unit Testing, Tim Pengajar KK SCOUT.
- JUnit User Guide, docs.junit.org.
