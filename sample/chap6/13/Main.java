class Sample implements Test {
    @Override public void foo() {}
    @Override public int bar() { return 0;}
    @Override public boolean baz() { return false;}
    public void method() {
        // Testインターフェースの定数にアクセス
        System.out.println("VERY_GOOD:" + VERY_GOOD);           // 当該クラスでは定数名のみ
    }
}
public class Main {
    public static void main(String[] args) {
        // Testインターフェースの定数にアクセス
        System.out.println("Test.EXCELLENT: " + Test.EXCELLENT); // インターフェース名.定数名
        // Sampleクラスのmethod()の動作確認
        new Sample().method();
    }
}
