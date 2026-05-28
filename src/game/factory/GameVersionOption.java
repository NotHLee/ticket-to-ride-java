package factory;

import java.util.List;
import java.util.function.Function;

/**
 * One selectable entry in the start-screen map dropdown.
 *
 * Pairs a UI label with the builder that turns the chosen
 * {@link PlayerConfig} into a concrete {@link GameFactory}.
 */
public record GameVersionOption(String name, Function<List<PlayerConfig>, GameFactory> builder) {
    @Override
    public String toString() {
        return name;
    }
}
