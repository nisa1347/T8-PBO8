/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package n2;

import java.util.Scanner;

public class pngkt {
    public static void main(String[] args) {
        
         Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int a = sc.nextInt();
        System.out.print("Masukkan pangkat: ");
        int b = sc.nextInt();

        pangkat2 pk = new pangkat2();
        System.out.println("Hasil = " + pk.hitungPangkat(a, b));
    
    }
}
