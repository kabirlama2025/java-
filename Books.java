class Book {
    String title;
    String author;
    Book(String t, String a) {
        title = t;
        author = a;
    }
    void showBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

public class Books {
    public static void main(String[] args) {
        Book b1 = new Book("Java", "Joshua Bloch");
        b1.showBook();
    }
}
