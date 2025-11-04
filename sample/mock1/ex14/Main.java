public class Main {
    protected void main(int a) {        // (A)
        final var FLAG = true;
        final int VALUE;                // (B)
        if (!FLAG) VALUE = 100;         // (C)
        System.out.println(VALUE);      // (D)
    }
    public static void main(String[] args) {
        new Main().main(100);
    }
}
