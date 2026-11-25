package oops.modern;

// The other permitted type. final, so this branch also has no subclass.
public final class JsonNumber implements JsonValue {
    private final double number;

    public JsonNumber(double number) {
        this.number = number;
    }

    public double number() {
        return number;
    }
}
