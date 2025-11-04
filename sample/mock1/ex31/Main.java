public class Main {
    public static void main(String... args) {
        double d = Double.parseDouble(args[0]);
        int i = Integer.parseInt(args[1]);
        new Main().method(d, i);
    }
    public void method(double x, double y) {
        System.out.println("A");
    }
    public void method(Double x, float y) {
        System.out.println("B");
    }
    public void method(int... x) {
        System.out.println("C");
    }
    public void method(Double... d) {
        System.out.println("D");
    }
    public void method(long x, int y) {
        System.out.println("E");
    }
}
