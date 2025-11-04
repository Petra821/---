import java.util.ArrayList;
sealed interface Product permits Music, Food {}
record Music(String genre) implements Product {}
record Food(String name) implements Product {}
class Main {
    public static void main(String[] args) {
        ArrayList<Product> list = new ArrayList<>();
        list.add(new Food("Waffle"));
        list.add(new Food("Orange"));
        list.add(new Music("Waltz"));
        list.add(new Music("Opera"));
        list.set(0, new Food("Snack"));
        for (Product p : list) execute(p);
    }
    static void execute(Product p) {
        if(p instanceof Food obj) {
            System.out.print(obj.name());
        }
    }
}
