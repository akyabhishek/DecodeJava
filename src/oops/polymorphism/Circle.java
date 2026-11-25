package oops.polymorphism;

// Replaces Shape.area() with the circle formula.
// radius() exists only on Circle, so a Shape variable cannot call it without a cast.
public class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    public double radius() {
        return radius;
    }
}
