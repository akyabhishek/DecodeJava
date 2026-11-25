package oops.inheritance;

// describe() comes from Person. The role() it calls is Employee's override, so the text says "employee".
// parentRole() uses super and therefore returns Person's "person".
public class InheritanceDemo {
    public static void main(String[] args) {
        Employee employee = new Employee("Asha", "Engineering");
        System.out.println(employee.describe());
        System.out.println(employee.department());
        System.out.println(employee.parentRole());
    }
}
