import com.a.Cube;
import com.a.Shape;
import com.a.Square;
public class Main {
    public static void main(String[] args) {
        Shape obj1 = new Cube();
        Square s1 = (Square)obj1;
        Cube c1 = (Cube)obj1;
        c1.calcVolume();          // OK

        Shape obj2 = new Square();
        Square s2 = (Square)obj2;
        Cube c2 = (Cube)obj2;     // ClassCastException
    }
}
