package actions;

import actors.Player;

public class ClaimRouteAction extends Action{
    @Override
    public boolean validate(Player player) {

        return false;
    }

    @Override
    public int execute(Player player) {
        return 0;
    }

    @Override
    public int getTurnCost() {
        return 0;
    }
}
