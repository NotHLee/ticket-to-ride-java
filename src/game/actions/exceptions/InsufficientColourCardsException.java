package actions.exceptions;

import enums.CardColour;

public class InsufficientColourCardsException extends ClaimRouteException {

    public InsufficientColourCardsException(CardColour required, int requiredCount, int providedCount) {
        super(requiredCount + " " + required.name().toLowerCase()
                + " card" + (requiredCount == 1 ? "" : "s")
                + " required (you offered " + providedCount + ").");
    }

    public static InsufficientColourCardsException wildMismatch(int spaces) {
        return new InsufficientColourCardsException(
                "colour spaces must be paid by a single non-locomotive colour totalling "
                        + spaces + " card" + (spaces == 1 ? "" : "s") + ".");
    }

    private InsufficientColourCardsException(String detail) {
        super(detail);
    }
}