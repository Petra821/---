public class Main {
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = new String("Hello");
        String s3 = s2.intern();
        String s4 = s1.toString();
        StringBuilder sb1 = new StringBuilder(s1);
        String s5 = sb1.toString();
    }
}
