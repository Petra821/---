public class Main {
    public static void main(String[] args) {
        // ボクシングとアンボクシング
        Integer obj1 = 100;                         // オートボクシング
        int i1 = obj1;                              // オートアンボクシング
        // Double obj2 = 10;                        // コンパイルエラー

        // 文字列の変換
        int i = Integer.parseInt("123");            // 文字列からint型
        double d = Double.parseDouble("1.23");      // 文字列からdouble型
        boolean b = Boolean.parseBoolean("true");   // 文字列からboolean型
        char c = "Duke".charAt(0);                  // 文字列の0番目(D)をchar型に
    }
}
