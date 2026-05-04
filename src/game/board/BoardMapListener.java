package board;

/**
 * An interface for BoardMapListener
 * @author Lee Hao Yang
 */
public interface BoardMapListener {

    /**
     * Called when the board map changes.
     *
     * @param map the board map that changed
     */
    void onMapChange(BoardMap map);
}
