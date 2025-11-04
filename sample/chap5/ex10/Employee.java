public class Employee {
    int id;
    String name;
    public void Employee(int id) {
        this.id = id;
    }
    public Employee(String name, int id) {
        this.name = name;
        this(id);
    }
    public void showEmployeeInfo() {
        System.out.println(id + ":" + name);
    }
}
class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.showEmployeeInfo();
    }
}
