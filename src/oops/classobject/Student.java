package oops.classobject;

// A class is a template. It declares fields and methods, and it stores no student's data by itself.
// An object is one Student created with new. Each object has its own copy of the instance fields.
public class Student {
    public String name;
    public int marks;

    public void print() {
        System.out.println(name + " scored " + marks);
    }
}
