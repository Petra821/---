import java.util.ArrayList;
import java.util.List;
record Customer(int no, String name) {}
public class Main {
    public static void main(String... args) {
        List<Customer> list = new ArrayList<>();
        list.add(new Customer(100, "Duke"));
        list.add(new Customer(101, "Scott"));
        ListOperator operator = new ListOperator();
        operator.show("Before:",list);
        // insert code here
        operator.show("After :", list);
    }
}
class ListOperator {
    void show(String label, List<Customer> list) {
        System.out.print(label);
        for (Customer p : list) System.out.print(p);
        System.out.println();
    }
}
