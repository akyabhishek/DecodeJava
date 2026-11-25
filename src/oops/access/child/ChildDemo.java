package oops.access.child;

// This class is outside the library package and does not extend LibraryItem.
// It can call only public members. ChildItem is the subclass, so it is the class that reads protected members.
public class ChildDemo {
    public static void main(String[] args) {
        ChildItem child = new ChildItem();
        child.printVisible();
    }
}
