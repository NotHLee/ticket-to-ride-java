package actions;

import actors.Player;

public abstract class Action {

    public abstract boolean validate (Player player);

    public abstract void execute(Player player);

    public abstract int getTurnCost();

}
