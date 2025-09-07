import java.util.*;

class Book {
    private int bookId;
    private String title;
    private String author;

    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    public int getBookId() {
        return bookId;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {   
        this.author = author;
    }
}

abstract class LibraryMember {
    protected int memberId;
    protected String name;
    protected List<Book> borrowedBooks = new ArrayList<>();

    LibraryMember(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public abstract void borrowBook(Book book);
}

class StudentMember extends LibraryMember implements Notifyable {
    final int limit = 3;

    StudentMember(int memberId, String name) {
        super(memberId, name);
    }

    @Override
    public void borrowBook(Book book) {
        if (borrowedBooks.size() < limit) {
            borrowedBooks.add(book);
        }
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Notification sent to " + name + ": " + message);
    }
}

class FacultyMember extends LibraryMember implements Notifyable {
    final int limit = 5;

    FacultyMember(int memberId, String name) {
        super(memberId, name);
    }

    @Override
    public void borrowBook(Book book) {
        if (borrowedBooks.size() < limit) {
            borrowedBooks.add(book);
        }
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Notification sent to " + name + ": " + message);
    }
}

interface Notifyable {
    void sendNotification(String message);
}

public class Main30 {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");
        Book b3 = new Book(103, "C++ Primer", "Bjarne Stroustrup");
        Book b4 = new Book(104, "Database Systems", "Elmasri");

        StudentMember s1 = new StudentMember(1, "Amit");
        s1.borrowBook(b1);
        s1.borrowBook(b2);

        FacultyMember f1 = new FacultyMember(2, "Prof. Singh");
        f1.borrowBook(b1);
        f1.borrowBook(b2);
        f1.borrowBook(b3);
        f1.borrowBook(b4);

        System.out.println("StudentMember " + s1.name + " borrowed " + s1.borrowedBooks.size() + " books");
        System.out.println("FacultyMember " + f1.name + " borrowed " + f1.borrowedBooks.size() + " books");

        s1.sendNotification("Return books within 7 days");
        f1.sendNotification("Return books within 14 days");
    }
}
