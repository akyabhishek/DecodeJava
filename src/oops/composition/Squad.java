package oops.composition;

import java.util.ArrayList;
import java.util.List;

// Composition can hold many parts. A Squad has players, and a Squad is not a Player.
public class Squad {
    private final List<Player> players = new ArrayList<>();

    public void add(Player player) {
        players.add(player);
    }

    public String names() {
        StringBuilder builder = new StringBuilder();
        for (Player player : players) {
            if (builder.length() > 0) {
                builder.append(", ");
            }
            builder.append(player.name());
        }
        return builder.toString();
    }
}
