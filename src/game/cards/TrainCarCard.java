package cards;

import enums.CardColour;

/**
 * Represents a train car card used to claim routes.
 * A card may have a specific colour or be a locomotive wild card.
 *
 * @author Lee Hao Yang
 */
public class TrainCarCard {

    /** The colour of this train car card. */
    private final CardColour colour;

    /** Whether this card is a locomotive (wild) card. */
    private boolean isLocomotive;

    /**
     * Constructs a TrainCarCard with the specified colour and locomotive status.
     *
     * @param colour       the colour of this card
     * @param isLocomotive whether this card is a locomotive wild card
     */
    public TrainCarCard(CardColour colour, boolean isLocomotive) {
        this.colour = colour;
        this.isLocomotive = isLocomotive;
    }

    /**
     * Returns the colour of this train car card.
     *
     * @return card colour
     */
    public CardColour getColour() {
        return colour;
    }

    /**
     * Returns whether this card is a locomotive wild card.
     *
     * @return true if this card is a locomotive
     */
    public boolean isLocomotive() {
        return isLocomotive;
    }
}