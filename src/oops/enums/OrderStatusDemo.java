package oops.enums;

// values() returns the constants in declaration order. ordinal() is that position, starting at 0.
// name() is the constant's declared name. valueOf finds the constant with that name.
// A switch on an enum selects a branch from the constant.
public class OrderStatusDemo {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.PAID;
        System.out.println(status + ": " + status.detail());

        for (OrderStatus value : OrderStatus.values()) {
            System.out.println(value.ordinal() + " " + value.name());
        }

        System.out.println(OrderStatus.valueOf("SHIPPED"));
        System.out.println(label(status));
    }

    static String label(OrderStatus status) {
        switch (status) {
            case NEW:
                return "new";
            case PAID:
                return "paid";
            case SHIPPED:
                return "shipped";
            case CANCELLED:
                return "cancelled";
            default:
                throw new IllegalStateException(status.name());
        }
    }
}
