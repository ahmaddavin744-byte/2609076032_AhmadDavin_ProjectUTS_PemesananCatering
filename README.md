# 2609076032_AhmadDavin_ProjectUTS_PemesananCatering
Tugas pengganti UTS Algoritma dan Pemrograman 

PROGRAM APLIKASI PEMESANAN CATERING
Nama: Ahmad Davin
NIM: 2609076032
Prodi: Teknik Elektro
Studi Kasus:
Dalam usaha catering, proses pemesanan makanan dan minuman perlu dikelola dengan baik agar pelanggan dapat memilih menu, menentukan jumlah porsi, serta mengetahui total biaya yang harus dibayarkan. Namun, proses pemesanan yang masih dilakukan secara manual dapat menimbulkan beberapa kendala, seperti kesalahan pencatatan pesanan, kesulitan menghitung total harga, serta kesalahan dalam menentukan jumlah pembayaran dan kembalian. Selain itu, pengelolaan pesanan yang bertambah atau mengalami perubahan juga dapat menjadi kurang praktis jika tidak menggunakan sistem yang terstruktur.

Permasalahan tersebut menjadi dasar pengembangan aplikasi pemesanan catering sederhana berbasis konsol menggunakan bahasa pemrograman Java. Program ini menyediakan beberapa menu utama yang dapat dipilih oleh pengguna, yaitu melihat daftar menu, menambahkan pesanan, melihat pesanan, menghapus item pesanan, serta melakukan checkout dan pembayaran. Daftar menu terdiri dari enam pilihan makanan dan minuman dengan harga yang telah ditentukan. Pengguna dapat memilih menu dan memasukkan jumlah porsi yang diinginkan. Jika menu yang sama dipesan kembali, jumlah porsinya akan ditambahkan pada pesanan sebelumnya. Program juga membatasi jumlah jenis menu yang dapat disimpan sebanyak 20 item.

Pada proses pembayaran, sistem akan menghitung subtotal seluruh pesanan dan memberikan diskon sebesar 10% apabila subtotal mencapai Rp500.000. Pengguna juga dapat memilih jenis pengiriman, yaitu mengambil pesanan sendiri tanpa biaya tambahan atau menggunakan layanan pengantaran dengan biaya Rp15.000. Setelah itu, program menghitung total pembayaran, menerima jumlah uang yang dibayarkan, memeriksa kecukupan pembayaran, serta menghitung uang kembalian. Seluruh rincian transaksi kemudian ditampilkan dalam bentuk struk pemesanan. Program ini juga dilengkapi validasi input untuk mencegah kesalahan ketika pengguna memasukkan huruf, angka di luar batas, atau nilai yang tidak sesuai dengan ketentuan.

Keterbatasan program ini terletak pada sistem yang masih berbasis konsol, belum menggunakan basis data untuk menyimpan riwayat transaksi, serta belum menyediakan fitur pengelolaan menu dan harga secara langsung oleh pengguna. Data pesanan juga hanya disimpan sementara selama program berjalan. Meskipun demikian, aplikasi ini diharapkan dapat membantu memahami proses pemesanan catering secara lebih terstruktur sekaligus menerapkan konsep dasar pemrograman Java, seperti variabel, array, percabangan, perulangan, fungsi, dan validasi input.

Latar Belakang
Usaha catering merupakan salah satu bidang usaha yang menyediakan makanan dan minuman untuk memenuhi kebutuhan konsumsi dalam berbagai kegiatan, seperti acara keluarga, pertemuan, kegiatan perkantoran, maupun acara lainnya. Dalam menjalankan usaha catering, proses pemesanan menjadi salah satu bagian penting karena berkaitan dengan pemilihan menu, jumlah porsi, perhitungan harga, serta proses pembayaran. Pengelolaan pesanan yang kurang terstruktur dapat menyebabkan kesalahan pencatatan, ketidaksesuaian jumlah pesanan, dan kesalahan dalam perhitungan biaya yang harus dibayarkan oleh pelanggan.

