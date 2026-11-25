package oops.abstraction;

// The variable type is the abstract class. The objects are the concrete subclasses.
// start() runs the subclass body. new Vehicle(...) is illegal because Vehicle is abstract.
public class AbstractionDemo {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bike = new Bike();
        car.start();
        bike.start();
    }
}
