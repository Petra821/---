import com.a.*;
public class Main {
    public static void main(String[] args) {
        Shape obj = new Cube();
        // Cubeクラスに定義されたcalcArea()にアクセス
        System.out.println("Cube : " + obj.calcArea());
        // Shapeクラスに定義されたtoString()にアクセス
        System.out.println("Shape: " + obj.toString());
    }
}
