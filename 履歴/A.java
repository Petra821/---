// 第7章
// 1
public interface A {
    boolean search(int[] data, int target);
}

public interface B extends A {
    @Override
    default boolean search(int[] data, int target) {
        int cnt = 0;
        for (int i :data) {
            if (i == target) {
                cnt++;
            }
        }
        return cnt > 0;
    }
}

public class C implements B {

}

public class Sample {
    public static void main(String... args) {
        if (new C().search(new int[]{1,2,3,7,9},
        Integer.parseInt(args[0]))) {
            System.out.println("B");
        }
    }
}


// 3
public class A implements AutoCloseable {
    private String name;
    public A(String name) {
        this.name = name;
    }
    public void close() throws Exception {
        System.out.println(name);
    }
}

public class Sample {
    public static void main(String[] args) throws Exception {
        try (A a = new A("A");
        A b = new A("B")) {
        } finally {
            System.out.println("C");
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