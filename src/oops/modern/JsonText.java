package oops.modern;

// Each permitted type must itself be final, sealed, or non-sealed.
// final closes this branch: JsonText has no subclass.
public final class JsonText implements JsonValue {
    private final String text;

    public JsonText(String text) {
        this.text = text;
    }

    public String text() {
        return text;
    }
}
