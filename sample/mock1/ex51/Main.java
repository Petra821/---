interface A {
    default void operate() {
        System.out.print("Start... ");
    }
}
class Super {
   static void print() {
       System.out.print("SUPER ");
   }
}
class Sub extends Super implements A {
    public void operate() {
        A.super.operate();
        System.out.print("Sub#Start... ");
    }
    public void print() {
        super.print();
        System.out.print("SUB ");
    }
}
public class Main {
    public static void main(String[] args) {
        A a = new Sub();
        Super su = new Super();
        a.operate();
        Sub sub = (Sub)a;
        sub.print();
        su.print();
    }
}
