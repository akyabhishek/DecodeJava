package oops.initialization;

// Class initialization runs in a fixed order.
// A static block runs once, when the class is loaded.
// An instance block runs once per object, before the constructor body.
public class Base {
    static {
        System.out.println("base static block");
    }

    {
        System.out.println("base instance block");
    }

    public Base() {
        System.out.println("base constructor");
    }
}
