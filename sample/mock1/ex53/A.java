abstract class A {
    public A() {}                                   // (A)
    public abstract void methodX();                 // (B)
    final void methodY() {}                         // (C)
}
final class B extends A {
    public void methodX() {}                        // (D)
}
sealed interface Foo {                              // (E)
    void methodZ();
}
non-sealed interface Bar extends Foo {}             // (F)
non-sealed record Product(int id) implements Foo {  // (G)
    public void methodZ(){}
}
