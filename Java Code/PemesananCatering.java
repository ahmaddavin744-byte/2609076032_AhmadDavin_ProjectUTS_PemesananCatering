
import java.util.Scanner;

public class PemesananCatering {

    static Scanner input = new Scanner(System.in);

    static String[] menu = {
        "Nasi Box Ayam Goreng",
        "Nasi Box Rendang",
        "Nasi Kuning Komplit",
        "Soto Ayam",
        "Puding Coklat",
        "Es Teh Manis"
    };

    static int[] harga = {25000, 35000, 28000, 22000, 8000, 5000};

    static int[] kode = new int[20];
    static int[] porsi = new int[20];
    static int jumlah = 0;

    public static void main(String[] args) {

        int pilih;

        do {
            System.out.println("\n=== PEMESANAN CATERING ===");
            System.out.println("1. Lihat menu");
            System.out.println("2. Tambah pesanan");
            System.out.println("3. Lihat pesanan");
            System.out.println("4. Hapus pesanan");
            System.out.println("5. Checkout");
            System.out.println("0. Keluar");

            pilih = bacaAngka("Pilih menu: ", 0, 5);

            switch (pilih) {
                case 1:
                    tampilkanMenu();
                    break;
                case 2:
                    tambahPesanan();
                    break;
                case 3:
                    lihatPesanan();
                    break;
                case 4:
                    hapusPesanan();
                    break;
                case 5:
                    checkout();
                    break;
                case 0:
                    System.out.println("Terima kasih.");
                    break;
            }

        } while (pilih != 0);

        input.close();
    }

    static void tampilkanMenu() {
        System.out.println("\n--- DAFTAR MENU ---");

        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i]
                    + " - " + rupiah(harga[i]));
        }
    }

    static void tambahPesanan() {

        while (true) {
            tampilkanMenu();

            int pilih = bacaAngka("Pilih menu (0 untuk selesai): ",
                    0, menu.length);

            if (pilih == 0) {
                break;
            }

            int jumlahPorsi = bacaAngka("Jumlah porsi: ", 1, 500);

            int posisi = -1;

            for (int i = 0; i < jumlah; i++) {
                if (kode[i] == pilih) {
                    posisi = i;
                    break;
                }
            }

            if (posisi != -1) {
                porsi[posisi] += jumlahPorsi;
            } else if (jumlah < 20) {
                kode[jumlah] = pilih;
                porsi[jumlah] = jumlahPorsi;
                jumlah++;
            } else {
                System.out.println("Pesanan sudah penuh.");
                break;
            }

            System.out.println("Pesanan berhasil ditambahkan.");
        }
    }

    static void lihatPesanan() {

        if (jumlah == 0) {
            System.out.println("Pesanan masih kosong.");
            return;
        }

        int subtotal = 0;

        System.out.println("\n--- PESANAN ANDA ---");

        for (int i = 0; i < jumlah; i++) {
            int total = harga[kode[i] - 1] * porsi[i];
            subtotal += total;

            System.out.println((i + 1) + ". "
                    + menu[kode[i] - 1] + " x" + porsi[i]
                    + " = " + rupiah(total));
        }

        System.out.println("Subtotal: " + rupiah(subtotal));
    }

    static void hapusPesanan() {

        if (jumlah == 0) {
            System.out.println("Pesanan masih kosong.");
            return;
        }

        lihatPesanan();

        int nomor = bacaAngka("Nomor item yang dihapus (0 batal): ",
                0, jumlah);

        if (nomor == 0) {
            System.out.println("Penghapusan dibatalkan.");
            return;
        }

        for (int i = nomor - 1; i < jumlah - 1; i++) {
            kode[i] = kode[i + 1];
            porsi[i] = porsi[i + 1];
        }

        jumlah--;

        System.out.println("Pesanan berhasil dihapus.");
    }

    static void checkout() {

        if (jumlah == 0) {
            System.out.println("Pesanan masih kosong.");
            return;
        }

        lihatPesanan();

        int subtotal = 0;

        for (int i = 0; i < jumlah; i++) {
            subtotal += harga[kode[i] - 1] * porsi[i];
        }

        int diskon = 0;

        if (subtotal >= 500000) {
            diskon = subtotal / 10;
            System.out.println("Diskon 10% diberikan.");
        }

        System.out.println("\n1. Ambil sendiri");
        System.out.println("2. Diantar");

        int kirim = bacaAngka("Pilih pengiriman: ", 1, 2);

        int biayaKirim = 0;

        if (kirim == 2) {
            biayaKirim = 15000;
        }

        int total = subtotal - diskon + biayaKirim;

        System.out.println("Total pembayaran: " + rupiah(total));

        int bayar = bacaAngka("Uang bayar: ", 0, 1000000000);

        while (bayar < total) {
            System.out.println("Uang masih kurang.");
            bayar = bacaAngka("Masukkan uang kembali: ",
                    0, 1000000000);
        }

        System.out.println("\n=== STRUK PEMESANAN ===");
        System.out.println("Subtotal   : " + rupiah(subtotal));
        System.out.println("Diskon     : " + rupiah(diskon));
        System.out.println("Pengiriman : " + rupiah(biayaKirim));
        System.out.println("Total      : " + rupiah(total));
        System.out.println("Bayar      : " + rupiah(bayar));
        System.out.println("Kembalian  : " + rupiah(bayar - total));
        System.out.println("=======================");
        System.out.println("Terima kasih telah memesan!");

        jumlah = 0;
    }

    static int bacaAngka(String pesan, int min, int max) {

        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();

            try {
                int angka = Integer.parseInt(teks);

                if (angka >= min && angka <= max) {
                    return angka;
                }

            } catch (NumberFormatException e) {
                // Input bukan angka
            }

            System.out.println("Input tidak valid.");
        }
    }

    static String rupiah(int angka) {
        return "Rp" + String.format("%,d", angka).replace(',', '.');
    }
}
