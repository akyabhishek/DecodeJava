package oops.initialization;

// The first new Derived() loads Base and Derived, so both static blocks run.
// The second object skips the static blocks and runs only the instance blocks and constructors.
public class InitOrderDemo {
    public static void main(String[] args) {
        System.out.println("creating first");
        new Derived();
        System.out.println("creating second");
        new Derived();
    }
}
