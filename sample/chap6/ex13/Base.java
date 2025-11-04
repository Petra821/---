interface X { void methodX(); }
interface Y { void methodY(); }
abstract class Base implements X {
    public void methodA() {}
    public abstract void methodB();
}
class Derived extends Base {
    // insert code here
}
