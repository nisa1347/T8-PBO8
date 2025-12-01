/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainluas;


public class Bidang {
    String nama;
    double panjang;
    double lebar;
    
    public Bidang(String n, double p, double l) {
        nama = n;
        panjang = p;
        lebar = l;
    }
    
    public double hitungLuas() {
        return panjang * lebar;
    }
}
