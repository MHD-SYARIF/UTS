/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package UTS;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 *
 * @author Arif
 */
public class No4 {
    public static void main(String[] args) {
        Queue<String> antrean = new LinkedList<>();
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PENGINPUTAN ANTREAN RESTORAN ===");
        System.out.print("Masukkan jumlah pesanan yang ingin diinput: ");
        int jumlahPesanan = input.nextInt();
        input.nextLine(); // Membersihkan buffer sisa enter
        
        // 1. Menambahkan data pesanan secara manual
        for (int i = 1; i <= jumlahPesanan; i++) {
            System.out.print("Masukkan nama/menu untuk Pesanan #" + i + ": ");
            String namaPesanan = input.nextLine();
            antrean.add("Pesanan #" + i + ": " + namaPesanan);
        }
        
        // 2. Menampilkan daftar antrean saat ini
        System.out.println("\n=== DAFTAR ANTREAN SAAT INI ===");
        if (antrean.isEmpty()) {
            System.out.println("Antrean kosong.");
        } else {
            for (String cetakAntrean : antrean) {
                System.out.println("- " + cetakAntrean);
            }
        }
        
        // 3. Memproses pesanan pertama (FIFO)
        System.out.println("\n=== MEMPROSES PESANAN PERTAMA ===");
        if (!antrean.isEmpty()) {
            // poll() mengambil sekaligus menghapus elemen paling depan
            String diproses = antrean.poll(); 
            System.out.println("Sedang diproses -> " + diproses);
        } else {
            System.out.println("Tidak ada pesanan yang bisa diproses.");
        }
        
        // 4. Menampilkan antrean setelah proses pelayanan
        System.out.println("\n=== ANTREAN SETELAH PROSES PELAYANAN ===");
        if (antrean.isEmpty()) {
            System.out.println("Semua pesanan telah selesai diproses. Antrean kosong.");
        } else {
            for (String cetakAntrean : antrean) {
                System.out.println("- " + cetakAntrean);
            }
        }
        
        input.close(); // Menutup objek scanner
    }
}
