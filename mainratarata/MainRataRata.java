/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainratarata;


public class MainRataRata {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double[] data1 = {85, 90, 78};
        double[] data2 = {70, 80, 90, 100};
        
        // Langsung buat object di main
        RataRata r1 = new RataRata(data1);
        RataRata r2 = new RataRata(data2);
        
        System.out.println("=== PROGRAM RATA-RATA ===");
        
        r1.tampilData();
        System.out.println("Rata-rata = " + r1.hitungRata());
        
        System.out.println();
        
        r2.tampilData();
        System.out.println("Rata-rata = " + r2.hitungRata());
    }
    
}
