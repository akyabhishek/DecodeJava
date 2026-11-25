package oops.polymorphism;

// Overriding is runtime polymorphism: a subclass replaces a parent method.
// area() is that method. A variable of type Shape can call it.
public class Shape {
    public double area() {
        return 0;
    }
}
