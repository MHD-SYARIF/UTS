/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package UTS;

/**
 *
 * @author Arif
 */
public class No1 {

        public static void main(String[] args) {
        // Membuat array 2 dimensi ukuran 5x5 (nilai awal default adalah 0 / kosong)
        int[][] kursi = new int[5][5];
        
        System.out.println("=== DENAH KURSI SEBELUM DIISI ===");
        tampilkanDenah(kursi);
        
        // Simulasi pengisian kursi
        kursi[0][0] = 1; // Kursi baris 1, kolom 1 diisi
        kursi[1][2] = 1; // Kursi baris 2, kolom 3 diisi
        kursi[3][4] = 1; // Kursi baris 4, kolom 5 diisi
        kursi[4][1] = 1; // Kursi baris 5, kolom 2 diisi
        
        System.out.println("\n=== DENAH KURSI SESUDAH DIISI ===");
        tampilkanDenah(kursi);
        
        // Hitung jumlah kursi kosong dan terisi
        hitungKursi(kursi);
    }
    
    public static void tampilkanDenah(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public static void hitungKursi(int[][] arr) {
        int kosong = 0;
        int terisi = 0;
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == 0) {
                    kosong++;
                } else {
                    terisi++;
                }
            }
        }
        System.out.println("\n=== STATISTIK KURSI ===");
        System.out.println("Jumlah Kursi Kosong (0): " + kosong);
        System.out.println("Jumlah Kursi Terisi (1): " + terisi);
    }
    
}
