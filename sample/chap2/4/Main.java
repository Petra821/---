public class Main {
    public static void main(String[] args) {
        char c1, c2;                      // 変数宣言
        boolean b1, b2;
        c1 = 'J';                         // 値の代入(初期値)
        b1 = true; b2 = false;
        c1 = 'A';                         // 値の代入(再代入)
        b1 = b2;                          // 値の代入(他の変数の値から)
        int i = 100;                      // 変数宣言と同時に初期化
        System.out.println("c1 : " + c1); // 初期化済みの変数は使用可
//      System.out.println("c2 : " + c2); // 初期化されていない変数は使用不可
    }
}
