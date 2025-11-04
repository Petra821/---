import com.a.*;
public class Main {
    public static void main(String[] args) {
        Shape[] shapes =
            { new Circle(), new Triangle(), new Square(), new Cube() };
        for (Shape s : shapes) {
            System.out.println(s.calcArea() + " sq cm");
        }
    }
}
