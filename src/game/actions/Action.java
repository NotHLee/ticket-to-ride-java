package actions;

import actors.Player;

/**
 * Base class for all player actions in the game (e.g. claiming a route, drawing
 * cards). Subclasses define how the action is validated against the current
 * game state, how it mutates that state when executed, and how it should appear
 * in the per-turn action log after a successful execution.
 *
 * @author Lim Lay Ean
 */
public abstract class Action {

    private final int turnCost;

    /**
     * @param turnCost number of turns this action consumes when executed
     */
    public Action(int turnCost) {
        this.turnCost = turnCost;
    }

    /**
     * Checks whether the given player may legally perform this action right now.
     *
     * @param player the player attempting the action
     * @return an {@link ActionResult} indicating success or carrying the typed
     *     {@link actions.exceptions.ActionException} describing why the action
     *     is invalid
     */
    public abstract ActionResult validate(Player player);

    /**
     * Performs the action, applying its effects to the player and the game state.
     *
     * @param player the player performing the action
     */
    public abstract void execute(Player player);

    /**
     * Produces the log line describing what this action just did, in the form
     * appended after the player's name (e.g. {@code "claims London – Paris with 3 PINK cards"}).
     * Called only after a successful {@link #execute(Player)}, so subclasses may
     * rely on state captured during execution.
     *
     * @param player the player who performed the action
     * @return description for the action log
     */
    public abstract String describeForLog(Player player);

    /**
     * @return the number of turns this action costs
     */
    public int getTurnCost() {
        return turnCost;
    }

}
