public class Test {
    public void func() {
        func(1);
        System.out.print(0);
    }
    public void func(int x) {
        func(x, 2);
        func();
        System.out.print(x);
    }
    public void func(int x, int y) {
        System.out.print(x + "" + y);
    }
    public static void main(String[] args) {
        new Test().func(3);
    }
}
