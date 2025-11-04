public class Main {
    public static void main(String[] args) {
        new C();                                // (A)
    }
}
class A {
    A() { System.out.print("A"); }
    A(int i) { System.out.print("A" + i); }
}
class B extends A {
    public B() {
        super(1);
        System.out.print("B");
    }
}
class C extends B {
    public C() {
        this(2);
        System.out.print("C");
    }
    public C(int i) { System.out.print("C" + i); }
}
