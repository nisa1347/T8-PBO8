/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainkasir1;


public class Kasir {
    double harga;
    int jumlah;
    double diskon;
    
    // Constructor 1
    public Kasir(double h) {
        harga = h;
        jumlah = 1;
        diskon = 0;
    }
    
    // Constructor 2
    public Kasir(double h, int j) {
        harga = h;
        jumlah = j;
        diskon = 0;
    }
    
    // Constructor 3
    public Kasir(double h, int j, double d) {
        harga = h;
        jumlah = j;
        diskon = d;
    }
    
    public double totalBayar() {
        double total = harga * jumlah;
        double potongan = total * diskon / 100;
        return total - potongan;
    }
    
    public void print() {
        System.out.println("Harga: " + harga + ", Jumlah: " + jumlah + 
                          ", Diskon: " + diskon + "%, Total: " + totalBayar());
    }
}
