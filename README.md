# pemrograman2-25183207045-Studi-Kasus2

**Nama** : Wahyu Fadilah
**NIM**  : 25183207045
**Kelas** : PTI 3A

Cara Menjalankan
1. Pastikan JDK sudah terinstall.
2. Compile: `javac *.java`
3. Jalankan: `java Main`

Screenshot Output:

<img width="452" height="448" alt="Screenshot 2026-12-19 024300" src="https://github.com/user-attachments/assets/90e3fad7-a5b6-4ad5-acd5-bfbd67f18b09" />


Jawaban Analisis:
1. Fungsi interface Pembayaran? Sebagai kontrak/aturan: setiap metode pembayaran wajib punya method bayar(int jumlah). Dengan begitu Tunai dan EWallet bisa diperlakukan sama lewat tipe Pembayaran, tapi tiap class bebas menentukan isinya sendiri. Kalau nanti ada metode baru (misalnya transfer bank), tinggal buat class baru yang implements Pembayaran.
2. Kalau Tunai tidak membuat method bayar? Program error saat compile, karena class yang implements interface wajib mengimplementasikan semua method-nya (pesan: Tunai is not abstract and does not override abstract method bayar(int)). Satu-satunya cara lolos adalah menjadikan Tunai abstract, tapi itu berarti nggak bisa dibuat objeknya.
