package oops.interfaces;

// A default method is an interface method that already has a body. A class may keep it or override it.
// A static interface method belongs to the interface. Call it as Printable.mark(...), not on an object.
public interface Printable {
    default void run() {
        System.out.println("print");
    }

    static String mark(String value) {
        return "[" + value + "]";
    }
}
