public class Main {
    public static void main(String[] args) {
        try {
            throw new MyException("MyException");
        } catch (MyException e) {
            // insert code here
        }
    }
}
class MyException extends Exception {
    public MyException(String message) { super(message); }
}
