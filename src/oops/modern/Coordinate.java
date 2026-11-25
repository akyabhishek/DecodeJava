package oops.modern;

// A record is a final class that carries immutable data.
// The compiler writes the constructor, the x() and y() accessors, and equals, hashCode, and toString.
// A compact constructor can check the values. The components are assigned after this body returns.
public record Coordinate(int x, int y) {
    public Coordinate {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("x and y must be >= 0");
        }
    }
}
