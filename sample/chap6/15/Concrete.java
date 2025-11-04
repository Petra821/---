interface Foo {                        // スーパーインターフェース
    void foo();
}
interface Bar {                        // スーパーインターフェース
//  int foo();
    void bar();
}
interface Baz extends Foo, Bar {       // サブインターフェース
    void baz();
}
public class Concrete implements Baz { // 実装クラス
    @Override public void foo() {}
    @Override public void bar() {}
    @Override public void baz() {}
}
