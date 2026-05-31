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

    /**
     * Appends one entry to the end of the log.
     *
     * @param entry the entry to append
     */
    public void append(ActionLogEntry entry) {
        entries.add(entry);
    }

    /**
     * Returns an immutable copy of the log entries in insertion order.
     *
     * @return a snapshot of the current log entries
     */
    public List<ActionLogEntry> snapshot() {
        return List.copyOf(entries);
    }
}
