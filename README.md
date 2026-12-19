# Pemrograman2-25183207041-Studi-Kasus2
# Studi Kasus 2 – Interface: Sistem Pembayaran Kantin

**Nama:** [Nyidia Mariska Arizona Ashari]  
**NIM:** [25183207041]  
**Kelas:** [PTI - 3A]

## Deskripsi
Program Java berbasis console untuk memproses pembayaran kantin menggunakan dua metode, yaitu tunai dan e-wallet. Program menerapkan interface `Pembayaran` menggunakan keyword `implements`. Studi kasus ini berdiri sendiri dan tidak menggunakan `extends`.

## Class dan Interface
- `Pembayaran`: interface yang memiliki method `void bayar(int jumlah)`.
- `Tunai`: implements `Pembayaran` dan menampilkan pesan pembayaran tunai beserta jumlahnya.
- `EWallet`: implements `Pembayaran` dan menampilkan pesan pembayaran e-wallet beserta jumlahnya.
- `Main`: membuat objek `Tunai` dan `EWallet` dengan tipe referensi `Pembayaran`, kemudian memanggil method `bayar()`.

## Pertanyaan Analisis

### 1. Apa fungsi interface Pembayaran pada program ini?
Interface `Pembayaran` berfungsi sebagai aturan atau kontrak yang harus diterapkan oleh class yang mengimplementasikannya. Dalam program ini, `Tunai` dan `EWallet` harus menyediakan method `bayar(int jumlah)`. Dengan begitu, kedua metode pembayaran memiliki method yang sama, tetapi masing-masing dapat menampilkan proses pembayaran sesuai jenisnya.

### 2. Apa yang terjadi jika class Tunai tidak membuat method bayar?
Jika class `Tunai` tidak membuat implementasi method `bayar(int jumlah)`, program akan mengalami error kompilasi karena class tersebut sudah menyatakan `implements Pembayaran`, tetapi belum memenuhi method yang diwajibkan interface. Jika tidak ingin mengimplementasikan method tersebut, class harus dinyatakan abstract, tetapi ketentuan tugas meminta class `Tunai` mengimplementasikannya.

## Screenshot Output
<img width="537" height="122" alt="image" src="https://github.com/user-attachments/assets/2b3e381a-caba-4448-ae41-bdec76d04efa" />
