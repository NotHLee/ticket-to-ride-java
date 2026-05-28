package actions.exceptions;

public class EmptyFaceUpSlotException extends ActionException {

    public EmptyFaceUpSlotException(int slotIndex) {
        super("No face-up card available at slot " + slotIndex + ".");
    }
}