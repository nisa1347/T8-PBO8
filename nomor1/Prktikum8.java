/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor1;

import java.util.Scanner;
public class Prktikum8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        Faktorial f = new Faktorial(); 

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        f.tampilkanProses(angka);

        long hasil = f.hitungFaktorial(angka);

        System.out.println("Hasil faktorial dari " + angka + " adalah: " + hasil);
    }
    
}
