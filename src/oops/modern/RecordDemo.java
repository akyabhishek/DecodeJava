package oops.modern;

// The generated equals compares the components, so two Coordinate(1, 2) values are equal.
// The compact constructor rejects a negative component before the record exists.
public class RecordDemo {
    public static void main(String[] args) {
        Coordinate first = new Coordinate(1, 2);
        Coordinate second = new Coordinate(1, 2);

        System.out.println(first);
        System.out.println(first.x());
        System.out.println(first.equals(second));

        try {
            new Coordinate(-1, 0);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
