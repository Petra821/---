public class Main {
    public static void main(String[] args) {
        int i = 0;
        label:
        for ( ; ; ) {                                   // (A)
            while (i < 5) {
                i++;
                if (i % 2 == 0) continue label;
                System.out.print(" i:" + i);
            }
            for (int j = 0; ; j += 2) {                 // (B)
                if (j == 5) break label;
                System.out.print(" j:" + j);
            }
        }
    }
}
