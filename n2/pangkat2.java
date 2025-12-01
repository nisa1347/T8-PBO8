/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package n2;

public class pangkat2 {
     public int hitungPangkat(int a, int b) {
        if (b == 0) return 1;
        return a * hitungPangkat(a, b - 1);
    }
}