Dalam proses pemesanan secara manual, pelanggan harus memilih menu, menentukan jumlah porsi, kemudian menghitung total harga dari setiap makanan dan minuman yang dipesan. Apabila terdapat perubahan pesanan, seperti penambahan atau penghapusan menu, perhitungan harus dilakukan kembali. Selain itu, pemberian diskon, penambahan biaya pengiriman, serta perhitungan uang kembalian juga memerlukan ketelitian agar tidak terjadi kesalahan transaksi. Oleh karena itu, diperlukan sebuah sistem sederhana yang dapat membantu mengelola proses pemesanan dan pembayaran secara lebih praktis.

Berdasarkan permasalahan tersebut, dikembangkan sebuah program Aplikasi Pemesanan Catering menggunakan bahasa pemrograman Java dengan sistem berbasis konsol. Program ini menyediakan beberapa fitur utama, yaitu menampilkan daftar menu dan harga, menambahkan pesanan, melihat rincian pesanan, menghapus item pesanan, serta melakukan checkout dan pembayaran. Pengguna dapat memilih makanan atau minuman yang tersedia, memasukkan jumlah porsi, dan menambahkan pesanan tanpa harus mengulang pencatatan apabila memilih menu yang sama. Program juga menyediakan batas maksimal sebanyak 20 jenis menu dalam satu daftar pesanan.

Selain pengelolaan pesanan, program ini dilengkapi dengan sistem perhitungan otomatis untuk menentukan subtotal, diskon sebesar 10% apabila subtotal mencapai Rp500.000, serta biaya pengiriman sebesar Rp15.000 apabila pelanggan memilih layanan pengantaran. Program kemudian menghitung total pembayaran, memeriksa apakah uang yang diberikan sudah mencukupi, menghitung kembalian, dan menampilkan struk yang berisi seluruh rincian transaksi. Untuk menjaga kelancaran proses, diterapkan pula validasi input agar program dapat menangani kesalahan masukan, seperti huruf, angka di luar rentang yang ditentukan, maupun nilai yang tidak sesuai.

Melalui pengembangan aplikasi ini, diharapkan proses pemesanan catering dapat dipahami dan dikelola secara lebih terstruktur. Selain memberikan gambaran mengenai penerapan sistem pemesanan sederhana, program ini juga menjadi sarana penerapan konsep dasar pemrograman Java, khususnya penggunaan variabel, array, percabangan, perulangan, fungsi atau method, serta pengolahan dan validasi data. Dengan demikian, program ini dapat menjadi contoh penerapan algoritma dan pemrograman dalam menyelesaikan permasalahan sederhana yang berkaitan dengan kegiatan pemesanan dan transaksi.

Algoritma:
1.	Mulai.
2.	Inisialisasi data menu, harga, dan pesanan.
3.	Tampilkan menu utama.
4.	Masukkan pilihan menu.
5.	Periksa pilihan yang dimasukkan.
6.	Jika memilih 1, tampilkan daftar menu dan harga.
7.	Jika memilih 2, tampilkan daftar menu catering.
8.	Masukkan kode menu yang ingin dipesan.
9.	Masukkan jumlah porsi.
10.	Periksa apakah menu sudah ada dalam pesanan.
11.	Jika sudah ada, tambahkan jumlah porsinya.
12.	Jika belum ada, simpan menu ke daftar pesanan.
13.	Jika memilih 3, periksa daftar pesanan.
14.	Tampilkan menu, jumlah porsi, dan subtotal.
15.	Jika memilih 4, periksa apakah pesanan tersedia.
16.	Masukkan nomor item yang ingin dihapus.
17.	Hapus item dan perbarui daftar pesanan.
18.	Jika memilih 5, periksa apakah pesanan tersedia.
19.	Hitung subtotal seluruh pesanan.
20.	Periksa apakah subtotal mencapai Rp500.000.
21.	Berikan diskon 10% jika memenuhi syarat.
22.	Pilih jenis pengiriman dan tentukan biayanya.
23.	Hitung total pembayaran.
24.	Masukkan uang pembayaran dan hitung kembalian.
25.	Cetak struk dan kosongkan daftar pesanan.
26.	Kembali ke menu utama jika program belum selesai.
27.	Jika memilih 0, tampilkan pesan terima kasih.
28.	Selesai.

<img width="886" height="631" alt="image" src="https://github.com/user-attachments/assets/d86642ff-b4b9-4756-a2f1-d736a4daab80" />

