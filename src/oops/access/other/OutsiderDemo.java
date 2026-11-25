package oops.access.other;

import oops.access.library.LibraryItem;

// An unrelated class in another package can use only the public members.
public class OutsiderDemo {
    public static void main(String[] args) {
        LibraryItem item = new LibraryItem();
        System.out.println(item.title);
        System.out.println(item.readTitle());
        System.out.println(item.revealSecret());
    }
}
