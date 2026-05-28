package actions.exceptions;

public class EmptyDestinationDeckException extends ActionException {

    public EmptyDestinationDeckException() {
        super("The destination ticket deck is empty.");
    }
}