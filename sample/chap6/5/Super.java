public final class Super {}                 // finalクラス
// class Sub extends Super {}
class Parent {
    public final void methodA() {}          // finalメソッド
    public static final void methodB() {}   // staticでfinalメソッド
}
class Child extends Parent {
//  public void methodA() {}
//  public static final void methodB() {}
}
