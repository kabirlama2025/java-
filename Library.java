class Boooks {
    String title;
    String author;
    String ISBN;

    void showDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
    }
}

public class Library {
    public static void main(String[] args) {

        Boooks b1 = new Boooks();
        b1.title = "The Great Gatsby";
        b1.author = "Scott Fitzgerald ";
        b1.ISBN = "1";

        Boooks b2 = new Boooks();
        b2.title = "1984 ";
        b2.author = "George Orwell";
        b2.ISBN = "2";

        Boooks b3 = new Boooks();
        b3.title = "To Kill a Mockingbird";
        b3.author = "Harper Lee";
        b3.ISBN = "3";

        Boooks b4 = new Boooks();
        b4.title = "Pride and Prejudice";
        b4.author = "Jane Austen ";
        b4.ISBN = "4";

        Boooks b5 = new Boooks();
        b5.title = "Norwegian Wood  ";
        b5.author = "Haruki Murakami";
        b5.ISBN = "5";

        b1.showDetails();
        b2.showDetails();
        b3.showDetails();
        b4.showDetails();
        b5.showDetails();
    }
}