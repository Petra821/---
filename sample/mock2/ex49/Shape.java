public class Shape {
    void calcArea(double radius) throws RuntimeException {
        double d = Math.pow(radius, 2) * 3.14;
        System.out.print("Circle:" + d + " : ");
    }
    void calcArea(double height, double width)
                                throws Exception {     // (A)
        double d =  height * width;
        System.out.print("Rectangle:" + d + " : ");
    }
    public static void main(String[] args) {
        Shape s = new Shape();
        try {                                          // (B)
            s.calcArea(2.0);
        } finally {
            System.out.print("Done");
        }
    }
}
