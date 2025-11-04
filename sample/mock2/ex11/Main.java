public class Main {
    public static void main(String[] args) {
        String[] str = {
                "Coffee", new String("Coffee"), "",
                "Cafe", new String("Ca").concat("fe")
        };
        str[2] = str[0].replace("of", "a").substring(0, 4);
        int count = 0;
        for (String s : str) {
            count += switch (s) {
                default -> -2;
                case "Coffee" -> 2;
                case "Cafe" -> 1;
            };
        }
        System.out.println("count:" + count);
    }
}
