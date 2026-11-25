package oops.abstraction;

// A concrete subclass. It supplies the start() body that Vehicle left abstract.
public class Car extends Vehicle {
    public Car() {
        super("petrol");
    }

    @Override
    public void start() {
        System.out.println("car starts on " + fuel());
    }
}
