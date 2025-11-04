import java.io.FileWriter;
import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        methodA();
        methodB();
        try {
            methodC();
            methodD();
        } catch (IOException e) {
        }
    }
    public static void methodA() {
        try (FileWriter fw1 = new FileWriter("a.txt");
             FileWriter fw2 = new FileWriter("b.txt");) {
            fw1.write("a");
            fw2.write("b");
        } catch (IOException e) {}
    }
    public static void methodB() {
        try (var v = new FileWriter("c.txt");) {
            v.write("c");
        } catch (IOException e) {}
    }
    public static void methodC() throws IOException {
        FileWriter fw = new FileWriter("d.txt");
        try (fw) {
            fw.write("d");
        }
    }
    public static void methodD() throws IOException {
        FileWriter fw1 = new FileWriter("e.txt");
        try (fw1; FileWriter fw2 = new FileWriter("f.txt");) {
            // fw1 = new FileWriter("ng1.txt");
            // fw2 = new FileWriter("ng2.txt");
            fw1.write("e");
            fw2.write("f");
        }
    }
}
