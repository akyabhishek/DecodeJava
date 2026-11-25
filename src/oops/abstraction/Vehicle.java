package oops.abstraction;

// An abstract class defines shared state and behavior, and it cannot be instantiated.
// An abstract method has no body. Every concrete subclass must implement it.
// fuel() is concrete, so Car and Bike inherit it. start() is abstract, so each subclass writes its own.
public abstract class Vehicle {
    private final String fuel;

    public Vehicle(String fuel) {
        this.fuel = fuel;
    }

    public String fuel() {
        return fuel;
    }

    public abstract void start();
}
