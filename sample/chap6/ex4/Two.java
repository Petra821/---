package ex6.bar;
import ex6.foo.One;
public class Two extends One {
    private int a = 2;
    int calc() { return a + b + c; }
}
class Main {
    public static void main(String[] args) {
        System.out.println(new One().a + new Two().calc());
    }
}
