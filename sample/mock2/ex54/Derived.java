package com.ext;
import com.base.Base;
public class Derived extends Base implements Extension {
    public Derived(String name) { super(name); }
    public void print() { System.out.print(name); }
}
class Main {
    public static void main(String... args) {
        Base b = new Derived("Derived ");
        b.print();
        b = new Base("Base ");
        b.print();
        Derived d = (Derived)new Base();
    }
}
