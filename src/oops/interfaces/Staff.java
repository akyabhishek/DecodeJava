package oops.interfaces;

// implements Payable, so this class must provide calculatePay(). The amount here is a salary.
public class Staff implements Payable {
    private final double salary;

    public Staff(double salary) {
        this.salary = salary;
    }

    @Override
    public double calculatePay() {
        return salary;
    }
}
