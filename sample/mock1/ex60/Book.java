record Book(int id, String title, String genre) {
    Book {
        genre = genre.toUpperCase();
    }
    public int id() {
        return id + 100;
    }
    public String getTitle() {
        return title.trim();
    }
}
class Main {
    public static void main(String[] args) {
        Book b1 = new Book(1, " Java for Beginners ", "Technology ");
        Book b2 = new Book(2, " History of Japan", "History ");
        Book b3 = new Book(3, " Breakfast recipes ", "Food ");
        b1.genre = " Computer";
        System.out.print(b1.id() + b1.title() + b1.genre());
        b2 = b3;
        System.out.print(b2.id()+ b2.title() + b2.genre());
    }
}
