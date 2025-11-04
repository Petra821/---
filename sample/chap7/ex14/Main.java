public class Main {
    public static void main(String[] args) {
        try {
            throw new MyException("MyEx");
        } catch(Exception e) {
            System.out.println( /* insert code here */ );
        }
    }
}
