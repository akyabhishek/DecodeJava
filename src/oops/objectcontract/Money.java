package oops.objectcontract;

import java.util.Objects;

// Object gives every class equals, hashCode, and toString. Those versions use object identity.
// A value type replaces them so two objects match when their amounts match.
// equals and hashCode must use the same fields: equal objects need the same hash code.
// The fields are final, so an amount that compared equal cannot change later.
public final class Money {
    private final int rupees;
    private final int paise;

    public Money(int rupees, int paise) {
        this.rupees = rupees;
        this.paise = paise;
    }

    @Override
    public boolean equals(Object other) {
        // Same object. No need to compare the fields.
        if (this == other) {
            return true;
        }
        // null or a different class is not this amount.
        if (!(other instanceof Money)) {
            return false;
        }
        Money money = (Money) other;
        return rupees == money.rupees && paise == money.paise;
    }

    @Override
    public int hashCode() {
        // Same fields as equals, so equal amounts land in the same hash bucket.
        return Objects.hash(rupees, paise);
    }

    @Override
    public String toString() {
        return rupees + "." + paise;
    }
}
