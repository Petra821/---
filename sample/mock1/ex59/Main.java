package ex;
import ex.a.Foo;                              // (A)
import ex.b.*;                                // (B)
public class Main {
    public static void main(String[] args) {
        new Foo(); new Bar();                 // (C)
    }
}
