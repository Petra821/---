public class Main {
    public static void main(String[] args) {
        Item i1 = new Item();
        Item i2 = new Item();
        Item i3 = new Item();
        Item i4 = i1;
        i1 = null;
        i2 = new Item();
        i4 = i3;
    }
}
record Item() {}
