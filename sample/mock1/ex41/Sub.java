package com.sub;
import com.Super;
public class Sub extends Super {
    private String name = "Sub";
    public void display() {                           // (A)
        super.display();                              // (B)
        System.out.print(no + ":");                   // (C)
        System.out.print(super.name + ":");           // (D)
        System.out.print(Sub.name + ":");             // (E)
    }
    public static void main(String[] args) {
        new Sub().display();                          // (F)
    }
}
