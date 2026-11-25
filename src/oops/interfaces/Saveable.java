package oops.interfaces;

// This default method has the same name and parameters as Printable.run().
// A class that implements both must override run(), because the two default bodies would conflict.
public interface Saveable {
    default void run() {
        System.out.println("save");
    }
}
