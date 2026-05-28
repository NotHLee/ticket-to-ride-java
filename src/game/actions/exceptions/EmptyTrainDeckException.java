package actions.exceptions;

public class EmptyTrainDeckException extends ActionException {

    public EmptyTrainDeckException() {
        super("The train car deck is empty.");
    }
}