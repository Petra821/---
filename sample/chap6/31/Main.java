import java.util.*;
public class Main {
    public static void main(String[] args) {
        List<String> safeList = new ArrayList<>();
        safeList.add("Generics");
    //  safeList.add(5.0);
        List unsafeList = new ArrayList();
        unsafeList.add("Non-Generics");
        unsafeList.add(1.4);
        for (int i = 0; i < unsafeList.size(); i++) {
          System.out.println((String)unsafeList.get(i));
        }
    }
}
