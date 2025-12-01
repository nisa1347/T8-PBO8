/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor1;

public class Faktorial {
    
    public long hitungFaktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * hitungFaktorial(n - 1);
        }
    }

    public void tampilkanProses(int n) {
        System.out.print("Proses: ");
        for (int i = n; i >= 1; i--) {
            if (i == 1) System.out.print(i);
            else System.out.print(i + " x ");
        }
        System.out.println();
    }
}
