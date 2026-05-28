package factory;

import enums.CardColour;

import java.util.List;

/**
 * Train car deck composition.
 *
 * @param perColorAmount  cards per coloured suit
 * @param locomotiveAmount number of LOCOMOTIVE cards
 * @param colours          colours included in the deck
 */
public record TrainDeckConfig(int perColorAmount, int locomotiveAmount, List<CardColour> colours) {}
