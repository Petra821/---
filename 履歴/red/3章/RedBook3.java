// 第3章　途中から

// 9
// class Sample {
//     private int num;
//     private String name;
//     public Sample(int num, String name) {
//         this.num = num;
//         this.name = name;
//     }
//     public boolean equals(Object obj) {
//         if (obj == null) {
//             return false;
//         }
//         if (obj instanceof Sample) {
//             Sample s = (Sample) obj;
//             return s.num ==this.num; 
//         }
//         return false;
//     }
// }


// public class RedBook3 {
//     public static void main(String[] args) {
//         Sample a = new Sample(10, "a");
//         Sample b = new Sample(10, "b");
//         System.out.println(a.equals(b));
//     }
// }

// 10
class Sample {
    private int num;
    public Sample(int num) {
        this.num = num;
    }
    public boolean equals(Sample obj) {
        if (obj == null) {
            return false;
        }
        return this.num == obj.num;
    }
}


public class RedBook3 {
    public static void main(String[] args) {
        Object a = new Sample(10);
        Object b = new Sample(10);
        System.out.println(a.equals(b));
    }
}


// 30
// public class RedBook {
//     public static void main(String[] args) {
//         for (int i = 0; i == 0; i++) {
//             System.out.println(i);
//         }
//     }
// }


//31
// public class RedBook {
//     public static void main(String[] args) {
//         for (int i= 0, j = 0; i < 3 && j < 5; i++) {
//             System.out.println(i++);
//             j += i;
//         }
//     }
// }


// 32
// public class RedBook {
//     public static void main(String[] args) {      
//         for (int i = 0; i < 3; i++,period()) {
//             System.out.print(i);
//         }
//     }
//     private static void period() {
//         System.out.print(",");
//     }
// }


// 33
// public class RedBook {
//     public static void main(String[] args) {
//         int array[][] = new int[][]{{1,2},{2,3,4}};
//         int total = 0;
//         for(int i = 0; i < array.length; i++) {
//             for (  int j = i; j < array[i].length; j++) {
//                 total += array[i][j];
//             }
//         }
//         System.out.println(total);
//     }
// }


// 34 ★
// public class RedBook {
//     public static void main(String[] args) {
//         String[][] array = new String[2][];
//         array[0] = new String[2];
//         array[1] = new String[5];
//         int i = 97;
//         for (int a = 0; a < array.length; a++) {
//             for (int b = 0; b < array.length; b++) {
//                 array[a][b] ="" + i;
//                 i++;
//             }
//         }
//         for (String[] tmp : array) {
//             for (String s : tmp) {
//                 System.out.print(s + " ");
//             }
//             System.out.println();
//         }
//     }
// }


// 36
// public class RedBook {
//     public static void main(String[] args) {
//         String[][] array = {{ "A", "B", "C" }};
//         for (Object obj : array) {
//             System.out.print(obj);
//         }
//     }
// }

// 36-2
// public class RedBook {
//     public static void main(String[] args) {
//         String[] array = { "A", "B", "C" };
//         for (Object obj : array) {
//             System.out.print(obj);
//         }
//     }
// }


// 37
// public class RedBook {
//     public static void main(String[] args) {
//         String[] array = {"A", "B", "C"};
//         for (String str : array) {
//             str = "D";
//         }
//         for (String str : array) {
//             System.out.print(str);
//         }
//     }
// }

// 37-2
// public class RedBook {
//     public static void main(String[] args) {
//         String[] array = {"A", "B", "C"};
//         for (String str : array) {
//             str = "D";
//             System.out.print(str);
//         }
//     }
// }


// 39-error
// public class RedBook {
//     public static void main(String[] args) {
//         int[] array = {1, 2, 3, 4, 5};
//         int x = array.length;
//         do {
//             x--;
//             System.out.println(array[x]);
//         } while( 0 <= x );
//     }
// }

// 39
// public class RedBook {
//     public static void main(String[] args) {
//         int[] array = {1, 2, 3, 4, 5};
//         int x = array.length;
//         while( 0 < x ) {
//             System.out.println(array[--x]);
//         }
//     }
// }

// 40
// public class RedBook {
//     public static void main(String[] args) {
//         String[] array = {"A", "B"};
//         for (String a : array) {
//             for (String b : array) {
//                 if ("B".equals(b))
//                 break;
//                 System.out.print(b);
//             }
//         }
//     }
// }

// 41
// public class RedBook {
//     public static void main(String[] args) {
//         int[] array = {1, 2, 3, 4, 5};
//         int total = 0;
//         for (int i : array) {
//             if(i % 2 == 0)
//             continue;
//             total += i;
//         }
//         System.out.println(total);
//     }
// }


// 43
// public class RedBook {
//     public static void main(String[] args) {
//         int total = 0;
//         a : for (int i = 0; i < 5; i++) {
//             b : for (int j = 0; j < 5; j++) {
//                 if (i % 2 == 0) continue a;
//                 if (3 < j) break b;
//                 total += j;
//             }
//         }
//         System.out.println(total);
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


//public class Sample {
//    public static void main(String[] args) {
//        int[] nums = {1, 2, 3};
//        System.out.println(nums[3]); // ← ここで例外
//    }
//}