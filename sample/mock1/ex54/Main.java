public class Main {
    public static void main(String[] args) {
        StringBuilder sb1 = new StringBuilder("hello");
        StringBuilder sb2 = new StringBuilder("bonjour");
        sb2.append("!");
        String hello = sb1.toString();
        String s1 = "HELLO";
        String s2 = "BONJOUR!";
        if(sb1.equals(hello)) System.out.print("A");
        if(hello.equalsIgnoreCase(s1)) System.out.print("B");
        if(s2.equals(sb2.toString())) System.out.print("C");
        if(s1.length() == 4 || sb2.lastIndexOf("o") == 4)
            System.out.println("D");
        if(s2.charAt(6) =='!' && sb2.charAt(6) == '!')
            System.out.print("E");
    }
}
