public class Main {
    public static void main(String... args) {
        try {
            String text = args[0].trim();
            int length = text.length();
        } catch (NullPointerException                        // (A)
                 | NumberFormatException                     // (B)
                 | ArrayIndexOutOfBoundsException e) {       // (C)
            e = new NullPointerException("Wrong operation"); // (D)
        } catch (Exception exception) {
            exception = new Exception("Unknown error");      // (E)
        }
    }
}
