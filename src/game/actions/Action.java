package actions;

import actors.Player;

public abstract class Action {

    private final int turnCost;

    public Action(int turnCost) {
        this.turnCost = turnCost;
    }

    public abstract boolean validate (Player player);

    public abstract void execute(Player player);

    public int getTurnCost() {
        return turnCost;
    };

}
