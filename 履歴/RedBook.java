// 第2章

// 26★
// public class RedBook {
//     public static void main(String[] args) {
//         String a = "abc";
//         String b = new String(a);

//         int count = 0;
//         if (a.intern() == "abc") {
//             count++;
//         }
//         if (b.intern() == "abc") {
//             count++;
//         }
//         if (a.intern() == b.intern()) {
//             count++;
//         }
//         System.out.println(count);
//     }
// }

// 31★
// public class Item {
//     String name;
//     int price = 100;
// }


// public class RedBook {
//     public static void main(String[] args) {
//         Item[] items = new Item[3];
//         int total = 0;
//         for (int i = 0; i < items.length; i++) {
//             total += items[i].price;
//         }
//         System.out.println(total);
//     }
// }
        

// 39★
// import java.util.ArrayList;
// public class RedBook {
//     public static void main(String[] args) {
//         ArrayList<String> list = new ArrayList<>();
//         list.add("A");
//         list.set(2, "B"); // ここで例外が発生します
//         list.add("C");
//         list.add("D");

//         for (String str : list) {
//             System.out.println(str);
//         }
//     }
// }

// 41★
// public class RedBook {
//     public static void main(String[] args) {

// 42★
import java.util.ArrayList;

public class RedBook {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        //list.add("D");

        for (String str : list) {
            if ("B".equals(str)) {
                list.remove(str); 
            } else {
                System.out.println(str);
            }
        }
    }
}


// public class RedBook {
//     public static void main(String[] args) {

// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {

// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {

// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {

// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {


// public class RedBook {
//     public static void main(String[] args) {