package oops.modern;

// A switch on a sealed type can name every permitted subtype. The compiler checks that none is missing.
// Each case binds the value as that subtype, so the body can call that subtype's methods.
public class SealedDemo {
    public static void main(String[] args) {
        System.out.println(describe(new JsonText("hello")));
        System.out.println(describe(new JsonNumber(12)));
    }

    static String describe(JsonValue value) {
        return switch (value) {
            case JsonText text -> text.text();
            case JsonNumber number -> Double.toString(number.number());
        };
    }
}
