package log;

import java.util.ArrayList;
import java.util.List;

/**
 * Append-only log of player actions that completed successfully. One entry is
 * appended per executed {@code Action} (so a player who performs two cost-1
 * draws in their game-turn produces two lines).
 */
public class ActionLog {

    private final List<ActionLogEntry> entries = new ArrayList<>();

    public void append(ActionLogEntry entry) {
        entries.add(entry);
    }

    public List<ActionLogEntry> snapshot() {
        return List.copyOf(entries);
    }
}
