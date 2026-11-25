package oops.polymorphism;

// Overloading is compile-time polymorphism: one method name, several parameter lists.
// The compiler selects the method from the number and types of the arguments.
public class Calculator {
    public int add(int left, int right) {
        return left + right;
    }

    public double add(double left, double right) {
        return left + right;
    }

    public int add(int first, int second, int third) {
        return first + second + third;
    }
}
