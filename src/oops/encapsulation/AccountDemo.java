package oops.encapsulation;

// Callers use the public methods. They never assign balance.
// A withdrawal larger than the balance is rejected, so the stored balance does not change.
public class AccountDemo {
    public static void main(String[] args) {
        Account account = new Account(100);
        account.deposit(50);
        account.withdraw(30);
        System.out.println(account.balance());

        try {
            account.withdraw(1000);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println(account.balance());
    }
}
