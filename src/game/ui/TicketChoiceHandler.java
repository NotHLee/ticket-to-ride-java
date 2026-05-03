package ui;

import actors.Player;
import cards.DestinationTicketCard;

import javax.swing.*;
import java.util.ArrayList;

/**
 * A class representing ui to handle choice for destination ticket card
 * @author Lim Lay Ean
 */
public class TicketChoiceHandler {
    /**
     * a constructor for swing choice handler
     */
    public TicketChoiceHandler() {
    }

    /**
     * a method to show the ui for the user to choose their destination ticket card
     * @param drawn cards drawn
     * @param minKeep minimum cards to keep
     * @param maxDraw maximum cards to keep
     * @param player player that draw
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
