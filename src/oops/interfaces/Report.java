package oops.interfaces;

// A class can implement more than one interface.
// InterfaceName.super.method() calls that interface's default body from the override.
public class Report implements Printable, Saveable {
    @Override
    public void run() {
        Printable.super.run();
        Saveable.super.run();
    }
}
