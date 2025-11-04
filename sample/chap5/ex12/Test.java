class Test {
    int x; int y;
    Test(int x, int y) {
        this.x = x;
        this.y = y;
    }
    void print() {
        System.out.print(x + ":" + y);
    }
    public static void main(String[] args) {
        Test t = new Test(6, 9);
        System.out.print(x + ":" + y);
    }
}
