/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author muham
 */
import java.util.ArrayList;
import java.util.Scanner;

public class kasir {
    static Scanner input = new Scanner(System.in);
    static ArrayList<String> keranjang = new ArrayList<>();

    public static void main(String[] args) {
        boolean kondisi = true;

        while (kondisi) {
            System.out.println("\n=== Selamat Datang di Kasir Saya ===");
            System.out.println("1. Lihat menu barang");
            System.out.println("2. Lihat keranjang");
            System.out.println("3. Checkout");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            String penentu = input.nextLine();

            if (penentu.equals("1")) {
                menu();
            } 
            else if (penentu.equals("2")) {
                lihatKeranjang();
            }
            else if (penentu.equals("3")) {
                checkout();
            }
            else if (penentu.equals("4")) {
                kondisi = false;
                System.out.println("Keluar dari program...");
            }
            else {
                System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // Fungsi menampilkan daftar barang dan menambah ke keranjang
    public static void menu() {
        System.out.println("\n=== Menu Barang ===");
        System.out.println("1. Chitato - Rp10000");
        System.out.println("2. Lays - Rp12000");
        System.out.println("3. Potabee - Rp9000");
        System.out.print("Ketik angka barang untuk menambah ke keranjang (0 untuk batal): ");

        String pilih = input.nextLine();

        switch (pilih) {
            case "1":
                keranjang.add("Chitato - Rp10000");
                System.out.println("Chitato ditambahkan ke keranjang!");
                break;
            case "2":
                keranjang.add("Lays - Rp12000");
                System.out.println("Lays ditambahkan ke keranjang!");
                break;
            case "3":
                keranjang.add("Potabee - Rp9000");
                System.out.println("Potabee ditambahkan ke keranjang!");
                break;
            case "0":
                System.out.println("Kembali ke menu utama...");
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }
    }

    // Fungsi menampilkan isi keranjang
    public static void lihatKeranjang() {
        System.out.println("\n=== Isi Keranjang ===");
        if (keranjang.isEmpty()) {
            System.out.println("Keranjang masih kosong.");
        } else {
            for (String item : keranjang) {
                System.out.println("- " + item);
            }
        }
    }

    // Fungsi checkout (menampilkan total dan ucapan terima kasih)
    public static void checkout() {
        System.out.println("\n=== Checkout ===");
        if (keranjang.isEmpty()) {
            System.out.println("Keranjang kosong, tidak ada yang dibeli!");
            return;
        }

        int total = 0;
        for (String item : keranjang) {
            if (item.contains("10000")) total += 10000;
            else if (item.contains("12000")) total += 12000;
            else if (item.contains("9000")) total += 9000;
        }

        double diskon = 0;

        // Tentukan diskon berdasarkan total
        if (total >= 50000) {
            diskon = 0.20; // 20%
            System.out.println("🎉 Selamat! Anda mendapatkan diskon 20% karena total belanja di atas Rp100.000!");
        } else if (total >= 25000) {
            diskon = 0.10; // 10%
            System.out.println("✨ Anda mendapatkan diskon 10% karena total belanja di atas Rp50.000!");
        }

        double totalBayar = total - (total * diskon);

        System.out.println("Total belanja sebelum diskon: Rp" + total);
        System.out.println("Total yang harus dibayar: Rp" + (int) totalBayar);
        System.out.println("Terima kasih telah berbelanja!️");

        keranjang.clear(); // kosongkan keranjang setelah checkout
    }
}

