public class Main {
    public static void main(String[] args) {
        Item i1 = new Item(100, 2);
        Item i2 = new Item(200, 5);
        Item i3 = new Item(100, 10);
        System.out.print(i1.calc() + " ");
        System.out.print(i2.calc(0.5) + " ");
        System.out.print(i3.calc(1.1, 2.0) + " ");
    }
}
record Item(int price, int amount) {
    public int calc () { return price * amount; }
    public int calc(double... rate) {
        return (int)(Math.floor(price * rate[0]));
    }
    public long calc(double discount) {
        return Math.round(price * discount);
    }
    public long calc () { return (long)price * amount; }
}
