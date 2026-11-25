package oops.staticfinal;

// A subclass inherits the parent's members and can add its own.
// printId is final, so this class can call it and cannot replace it.
public class SubCounter extends Counter {
    public String label() {
        return "counter " + id();
    }
}
