package oops.interfaces;

// The array type is the interface. The loop calls the contract and does not name Staff or Invoice.
public class PayableDemo {
    public static void main(String[] args) {
        Payable[] payables = {new Staff(40000), new Invoice(1250.5)};
        for (Payable payable : payables) {
            System.out.println(payable.calculatePay());
        }
    }
}
