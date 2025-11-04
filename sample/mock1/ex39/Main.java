public class Main {
    public static void main(String... args) {
        try {
            args[0].charAt(0);
            System.out.print("A");
        } catch (Exception e) {
            System.out.print("B");
        } catch (NullPointerException
               | IndexOutOfBoundsException e) {
            System.out.print("C");
        } finally {
            System.out.print("E");
        }
    }
}
