class MyResource implements AutoCloseable {
    private String name;
    public MyResource(String name) {
        this.name = name;
    }
    public void close() throws Exception {
        System.out.print("close:" + name);
        throw new Exception("Exception! ");
    }
}
public class Main {
    public static void main(String[] args) {
        try (var r1 = new MyResource("Resource1: ");
             var r2 = new MyResource("Resource2: ");) {
            System.out.print("try: ");
        } catch (Exception e) {
            System.out.print("catch:" + e.getMessage());
        } finally {
            System.out.print("finally:");
        }
    }
}
