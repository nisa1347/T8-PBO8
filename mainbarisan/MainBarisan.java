/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainbarisan;


public class MainBarisan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] data = new int[5];
        data[0] = 6;
        
        System.out.print("SEBELUM: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
        
        Barisan b = new Barisan(data);
        
        b.buatBarisan(2);  
        
        System.out.print("SESUDAH: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");  
        }
        System.out.println();
    }
    
}
