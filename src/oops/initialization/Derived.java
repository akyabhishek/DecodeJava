package oops.initialization;

// A subclass is initialized after its parent.
// Static order is parent, then child, and that happens once.
// For each object the order is parent instance block, parent constructor, child instance block, child constructor.
// The compiler inserts super() at the start of this constructor, so Base finishes before this body runs.
public class Derived extends Base {
    static {
        System.out.println("derived static block");
    }

    {
        System.out.println("derived instance block");
    }

    public Derived() {
        System.out.println("derived constructor");
    }
}
