// 抽象メソッドを持つ抽象クラス
abstract class Sample1 {
    public abstract void methodA();     // 抽象メソッド
    public void methodB() {}            // 具象メソッド
}
// 抽象メソッドを持たない抽象クラス
abstract class Sample2 {
    public void method() {}             // 具象メソッド
}
// 抽象メソッドを持つ通常クラス(コンパイルエラー)
// class Sample3 {                      // 通常クラス
//     public abstract void method();   // 抽象メソッド
// }

public class Main {
    public static void main(String[] args) {
        Sample1 s1 = new Sample1();
        Sample1 s2 = new Sample2();
    }
}
