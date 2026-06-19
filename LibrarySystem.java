class LibraryItem {
    String title;
    String author;
    int id;

    LibraryItem(String title, String author, int id) {
        this.title = title;
        this.author = author;
        this.id = id;
    }

    void getInfo() {
        System.out.println("ID: " + id + " | Title: " + title + " | Author: " + author);
    }
}

class Book extends LibraryItem {
    int pages;

    Book(String title, String author, int id, int pages) {
        super(title, author, id);
        this.pages = pages;
    }

    @Override
    void getInfo() {
        super.getInfo();
        System.out.println("Type: Book | Pages: " + pages);
    }
}

class Magazine extends LibraryItem {
    String frequency;

    Magazine(String title, String author, int id, String frequency) {
        super(title, author, id);
        this.frequency = frequency;
    }

    @Override
    void getInfo() {
        super.getInfo();
        System.out.println("Type: Magazine | Publication Frequency: " + frequency);
    }
}

class Newspaper extends LibraryItem {
    int issueNumber;

    Newspaper(String title, String author, int id, int issueNumber) {
        super(title, author, id);
        this.issueNumber = issueNumber;
    }

    @Override
    void getInfo() {
        super.getInfo();
        System.out.println("Type: Newspaper | Issue Number: " + issueNumber);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        LibraryItem[] catalog = {
            new Book("football Hack", "CR7", 7, 777),
            new Magazine("God gifted", "Messi", 10, "Monthly"),
            new Newspaper("The issue", "Neymar", 11, 1111)
        };

        for (LibraryItem item : catalog) {
            item.getInfo();
            System.out.println();
        }
    }
}
