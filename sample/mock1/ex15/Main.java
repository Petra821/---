import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<String> list = List.of("Java", "8", "11", "17");
        for (var i = 0; i <= list.size(); i++) {
            try {
                Integer.parseInt(list.get(i));
            } catch ( [   (1)   ] ) {
                System.out.print(e.getMessage());
            } finally {
                System.out.println(" loop " + i + " has finished.");
            }
        }
    }
}
