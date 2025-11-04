public class Main {
    public static void main(String[] args) {
        var x = new StringBuilder("Java");
        var y = new String("Java");
        int i = 0;
        i = x.equals(y) ? 1 :y.equals(x) ? 2 : 3;       // (A)
        System.out.println(i);
    }
}
