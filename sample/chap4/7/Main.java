public class Main {
    public static void main(String[] args) {
        int[] array = {1, 2, 3};
        for (int e : array) {
            System.out.print(e + " ");
        }
        System.out.println("\n----");
        for (int i = 0; i < array.length; i++) {
            int e = array[i];
            System.out.print(e + " ");
        }
    }
}
