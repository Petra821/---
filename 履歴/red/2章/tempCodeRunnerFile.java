import java.util.ArrayList;
public class RedBook {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add(0,"A");
        list.add(0, "X"); // ここで例外が発生します
        list.add(1, "Y");
        list.add(2, Z");