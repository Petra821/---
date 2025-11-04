// 第4章
// 3?
// public class RedBook {
//     public static void main(String[] args) {
//         Object obj = null;
//         System.out.println(obj);
//     }
// }

// 17★
// public class RedBook {
//     public static void main(String[] args) {
//         RedBook m = new RedBook();
//         System.out.println(m.calc(2,3));
//     }
//     private double calc(double a, int b) {
//         return (a + b) / 2;
//     }
//     private double calc(int a, double b) {
//         return (a + b) / 2;
//     }
// }
// 曖昧なメソッドの定義→コンパイルエラーになる


// 22★
// public class Sample {
//     static int num;
//     {
//         num = 10;
//     }
//     public Sample() {
//         num = 100;
//     }
// }
// public class RedBook {
//     public static void main(String[] args) {
//         System.out.println(Sample.num);
//     }
// }
// newしていない時に動けるのはstaticだけ

// 23★
// public class Sample {
//     void Sample() {
//         System.out.println("A");
//     }
//     Sample(String str) {
//         System.out.println(str);
//     }
// }
// public class RedBook {
//     public static void main(String[] args) {
//         Sample s = new Sample();
//     }
// }
// デフォルトコンストラクタが生成されていないため、明示する必要あり
// voidを付けてしまっているので、クラス名と同名のメソッドとして処理されている

// 26★
//package ex26;
//
//public class Parent {
//    int num = 10;
//}
//
//package other;
//import ex26.Parent;
//
//public class RedBook extends Parent {
//     public static void main(String[] args) {
//        System.out.pritnln(num);
//     }
//    }

// 27★
// 次のプログラムを確認してください。
//package other;
//
//public class Book {
//    private String isbn;
//    public void setIsbn(String isbn) {
//    	this.isbn = isbn;
//    }
//    protected void printInfo() {
//        System.out.println(isbn);
//    }
//}

// このクラスを利用する以下のプログラムをコンパイル、実行した時の結果として～（答え：コンパイルエラー）
// これと
//package ex27;
//import other.book;
//
//public class StoryBook extends Book {}
//
// これ
//package ex27;
//
//public class Main {
//    public static void main(String[] args) {
//        StoryBook story = new StoryBook();
//        story.setIsbn("xxx-x-xxxxxx-xx-x");
//        story.printInfo(); // protected
//    }
//}

// 28★
//public class Sample {
//    int num;
//    public Sample(int num) {
//        this.num = num;
//    }
//}

//public class RedBook {
//    public static void main(String[] args) {
//        Sample s = new Sample(10);
//        modify(s.num);
//        System.out.println(s.num);
//    }
//    private static void modify(int num) {
//        num *= 2;
//    }
//}

// 30★
//public class A {
//    public void test() {
//        System.out.println("A");
//    }
//}
//
//public class B extends A {
//    @Override
//    public void test() {
//        System.out.println("B");
//    }
//}

//public class RedBook {
//    public static void main(String[] args) {
//        A[] array = {new A(), new B(), new A(), new B()};
//        for (A a : array) {
//            if (a instanceof B b) {
//                a.test();
//            } else {
//                b.test();
//            }
//        }
//    }
//}


// 39★
//public record Data(String value) {
//    public Data {
//        if (this.value == null) {
//            System.out.println("value is null");
//        }
//    }
//}
//
//public class RedBook {
//    public static void main(String[] args) {
//        Data data = new Data(null);
//        System.out.println(data.value());
//    }
//}

// 40★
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