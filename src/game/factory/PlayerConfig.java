package factory;

import enums.TrainColour;

/**
 * The (name, colour) pair chosen for one player in the start-screen form.
 */
public record PlayerConfig(String name, TrainColour colour) {}
