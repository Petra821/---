public class Main {
    public static void main(String[] args) {
        // テキストブロック
        String s1 = """
                <html>
                    <body>
                        <p>"Hello, World"</p>
                    </body>
                </html>
                """;
        // 従来の文字列リテラル
        String s2 = "<html>\n" +
                "       <body>\n" +
                "         <p>\"Hello, World\"</p>\n" +
                "       </body>\n" +
                "   </html>\n";

        // String t = """text     // コンパイルエラー
        //       """;         String t1 = """
                t1 text""";
        String t2 = """
                t2 text
                """;
        String t3 = """
                t3 text     """;
        String t4 = """
                Red    \s
                Black \
                \"""White\"""";
        String t5 = """
                    "11"
                        "17"
                    """;
        String t6 = """
                    "11"
                        "17"
              """;
        String t7 = """
                """;

        System.out.println(s1);
        System.out.println(s2);
        System.out.println("--------\n");

        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);
        System.out.println(t4);
        System.out.println(t5);
        System.out.println(t6);
        System.out.println(t7 == null);
    }
}
