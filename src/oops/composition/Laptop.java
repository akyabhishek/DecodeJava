package oops.composition;

// Laptop has a Battery. It is not a subclass of Battery, so the battery is a field.
// status() delegates the charge reading to that battery.
public class Laptop {
    private final Battery battery;

    public Laptop(Battery battery) {
        this.battery = battery;
    }

    public String status() {
        return "laptop battery " + battery.status();
    }
}
