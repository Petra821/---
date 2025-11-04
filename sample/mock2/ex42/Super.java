sealed class Super permits Sub {
    double execute(double value) { return value * 1.25; }
}
final class Sub extends Super {
    int execute(double value) { return (int)(value * 1.1); }
    double execute(double v1, double v2) {
        return v1 * v2;
    }
}
class Main {
    public static void main(String[] args) {
        System.out.print(new Super().execute(10) + ":");
        System.out.print(new Sub().execute(2.0, 3.0));
    }
}
