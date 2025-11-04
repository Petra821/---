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

// 32
// public class RedBook {
//     public static void main(String[] args) {
//         String[] array = {"A","B","C","D"};
//         array[0] = null;
//         for (String str : array) {
//             System.out.println(str);
//         }
//     }
// } 

// 34
// public class RedBook1 {
//     public static void main(String[] args) {
//         String[][] array = {{ "A","B" }, null, { "C", "D", "E" }};
//         int total = 0;
//         for (String[] tmp : array) {
//             System.out.println(tmp);
//             total += tmp.length;
//         }
//         System.out.println(total);
//     }
// }

// 39★
// import java.util.ArrayList;
// public class RedBook {
//     public static void main(String[] args) {
//         ArrayList<String> list = new ArrayList<>();
//         list.add(0,"A");
//         list.add(0, "X"); 
//         list.add(1, "Y");
//         list.add(2, "Z");
//         for (String str : list) {
//             System.out.println(str);
//         }
//     }
// }

// 39★
// import java.util.ArrayList;
// public class RedBook {
//     public static void main(String[] args) {
//         ArrayList<String> list = new ArrayList<>();
//         list.add("A");
//         list.add(2, "B"); // ここで例外が発生します
//         list.add("C");
//         list.add("D");

//         for (String str : list) {
//             System.out.println(str);
//         }
//     }
// }

// 41★
// public class Item {
//     private String name;
//     private int price;
//     public Item(String name,int price) {
//         this.name = name;
//         this.price = price;
//     }
//     public boolean equals(Object obj) {
//         if (obj instanceof Item) {
//             Item tmp = (Item) obj;
//             if (tmp.name.equals(this.name)) {
//                 return true;
//             }
//         }
//         return false;
//     }
//     public String getName() {
//         return name;
//     }
// }

// import java.util.ArrayList;

// public class RedBook {
//     public static void main(String[] args) {
//         ArrayList<Item> list = new ArrayList<>();
//         list.add(new Item("A", 100));
//         list.add(new Item("B", 200));
//         list.add(new Item("C", 300));
//         list.add(new Item("A", 100));
//         list.remove(new Item("A", 500));
//         for (Item item : list) {
//             System.out.println(item.getName());
//         }
//     }
// }
        




//42★
import java.util.ArrayList;

public class RedBook1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");

        for (String str : list) {
            if ("B".equals(str)) {
                list.remove(str);
            } else {
                System.out.println(str);
            }
        }
    }
}

// 43★
// import java.util.ArrayList;

// public class RedBook {
//     public static void main(String[] args) {
//         ArrayList<String> list = new ArrayList<>();
//         list.add("A");
//         list.add("B");
//         list.add("C");
//         list.add("D");
//         list.add("E");
//         for (String str : list) {
//             if ("C".equals(str)) {
//                 list.remove(str);
//             }
//         }
//         for (String str : list) {
//             System.out.println(str);
//         }
//     }
// }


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