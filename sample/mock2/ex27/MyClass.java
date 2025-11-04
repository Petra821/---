public class MyClass {
    static String id = "1:";
    String name = "Duke ";
    public static void main(String[] args) {
        MyClass o1 = new MyClass();
        MyClass o2 = new MyClass();
        o2.id = "2:";
        o2.name = "James ";
        System.out.print(o1.id + o1.name + o2.id + o2.name);
        o1 = o2;
        o1.id = "3:";
        o1.name = "Scott ";
        System.out.println(o1.id + o1.name + MyClass.id + o2.name);
    }
}
