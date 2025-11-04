public class Sample2 {
    public void method() {
        try {
            // 例外をスローする処理
        } catch (ArithmeticException | NumberFormatException e) {
            e = null;           // eは暗黙的にfinal
        } catch (Exception e) {
            e = null;           // 再代入可能
        }
    }
}
