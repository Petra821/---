public class Counter {
    static int count;
    public void Counter(int count) { this.count = count; }
    public void reset() { count = 0; }
    public static void update(int c) { count += c; }
    public static void main(String[] args) {
        Counter c1 = new Counter();
        c1.update(3);
        Counter.reset();
        count--;
        new Counter().count++;
        Counter c2 = new Counter();
        c2.update(1);
        System.out.println(Counter.count);
    }
}
