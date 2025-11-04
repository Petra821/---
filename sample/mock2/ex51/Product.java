public class Product {
    private int id;
    private String name;
    public Product(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public String toString() { return "[" + id + ":" + name + "]"; }
}
class Main {
    public static void main(String[] args) {
        var p1 = new Product(10);
        System.out.print(p1);
        var p2 = new Product(20);
        p1 = p2;
        System.out.print(p1);
        p2.setName("product");
        System.out.print(p1);
    }
}
