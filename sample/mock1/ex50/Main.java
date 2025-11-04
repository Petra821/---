class MyReader implements AutoCloseable {
    private int id;
    public MyReader(int id) { this.id = id; }
    public void close() {
        System.out.print("Reader-" + id + ":");
    }
}
public class Main {
    public static void main(String[] args) {
        MyReader f1 = new MyReader(1);
        MyReader f2 = new MyReader(2);
        try (f1; f2;) {
            System.out.print("A:");
            try (var s1 = new MyReader(3);) {
                System.out.print("B:");
            }
        } finally {
            System.out.print("C:");
        }
    }
}
