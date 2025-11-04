public class Main {
    public static void main(String[] args) {
        new Main().method(args);
    }
    void method(String... args) {
        for (var i = 0; i < 3; i++) {
            try {
                System.out.print("A");
                String s = args[i];
            } catch (RuntimeException ex) {
                System.out.print("B");
            } finally {
                System.out.print("C");
            }
        }
    }
}
