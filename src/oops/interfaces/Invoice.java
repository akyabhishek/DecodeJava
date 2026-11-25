package oops.interfaces;

// A second implementation of the same contract. An invoice is not a subclass of Staff.
public class Invoice implements Payable {
    private final double amount;

    public Invoice(double amount) {
        this.amount = amount;
    }

    @Override
    public double calculatePay() {
        return amount;
    }
}
