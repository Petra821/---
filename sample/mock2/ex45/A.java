sealed interface A {
    default int operate(int a, int b) {
        return a * b;
    }
}
sealed interface B {
    default Integer operate(int x, int y) {
        return x += y;
    }
}
non-sealed interface C extends A, B {}
