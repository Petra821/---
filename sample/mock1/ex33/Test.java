public class Test {
    public void a(String s1, String... s2) {}       // (A)
    public void b(String... s, int i) {}            // (B)
    public void c(var x, var... y) {}               // (C)
    public void d(int... i, int... j) {}            // (D)
    public void e(String... s) {}                   // (E)
    public void f(double[] d1, double... d2) {}     // (F)
}
