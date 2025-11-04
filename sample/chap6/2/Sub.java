class X {}
class Y extends X {}
class Super {
    X method(int a, String b) { return new X(); }
}
class Sub extends Super {
    @Override
    Y method(int a, String b) { return new Y(); }
}
class Sub2 extends Super {
    @Override
    public X method(int a, String b) { return new X(); }
}
class Sub3 extends Super {
    // オーバーライドができない例
/*
    // メソッドの公開範囲が狭められた例
     private X method(int a, String b) { return new X(); }
    // スーパークラスと同一、またはそのサブクラス型ではない戻り値の例
     void method(int a, String b) {}
    // パラメータリストの順番が異なる例
     X method(String b, int a) {}
 */
}
