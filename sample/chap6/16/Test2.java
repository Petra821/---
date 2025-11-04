/*
// defaultメソッドの衝突によるコンパイルエラーが発生する例
interface A { default void x() {} }
interface B extends A { default void x() {} }
interface C extends A { default void x() {} }
interface D extends B, C {}
public class Test2 implements B, C {}
*/

// 衝突を解決する例(インターフェースと継承クラスでそれぞれオーバーライド)
interface A { default void x() {} }
interface B extends A { default void x() {} }
interface C extends A { default void x() {} }
// インターフェース
interface D extends B, C {
    default void x() {
        // 独自の実装を記述
    }
}
// 継承クラス
public class Test2 implements B, C {
    @Override
    public void x() {
        B.super.x(); // BのX()にアクセス
    }
}

/*
// 暗黙的に衝突を解決する例1
// 継承階層がある場合は一番サブインターフェースが優先 - インターフェースCのx()が優先
interface A { default void x() {} }
interface B extends A { default void x() {} }
interface C extends B { default void x() {} }
*/

/*
// 暗黙的に衝突を解決する例2
// インターフェースとクラスでは常にクラスが優先 - クラスCのx()が優先
interface A { default void x() {} }
interface B extends A { default void x() {} }
class C implements A { public void x() {} }
public class Test2 extends C implements B {}
*/
