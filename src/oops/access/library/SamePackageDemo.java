package oops.access.library;

// Same package as LibraryItem, and not a subclass.
// public, protected, and package-private members are visible here. private members are not.
public class SamePackageDemo {
    public static void main(String[] args) {
        LibraryItem item = new LibraryItem();
        System.out.println(item.title);
        System.out.println(item.shelf);
        System.out.println(item.code);
        System.out.println(item.readTitle());
        System.out.println(item.readShelf());
        System.out.println(item.readCode());
        System.out.println(item.revealSecret());
    }
}
