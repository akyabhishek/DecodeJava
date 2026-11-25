package oops.encapsulation;

// Encapsulation keeps the data private and changes it only through methods.
// balance cannot be assigned from outside this class. deposit and withdraw check the value first.
public class Account {
    private int balance;

    public Account(int openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("opening balance must be >= 0");
        }
        this.balance = openingBalance;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("deposit must be > 0");
        }
        balance += amount;
    }

    public void withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("withdrawal must be > 0");
        }
        // Reject the change. The field stays at the last valid balance.
        if (amount > balance) {
            throw new IllegalArgumentException("insufficient balance");
        }
        balance -= amount;
    }

    public int balance() {
        return balance;
    }
}
