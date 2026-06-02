/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package UTS;

import java.util.Stack;

/**
 *
 * @author Arif
 */
public class No3 {
    public static void main(String[] args) {
        Stack<String> riwayatAksi = new Stack<>();
        
        System.out.println("=== USER MELAKUKAN AKSI (PUSH) ===");
        // Simpan minimal 5 aksi pengguna
        pushAksi(riwayatAksi, "Mengetik teks 'Halo'");
        pushAksi(riwayatAksi, "Mengganti warna menjadi Merah");
        pushAksi(riwayatAksi, "Menambahkan objek Kotak");
        pushAksi(riwayatAksi, "Mengubah ukuran Kotak");
        
        System.out.println("\n=== USER MELAKUKAN UNDO (POP) ===");
        popAksi(riwayatAksi);
        popAksi(riwayatAksi);
        
        System.out.println("\nSisa aksi di dalam Stack saat ini: " + riwayatAksi);
    }
    
    public static void pushAksi(Stack<String> stack, String aksi) {
        stack.push(aksi);
        System.out.println("Aksi disimpan: " + aksi);
    }
    
    public static void popAksi(Stack<String> stack) {
        if (!stack.isEmpty()) {
            String aksiDibatalkan = stack.pop();
            System.out.println("Undo berhasil! Aksi yang dibatalkan: [" + aksiDibatalkan + "]");
        } else {
            System.out.println("Tidak ada aksi untuk di-undo.");
        }
    }
}
