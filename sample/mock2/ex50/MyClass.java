interface A {
    static int min(int a, int b) { return a < b ? a : b; }
    default int max(int a, int b) {
        show();
        return a > b ? a : b;
    }
    private void show() { System.out.print("A..."); }
}
interface B {
    default int max(int a, int b) {
        return a > b ? a * 10 : b * 10;
    }
}
public class MyClass implements A, B {
    public int max(int a, int b) {
        return A.super.max(a, b);
    }
    public static void main(String... args) {
        MyClass obj = new MyClass();
        System.out.print( [   (1)   ] );
        System.out.print( [   (2)   ] );
    }
}
