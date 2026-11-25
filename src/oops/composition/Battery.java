package oops.composition;

// Composition is a has-a relationship: one object stores another and uses its methods.
// Battery is the part. It does not know which Laptop holds it.
public class Battery {
    private final int percent;

    public Battery(int percent) {
        this.percent = percent;
    }

    public String status() {
        return percent + "%";
    }
}
