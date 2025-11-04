package app.sub;
import app.*;
public class Sub extends Super {
    void print() {                                      // (B)
        System.out.print(name);                         // (C)
        System.out.println("Sub#print()");
    }
}
