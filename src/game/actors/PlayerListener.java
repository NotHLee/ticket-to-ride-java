package actors;

/**
 * Observer for state changes on a {@link Player}. UI components implement this
 * to refresh when the player's hand, score, or completed tickets change.
 *
 * @author Hao Yang
 */
public interface PlayerListener {

    /**
     * Called whenever the observed player's state changes.
     *
     * @param player the player whose state changed
     */
    void onPlayerChange(Player player);
}