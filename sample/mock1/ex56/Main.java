public class Main {
    public static void main(String... args) {
        new Other(); new Other(); new Other();
        new Other().print();
    }
}
class Other {
    private static int x;
    private int y;
    public Other() { ++x; ++y; }
    public void print() {
        System.out.print("x:" + x-- + ", y:" + y--);
    }
}
