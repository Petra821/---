public class Main {
    public static void main(String[] args) {
        String s = "One";
        StringBuilder sb = new StringBuilder("Done");
        if(s.length() != sb.length())
            System.out.print(s.replace("O", "No") + ":");
        if(!(s.length() == sb.length()))
            System.out.print(sb.delete(0, 1) + ":");
        System.out.println(s + ":" + sb);
    }
}
