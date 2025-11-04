// 第4章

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


// public class Sample {
//     public static void main(String[] args) {
//         int[] nums = {1, 2, 3};
//         try {
//             System.out.println(nums[3]); // ← ここで例外
//         } catch (ArrayIndexOutOfBoundsException e) {
//             System.out.println("配列はみ出しちゃったよ！？" + e.getMessage());
//         }
//     }
// }

public class Sample {
    public static void main(String[] args) {
        String s1 = new String("Hello");
        String s2 = s1.intern();
        String s3 = "Hello";
        String s4 = s3.intern();
        String s5 = "Hello";
        String s6 = new String("Hello");
    
        System.out.println(s1 == s5);
        System.out.println(s2 == s4);
        System.out.println(s3 == s5);
        System.out.println(s1 == s6);
        System.out.println((s2 == s3) == (s4 == s5));
        System.out.println((s2 == s3) && (s4 == s5));
        // System.out.println(s2 == s3 == s4 == s5); NG
        // ==は二つのオブジェクト（または値）しか比較できない
        // 
    }
}