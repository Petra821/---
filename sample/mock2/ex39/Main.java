public class Main {
    public static void main(String... args) {
        try {
            validate("Java");                          // (A)
            validate(17);                              // (B)
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }
    private static void validate(Object obj) {
        if (obj instanceof Integer o) {
            System.out.print("Integer ");
        }
        if (!(obj instanceof String s)) {
            throw new RuntimeException("Ex ");
        }
        System.out.print("String ");
    }
}
