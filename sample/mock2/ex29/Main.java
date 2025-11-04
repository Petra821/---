public class Main {
    public static void main(String[] args) {
        Object[] obj = {new Item(),
                new Clothes(), "TBD ", new Object()};  // (A)
        for (Object o : obj) { method(o); }
    }
    static void method(Object obj) {
        if (obj instanceof Clothes c) {
            System.out.print(c.name);                  // (B)
        } else if (obj instanceof Item i) {
            System.out.print(i.name);
        } else if (!(obj instanceof String s)) {
            System.out.print("N/A ");
        } else {
            System.out.print(s);                       // (C)
        }
    }
}
class Item { String name = "Item "; }
class Clothes extends Item { String name = "Clothes "; }
