public class Main {
    public static void main(String[] args) {
        String s1 = null;
        String s2 = "";
        String text = """
                                      """;
        System.out.print(text != s1);
        System.out.print(text == s2);
        System.out.print(!(s1 == s2));
    }
}
