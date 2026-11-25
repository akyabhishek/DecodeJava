package oops.polymorphism;

// Each call is bound from its arguments before the program runs.
// add(2, 3) uses the two-int method, add(2.5, 3.5) the doubles, and add(1, 2, 3) the three-int method.
public class OverloadDemo {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(2, 3));
        System.out.println(calculator.add(2.5, 3.5));
        System.out.println(calculator.add(1, 2, 3));
    }
}
