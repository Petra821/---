public class Main {
    public static void main(String[] args) {
        int a = 5, b = 10;
        int x = a >= b ? a += 2 : a < b :  b -= 2 ? b * 2;
        System.out.println(x);
    }
}
