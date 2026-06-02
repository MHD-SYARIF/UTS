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
public class No6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Ketentuan: Menggunakan minimal 10 data
        int totalData = 10;
        String[] namaProduk = new String[totalData];
        int[] harga = new int[totalData];
        
        System.out.println("=== INPUT DATA PRODUK TOKO ONLINE (10 ITEM) ===");
        for (int i = 0; i < totalData; i++) {
            System.out.println("-> Produk ke-" + (i + 1));
            System.out.print("   Nama Produk : ");
            namaProduk[i] = input.nextLine();
            System.out.print("   Harga (Rp)  : ");
            harga[i] = input.nextInt();
            input.nextLine(); // Membersihkan buffer setelah input integer
            System.out.println();
        }
        
        System.out.println("=== DATA SEBELUM DIURUTKAN ===");
        tampilkanData(namaProduk, harga);
        
        // Menggunakan Selection Sort untuk mengurutkan dari termurah ke termahal
        selectionSortProduk(namaProduk, harga);
        
        System.out.println("\n=== DATA SESUDAH DIURUTKAN (TERMURAH -> TERMAHAL) ===");
        tampilkanData(namaProduk, harga);
        
        input.close();
    }
    
    // Fungsi Selection Sort untuk mengurutkan dua array secara sinkron
    public static void selectionSortProduk(String[] nama, int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i; 
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j; 
                }
            }
            // 1. Tukar nilai harga
            int tempHarga = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = tempHarga;
            
            // 2. KUNCI UTAMA: Tukar nama produk pada indeks yang sama agar tidak tertukar!
            String tempNama = nama[minIdx];
            nama[minIdx] = nama[i];
            nama[i] = tempNama;
        }
    }
    
    // Fungsi pembantu untuk menampilkan data dalam bentuk list rapi
    public static void tampilkanData(String[] nama, int[] arr) {
        System.out.println("-------------------------------------------------");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("- %-20s : Rp%,d\n", nama[i], arr[i]);
        }
        System.out.println("-------------------------------------------------");
    }
}
