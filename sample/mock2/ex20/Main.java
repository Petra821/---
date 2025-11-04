import java.util.Arrays;
public class Main {
    public static void main(String... args) {
        double[] oldPrice = {7.95, 10.0, 25.99};
        double[] newPrice = new double[oldPrice.length];
        for (int i = 0; i < oldPrice.length; i++) {
            if (oldPrice[i] < 10) newPrice[i] = oldPrice[i] += 2;
            else if (oldPrice[i] > 20) newPrice[i] = --oldPrice[i];
            else newPrice[i] = ++oldPrice[i];
        }
        System.out.println(Arrays.toString(newPrice));
    }
}
