package oops.access.child;

import oops.access.library.LibraryItem;

// A subclass in another package can use the public and protected members.
// The package-private code and the private secret are not visible in this class.
// revealSecret() is public, so the hidden value is available without reading the field.
public class ChildItem extends LibraryItem {
    public void printVisible() {
        System.out.println(title);
        System.out.println(shelf);
        System.out.println(readShelf());
        System.out.println(revealSecret());
    }
}
