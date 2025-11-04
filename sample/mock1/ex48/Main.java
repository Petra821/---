public class Main {
    public static void main(String... args) {
        Base b = new Derived();
        One o = (One)b;                             // (A)
        System.out.print(o.NAME);
        Derived d = (Derived)o;                     // (B)
        System.out.print(d.name);
        o = (One)new Base();                        // (C)
        System.out.print(o.NAME);                   // (D)
    }
}
sealed interface One permits Derived {
    String NAME = "ONE";
}
sealed class Base permits Derived {
    protected String name = "Base";
}
final class Derived extends Base implements One {}
