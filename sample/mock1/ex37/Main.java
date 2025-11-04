import java.util.ArrayList;
public class Main {
    var a = "Main";                               // (A)
    var b = null;                                 // (B)
    void test(int a) {
        var x1 = 1, x2 = 2;                       // (C)
        final var x3 = 3.14f;                     // (D)
        var arr = new int[]{1, 2, 3};             // (E)
        for (var i : arr) System.out.print(i);    // (F)
        var list = new ArrayList<>();             // (G)
        list.add(' ');
        list.add("LIST");                         // (H)
    }
}
