/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainratarata;


public class RataRata {
    double[] nilai;
    int banyak;
    
    public RataRata(double[] n) {
        nilai = n;
        banyak = n.length;
    }
    
    public double hitungRata() {
        double total = 0;
        for (int i = 0; i < banyak; i++) {
            total = total + nilai[i];
        }
        return total / banyak;
    }
    
    public void tampilData() {
        System.out.print("Data: ");
        for (int i = 0; i < banyak; i++) {
            System.out.print(nilai[i] + " ");
        }
        System.out.println();
    }
}
