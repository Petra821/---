public class Main {
    public static void main(String[] args) {
        methodA("Ex");
    }
    static void methodA(String s) {
        if(s.length() < 0) throw new RuntimeException(); // (A)
        methodB(s);
    }
    static void methodB(String s) {
        if(!(s.endsWith("Z")))
            throw new Exception("Incorrect letter");     // (B)
    }
}
