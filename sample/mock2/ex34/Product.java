public class Product {
    static int code;
    static { code = 100; }
    private String name;
    public Product(String name) { this.name = name; }
    public void setName(String name) { name = name; }
    public String toString() { return "name:" + name; }
    public static void main(String[] args) {
        Product p = new Product("Duke");
        p.setName("James");
        System.out.println(p);
    }
}
