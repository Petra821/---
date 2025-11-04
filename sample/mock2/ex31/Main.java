import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Duke ");
        list.add("James ");
        list.add(null);                               // (A)
        var value1 = list.add(0, "Carol ");           // (B)
        var value2 = list.set(1, "Amy ");
        var value3 = list.get(2);
        var value4 = list.remove(3);                  // (C)
        for (String s : list) System.out.print(s);
    }
}
