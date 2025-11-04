public class Main {
    public static void main(String... args) {
        var r1 = new Resource(1);
        var r2 = new Resource(2);
        try(r1; r2){
            System.out.print("try ");
            r1 = new Resource(3);
        } catch (Exception ex){
            System.out.println("catch ");
        }
    }
}
class Resource implements AutoCloseable {
    int id;
    public Resource(int id) { this.id = id; }
    public void close() throws Exception {
        System.out.print("close" + id + " ");
        throw new Exception("Exception ");
    }
}
