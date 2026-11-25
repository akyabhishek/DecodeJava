package oops.enums;

// An enum is a fixed set of constants. Each name is the only instance of that constant.
// The constructor runs once per constant when the enum is loaded. new OrderStatus(...) is not allowed.
public enum OrderStatus {
    NEW("accepted"),
    PAID("payment captured"),
    SHIPPED("left warehouse"),
    CANCELLED("stopped");

    private final String detail;

    OrderStatus(String detail) {
        this.detail = detail;
    }

    public String detail() {
        return detail;
    }
}
