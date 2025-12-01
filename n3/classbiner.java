/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package n3;

public class classbiner {
    public String toBiner(int n) {
        if (n == 0) return "0";
        if (n == 1) return "1";
        return toBiner(n / 2) + (n % 2);
    }
}
