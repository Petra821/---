public interface MyIF {
    default void x() {
        y();
        System.out.print("default ");
    }
    private void y() {
        System.out.print("private ");
    }
    void z();
}
abstract class MyAbstract implements MyIF {
    public void x() { MyIF.super.x(); }
}
class MyConcrete extends MyAbstract {
    public void x() {
        super.x();
        System.out.print("concrete ");
    }
    public static void main(String[] args) {
        new MyConcrete().x();
    }
}
