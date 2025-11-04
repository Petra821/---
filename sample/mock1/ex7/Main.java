import java.util.*;
public class Main {
    static int x = 1;
    public static void main(String[] args) {
        int[][] a = new int[2][];                         // (A)
        a[0] = new int[1];
        a[1] = new int[3];
        a[0][0] += ++x;                                   // (B)
        a[1][1] = a[0].length;
        a[1][2] = x++;
        System.out.println(Arrays.toString(a[0])
                          + ":" + Arrays.toString(a[1])); // (C)
    }
}
