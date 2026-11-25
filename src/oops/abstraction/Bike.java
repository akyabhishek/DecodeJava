package oops.abstraction;

// Another concrete subclass. Its start() body is separate from Car's.
public class Bike extends Vehicle {
    public Bike() {
        super("electric");
    }

    @Override
    public void start() {
        System.out.println("bike starts on " + fuel());
    }
}
