public class Main {
    public static void main(String... args) {
        try {
            method(new MyResource());
        } catch (Exception e) {
            System.out.print("A");
        }
    }
    static void method(MyResource r) throws Exception { // (A)
        try (r) {                                       // (B)
            System.out.print("B");
        }                                               // (C)
    }
}
class MyResource implements AutoCloseable {
    public void close() throws Exception {
        System.out.print("C");
    }
}
