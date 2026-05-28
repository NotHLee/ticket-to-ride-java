package factory;

import enums.TrainColour;

/**
 * The (name, colour) pair chosen for one player in the start-screen form.
 * Carried from {@link ui.StartFrame} into {@link GameFactory} so each
 * player's colour comes from the UI instead of being auto-assigned by index.
 */
public record PlayerConfig(String name, TrainColour colour) {}
