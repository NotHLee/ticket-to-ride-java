package main;

import actors.Player;
import board.BoardMap;
import cards.TrainCarCard;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Game {
    private final ArrayList<Player> players;
    private final BoardMap maps;
    private final TrainCarCardDeck trainCarCardDeck;
    private final FaceUpDisplay faceUpDisplay;
    private final TurnManager turnManager;
    private final DestinationTicketCardDeck destTicketCardDeck;
    private final DiscardPile discardPile;

    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarCardDeck trainCarCardDeck,
                FaceUpDisplay faceUpDisplay,
                TurnManager turnManager,
                DiscardPile discardPile,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarCardDeck = trainCarCardDeck;
        this.faceUpDisplay = faceUpDisplay;
        this.turnManager = turnManager;
        this.discardPile = discardPile;
        this.destTicketCardDeck = destTicketCardDeck;
    }

    public DiscardPile getDiscardPile(){
        return discardPile;
    }

    public BoardMap getMaps() {
        return maps;
    }

    public TrainCarCardDeck getTrainCarDeck() {
        return trainCarCardDeck;
    }

    public FaceUpDisplay getFaceUpDisplay() {
        return faceUpDisplay;
    }

    public TurnManager getTurnManager() {
        return turnManager;
    }

    public DestinationTicketCardDeck getDestTicketCardDeck() {
        return destTicketCardDeck;
    }

    public Player getCurrentPlayer() {
        return turnManager.getCurrentPlayer();
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public int getPlayerCount(){
        return players.size();
    }

    /**
     * Run the card-flow cascade until it reaches a fixed point:
     *   A. empty deck + non-empty discard → recycle discard into deck
     *   B. face-up has null slot + deck non-empty → fill from deck
     *   C. ≥3 locomotives face-up + enough cards available → discard face-up, refill
     *
     * Each rule mutates state via silent setters; no observer cascade re-enters.
     * Call this once after every top-level player action.
     */
    public void settle() {
        boolean changed = true;
        while (changed) {
            changed = false;

            // Rule A: recycle discard into empty deck
            if (trainCarCardDeck.isEmpty() && !discardPile.isEmpty()) {
                discardPile.replenish(trainCarCardDeck);
                changed = true;
            }

            // Rule B: refill face-up nulls from deck
            TrainCarCard[] visible = faceUpDisplay.getVisibleCards();
            for (int i = 0; i < visible.length; i++) {
                if (visible[i] == null && !trainCarCardDeck.isEmpty()) {
                    faceUpDisplay.setSlot(i, trainCarCardDeck.drawCard());
                    changed = true;
                }
            }

            // Rule C: locomotive rule — clear visible if too many locomotives
            if (shouldTriggerLocomotiveRule()) {
                discardPile.addCards(faceUpDisplay.discard());
                changed = true;
            }
        }
    }

    private boolean shouldTriggerLocomotiveRule() {
        return faceUpDisplay.countLocomotives() >= FaceUpDisplay.LOCOMOTIVE_THRESHOLD
                && trainCarCardDeck.getSize() >= FaceUpDisplay.NUM_DISPLAY_CARDS
                && trainCarCardDeck.getNonLocomotiveSize() >= 3;
    }
}
