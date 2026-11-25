package oops.polymorphism;

// The variable type is Shape. The object's class chooses which area() runs.
// instanceof tests the real object. A cast then allows methods declared only on that class.
public class OverrideDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(1);
        Shape box = new Rectangle(3, 4);

        // Same call, two bodies: Circle.area() and Rectangle.area().
        System.out.println(circle.area());
        System.out.println(box.area());

        if (circle instanceof Circle) {
            Circle exact = (Circle) circle;
            System.out.println(exact.radius());
        }

        // box is a Rectangle, so this test is false.
        if (box instanceof Circle) {
            System.out.println("box is a circle");
        } else {
            System.out.println("box is not a circle");
        }
    }
}
