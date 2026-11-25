package oops.staticfinal;

// static means the member belongs to the class and is shared by every object.
// final on a field means it is assigned once. final on a method means a subclass cannot override it.
// A static block runs once, when the class is loaded, before any constructor.
public class Counter {
    // One count for the class, not one per object.
    private static int created;
    // One id per object. The constructor is the only place it can be assigned.
    private final int id;

    static {
        System.out.println("Counter class loaded");
    }

    public Counter() {
        created = created + 1;
        id = created;
    }

    public static int created() {
        return created;
    }

    public int id() {
        return id;
    }

    // A subclass may call this method. It cannot override it.
    public final void printId() {
        System.out.println("id " + id);
    }
}
