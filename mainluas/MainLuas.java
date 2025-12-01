/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainluas;

public class MainLuas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Bidang b1 = new Bidang("Persegi Panjang", 10, 5);
        Bidang b2 = new Bidang("Persegi", 4, 4);
        
        double luas1 = HitungLuas.cariLuas(b1);
        double luas2 = HitungLuas.cariLuas(b2);
        
        System.out.println("Luas " + b1.nama + " = " + luas1);
        System.out.println("Luas " + b2.nama + " = " + luas2);
        
        Bidang[] arr = {b1, b2};
        double total = HitungLuas.totalLuas(arr);
        System.out.println("Total luas = " + total);
    }
    
}
