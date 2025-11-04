public class Main {
    public static void main(String[] args) {
        try (var r = new SafeResource()){
            r.load();
            System.out.print("try: ");
        }
    }
}
class SafeResource implements AutoCloseable {
    public void load() throws RuntimeException {
        System.out.print("load: ");
    }
    public void close() throws RuntimeException {
        System.out.println("close: ");
    }
}
