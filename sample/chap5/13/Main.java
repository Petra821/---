public class Main {
    public static void main(String[] args) {
        int staVal1 = Sample.commonValue;   // ○：クラス名.static変数
        Sample.printCommonValue();          // ○：クラス名.staticメソッド
//      int val1 = Sample.value;            // X ：クラス名.インスタンス変数
//      Sample.printValue();                // X ：クラス名.インスタンスメソッド
        Sample s = new Sample();            // インスタンス生成
        int val2 = s.value;                 // ○：参照変数名.インスタンス変数
        s.printValue();                     // ○：参照変数名.インスタンスメソッド
        int staVal2 = s.commonValue;        // △：参照変数名.static変数
        s.printCommonValue();               // △：参照変数名.staticメソッド
    }
}
