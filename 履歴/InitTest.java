// public class Sample {
//     public void hello() {
//         System.out.println("hello");
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         Sample sample = new Sample();
//         Sample.hello(); // sample.hello();にしなければならない
//     }
// }

// 実行順序について
public class InitTest {
    static int a = print("1: static変数");
    int b = print("2: インスタンス変数");

    static {
        print("3: static初期化ブロック");
    }

    {
        print("4: インスタンス初期化ブロック");
    }

    InitTest() {
        print("5: コンストラクタ");
    }

    static int print(String msg) {
        System.out.println(msg);
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("main開始");
        new InitTest();
    }
}
// 1: static変数
// 3: static初期化ブロック
// main開始
// 2: インスタンス変数
// 4: インスタンス初期化ブロック
// 5: コンストラクタ