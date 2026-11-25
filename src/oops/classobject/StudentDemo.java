package oops.classobject;

// new allocates a separate object. Writing one object's fields does not write the other object's fields.
public class StudentDemo {
    public static void main(String[] args) {
        Student first = new Student();
        first.name = "Asha";
        first.marks = 80;

        Student second = new Student();
        second.name = "Ravi";
        second.marks = 65;

        first.print();
        second.print();

        // Only first changes. second still holds 65.
        first.marks = 90;
        first.print();
        second.print();
    }
}
