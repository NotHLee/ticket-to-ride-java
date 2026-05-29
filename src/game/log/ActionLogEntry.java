package log;

/**
 * Immutable entry in the per-turn action log.
 *
 * @param turnNumber round number when the action happened (1-indexed)
 * @param playerName name of the player who took the action
 * @param description action-supplied summary of what was done
 */
public record ActionLogEntry(int turnNumber, String playerName, String description) {

    @Override
    public String toString() {
        return "Turn " + turnNumber + ": " + playerName + " " + description;
    }
}
