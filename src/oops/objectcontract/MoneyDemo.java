package oops.objectcontract;

import java.util.HashSet;
import java.util.Set;

// equals treats the two Money(10, 50) objects as the same amount.
// HashSet finds a bucket with hashCode, then uses equals to skip a value it already holds.
// The second 10.50 is not added, so the set size is 2.
public class MoneyDemo {
    public static void main(String[] args) {
        Money first = new Money(10, 50);
        Money second = new Money(10, 50);

        System.out.println(first);
        System.out.println(first.equals(second));

        Set<Money> amounts = new HashSet<>();
        amounts.add(first);
        amounts.add(second);
        amounts.add(new Money(5, 0));
        System.out.println(amounts.size());
    }
}
