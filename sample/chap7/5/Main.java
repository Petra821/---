public class Main {
    public static void main(String[] args) {
        example1();
        example2();
    }
    public static void example1() {
        try {
            method();         // Exceptionをスローするメソッド
        } catch (Exception e) {
            System.out.print("catch");
            return;
        } finally {
            System.out.println(" finally");
        }
    }
    public static void example2() {
        try {
            // FileNotFoundExceptionやIOExceptionをスローする処理
        } catch (Exception e) {       // スーパークラス型を指定
            // どちらかの例外がスローされた場合の処理（共通処理）
        }
    }
    public static void method() throws Exception {
        throw new Exception("Exception!");
    }
}
