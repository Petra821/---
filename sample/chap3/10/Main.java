public class Main {
    public static void main(String[] args) {
        // 自動的な型変換
        float f = 10;                   // fはfloat型の10.0
        double d = 10 + f;              // dはdouble型の20.0
        System.out.println(f + " : " + d);        // 値を確認

        // キャストによる型変換
        float f2 = (float)1.23;         // 1.23はdouble型を代入
        boolean bool = 10 < (int)10.1;  // boolはfalse
        System.out.println(f2 + " : " + bool);    // 値を確認
        // キャストによる型変換(値が変わる)
        byte b = (byte)128;             // bは-128
        int val = (int)(123 * 0.2);     // valは24
        System.out.println(b + " : " + val);      // 値を確認
    }
}
