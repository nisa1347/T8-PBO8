/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainluas;


public class HitungLuas {
    public static double cariLuas(Bidang b) {
        return b.hitungLuas();
    }
    
    public static double totalLuas(Bidang[] semua) {
        double total = 0;
        for (int i = 0; i < semua.length; i++) {
            total = total + semua[i].hitungLuas();
        }
        return total;
    }
}
