package oops.constructors;

// The arguments in each new expression select which constructor runs.
// All four still finish in the constructor that assigns title and pages.
public class BookDemo {
    public static void main(String[] args) {
        Book untitled = new Book();
        Book titled = new Book("Java");
        Book full = new Book("Java", 320);
        Book copy = new Book(full);

        System.out.println(untitled);
        System.out.println(titled);
        System.out.println(full);
        System.out.println(copy);
    }
}
