package oops.inheritance;

// The parent class. A subclass inherits these members with extends.
// role() is the method a subclass can replace. describe() stays as written and calls role().
public class Person {
    protected final String name;

    public Person(String name) {
        this.name = name;
        System.out.println("Person: " + name);
    }

    public String role() {
        return "person";
    }

    public String describe() {
        return name + ": " + role();
    }
}
