public class Main {
    public static void main(String... args) {
        String str = "Japan";
        StringBuilder sb = new StringBuilder("Japanese");
        str.replace("pan", "va");                       // (A)
        sb.substring(0, 5);                             // (B)
        sb.replace(2, 8, "va");                         // (C)
        System.out.println(str.equals(sb));
    }
}
