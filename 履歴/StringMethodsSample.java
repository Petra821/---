public class StringMethodsSample {
    public static void main(String[] args) {
        String s = " Java Programming ";

        System.out.println(s.length());                 // → 18
        System.out.println(s.charAt(1));                // → 'J'
        System.out.println(s.trim());                   // → "Java Programming"
        System.out.println(s.toLowerCase());            // → " java programming "
        System.out.println(s.substring(1, 5));          // → "Java"
        System.out.println(s.replace("a", "@"));        // → " J@v@ Progr@mming "
        System.out.println(s.contains("Program"));      // → true
        System.out.println(s.indexOf("a"));             // → 2
        System.out.println("apple".compareTo("banana"));// → 負の値（辞書順で小さい）
        System.out.println("abc".isEmpty());            // → false
        System.out.println("  ".isBlank());             // → true（Java 11以降）
    }
}
