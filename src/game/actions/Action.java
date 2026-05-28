package actions;

import actors.Player;

/**
 * Base class for all player actions in the game (e.g. claiming a route, drawing
 * cards). Subclasses define how the action is validated against the current
 * game state and how it mutates that state when executed.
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
     * @return an {@link ActionResult} indicating success or carrying a message
     *     describing why the action is invalid
     */
    public abstract ActionResult validate(Player player);

    /**
     * Performs the action, applying its effects to the player and the game state.
     *
     * @param player the player performing the action
     */
    public abstract void execute(Player player);

    /**
     * @return the number of turns this action costs
     */
    public int getTurnCost() {
        return turnCost;
    }

}
