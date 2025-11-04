public class Main {
    public static void main(String[] args) {
        int x = 5, y = 5;
        while (x >= -1 && y > 0) {
            x -= 3;
            System.out.print(x + ":" + y + " ");
            y--;
        }
    }
}
