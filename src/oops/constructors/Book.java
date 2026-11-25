package oops.constructors;

// A constructor runs on new and sets the object's starting state.
// Overloading means several constructors share a name and differ by their parameters.
// this(...) calls another constructor of this class and must be the first statement.
public class Book {
    private final String title;
    private final int pages;

    public Book() {
        this("Untitled", 0);
    }

    public Book(String title) {
        this(title, 0);
    }

    // The only constructor that assigns the fields. The others delegate to it.
    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    // A copy constructor builds a new Book from the values of an existing one.
    public Book(Book other) {
        this(other.title, other.pages);
    }

    @Override
    public String toString() {
        return title + " (" + pages + " pages)";
    }
}
