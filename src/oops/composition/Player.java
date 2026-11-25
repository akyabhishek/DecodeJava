package oops.composition;

// A part that a Squad stores. Player does not know about the squad.
public class Player {
    private final String name;

    public Player(String name) {
        this.name = name;
    }

    public String name() {
        return name;
    }
}
