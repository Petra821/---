class Book {
    private String genre = "N/A";
    private String title ="A Book";
    Book() {}
    Book(String genre, String title) {
        this.genre = genre;
        this.title = title;
    }
    public String getGenre() { return genre; }
    public String getTitle() { return title; }
}
record Music(String genre,String composer) {}
class Main {
    public static void main(String... args) {
      /*
        insert code here
      */
    }
}
