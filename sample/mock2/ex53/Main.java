class Product {}
class Book extends Product {}
class EBook extends Book {}
class Clothes extends Product {}
public class Main {
    public static void main(String[] args) {
        Product p = new Book();
        System.out.print(hasBook(p) && hasEBook(p));
        p = new Clothes();
        System.out.print(hasClothes(p));
        p = new EBook();
        System.out.print(!(hasClothes(p)) && hasEBook(p));
        Product b = (Book)p;                               // (A)
        if(hasEBook(p)) System.out.print(true);
        if(hasClothes(p)) System.out.print(true);
    }
    public static boolean hasBook(Product p) {
        return p instanceof Book;
    }
    public static boolean hasEBook(Product p) {
        return p instanceof EBook;
    }
    public static boolean hasClothes(Product p) {
        return p instanceof Clothes;
    }
}
