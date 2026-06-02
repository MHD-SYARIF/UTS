/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package UTS;

import java.util.Scanner;

/**
 *
 * @author Arif
 */
public class No2 {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Menentukan jumlah produk dan hari
        int jumlahProduk = 3;
        int jumlahHari = 7;
        
        String[] namaProduk = new String[jumlahProduk];
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu"};
        int[][] penjualan = new int[jumlahProduk][jumlahHari];
        
        // 1. Input Nama Produk
        System.out.println("=== INPUT NAMA PRODUK ===");
        for (int i = 0; i < jumlahProduk; i++) {
            System.out.print("Masukkan nama produk ke-" + (i + 1) + ": ");
            namaProduk[i] = input.nextLine();
        }
        System.out.println();

        // 2. Input Data Penjualan Menggunakan Nested Loop
        System.out.println("=== INPUT DATA PENJUALAN ===");
        for (int i = 0; i < jumlahProduk; i++) {
            System.out.println("-> Produk: " + namaProduk[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("   Penjualan hari " + namaHari[j] + ": ");
                penjualan[i][j] = input.nextInt();
            }
            System.out.println();
        }
        
        // 3. Menampilkan Seluruh Data Dalam Bentuk Tabel
        System.out.println("=========================================================");
        System.out.printf("%-10s | %-3s | %-3s | %-3s | %-3s | %-3s | %-3s | %-3s |\n", 
                "Produk", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min");
        System.out.println("=========================================================");
        
        for (int i = 0; i < jumlahProduk; i++) {
            System.out.format("%-10s | ", namaProduk[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%-3d | ", penjualan[i][j]);
            }
            System.out.println();
        }
        System.out.println("=========================================================");
        
        // 4. Menghitung Total Penjualan & Menentukan Produk Terlaris
        int maxPenjualan = -1;
        String produkTerbanyak = "";
        
        System.out.println("\n=== TOTAL PENJUALAN TIAP PRODUK ===");
        for (int i = 0; i < jumlahProduk; i++) {
            int totalProduk = 0;
            for (int j = 0; j < jumlahHari; j++) {
                totalProduk += penjualan[i][j];
            }
            System.out.println(namaProduk[i] + ": " + totalProduk + " pcs");
            
            // Evaluasi produk dengan penjualan tertinggi
            if (totalProduk > maxPenjualan) {
                maxPenjualan = totalProduk;
                produkTerbanyak = namaProduk[i];
            }
        }
        
        System.out.println("\n=== PRODUK TERLARIS ===");
        System.out.println("Produk dengan penjualan tertinggi adalah " + produkTerbanyak + " dengan total " + maxPenjualan + " pcs.");
        
        input.close(); // Menutup objek scanner
    }
}
