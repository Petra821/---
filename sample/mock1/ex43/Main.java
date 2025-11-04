public class Main {
    public static void main(String[] args) {
        Bar bar = new Bar();
        Base base = new Foo();
        Foo foo = (Foo)base;
        print(bar);
        print(bar, base, foo);
        print();
    }
    static void print(Base... obj) {
        for (Base b : obj) {
            System.out.print("Base:" + b.type);
        }
    }
    static void print(Bar obj) {
        System.out.print("Bar:" + obj.type);
    }
}
abstract class Base { String type = "abstract "; }
class Foo extends Base { String type = "class "; }
class Bar extends Foo { String type = "class "; }
