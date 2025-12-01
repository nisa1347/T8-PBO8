/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainbarisan;


public class Barisan {
     int[] angka;  
    
    public Barisan(int[] a) {
        angka = a;  
    }
    
    public void buatBarisan(int rasio) {
        for (int i = 1; i < angka.length; i++) {
            angka[i] = angka[i-1] * rasio;  
        }
    }
    
    public void tampil() {
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i] + " ");
        }
        System.out.println();
    }
}
