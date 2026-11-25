package oops.modern;

// A sealed type names every direct subtype in permits.
// No class outside that list can implement JsonValue.
public sealed interface JsonValue permits JsonText, JsonNumber {
}
