package ui;

import actors.Player;
import cards.DestinationTicketCard;

import java.util.ArrayList;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * A class representing UI to handle choice for destination ticket card.
 *
 * @author Lim Lay Ean
 */
public class TicketChoiceHandler {
    /**
     * Constructs a new TicketChoiceHandler.
     */
    public TicketChoiceHandler() {
    }

    /**
     * Shows the UI for the user to choose their destination ticket cards.
     *
     * @param drawn cards drawn by the player
     * @param minKeep minimum cards the player must keep
     * @param maxDraw maximum cards the player is allowed to keep
     * @param player player that is drawing cards
     * @return a list of cards the player picked
     */
    public ArrayList<DestinationTicketCard> chooseTickets
            (ArrayList<DestinationTicketCard> drawn, int minKeep, int maxDraw, Player player) {

        while (true){
            JCheckBox[] cards = new JCheckBox[drawn.size()];
            JPanel panel = new JPanel();

            for (int i = 0; i< drawn.size();i++){
                cards[i] = new JCheckBox(drawn.get(i).toString());


                panel.add(cards[i]);
            }

            int result = JOptionPane.showConfirmDialog(null,panel, player.getName() +
                    " - Draw Destination Tickets (pick at least " + minKeep + ")",JOptionPane.OK_CANCEL_OPTION);

            if(result != JOptionPane.OK_OPTION){
                continue;
            }

            ArrayList<DestinationTicketCard> chosenCards = new ArrayList<>();

            for (int i = 0; i< cards.length;i++){
                if (cards[i].isSelected()){
                    chosenCards.add(drawn.get(i));
                }
            }

            if(chosenCards.size()<minKeep){
                JOptionPane.showMessageDialog(null,"You need to pick at least " + minKeep+ " destination cards","Warning",JOptionPane.ERROR_MESSAGE);
                continue;
            }if (chosenCards.size()>maxDraw){
                System.out.println(chosenCards.size());
                JOptionPane.showMessageDialog(null,"You only can draw "+maxDraw+" destination cards","Warning",JOptionPane.ERROR_MESSAGE);
                continue;

            }

            return chosenCards;
        }

    }
}
