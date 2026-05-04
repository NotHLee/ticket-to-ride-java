package decks;

/**
 * Observer for changes to a {@link FaceUpDisplay} (a slot drawn, refilled, or
 * the whole display flushed). Implemented by UI components that render the
 * five face-up cards.
 *
 * @author Hao Yang
 */
public interface FaceUpDisplayListener {

    /**
     * Called whenever the face-up display's contents change.
     *
     * @param faceUpDisplay the display whose contents changed
     */
    void onFaceUpChange(FaceUpDisplay faceUpDisplay);
}