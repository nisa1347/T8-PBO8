/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainkasir1;


public class MainKasir1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Kasir k1 = new Kasir(25000);
        Kasir k2 = new Kasir(15000, 3);
        Kasir k3 = new Kasir(50000, 2, 10);
        
        k1.print();
        k2.print();
        k3.print();
    }
    
}
