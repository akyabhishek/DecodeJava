package oops.inheritance;

// extends Person means an Employee is a Person and inherits name, role(), and describe().
// super(name) calls the parent constructor and must be the first statement.
// @Override replaces role() for Employee objects. super.role() calls the parent body instead.
public class Employee extends Person {
    private final String department;

    public Employee(String name, String department) {
        super(name);
        this.department = department;
        System.out.println("Employee: " + department);
    }

    @Override
    public String role() {
        return "employee";
    }

    // A method added by the subclass. Person does not have department().
    public String department() {
        return department;
    }

    public String parentRole() {
        return super.role();
    }
}
