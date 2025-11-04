public class Main {
    public static void main(String[] args) {
        try {
            new Main().x(null);
        } catch(RuntimeException ex) {}
    }
    public void x(String s) throws NullPointerException {
        if(s == null) {
            throw new NullPointerException();
        } else {
            throw new Exception();
        }
    }
}
