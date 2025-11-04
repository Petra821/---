public interface Test {
    String TEST_NAME = "Test";
    double TEST_VALUE = 5.0;
    static double calc() {
        return TEST_VALUE * TEST_VALUE;
    }
}
class Main implements Test {
    public static void main(String[] args) {
        Main m = new Main();
        // insert code here
    }
}
