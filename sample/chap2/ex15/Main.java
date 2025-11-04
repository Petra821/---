public class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        sb.append("Gold").append("Silver");
        sb.insert(4, " ").delete(4, 5);
        sb.substring(0, 4);
        System.out.println(sb);
    }
}
