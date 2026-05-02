package ui;

import actors.Player;
import cards.DestinationTicketCard;

import javax.swing.*;
import java.util.ArrayList;

public class SwingChoiceHandler {

    public SwingChoiceHandler() {
    }


    public ArrayList<DestinationTicketCard> chooseTickets(ArrayList<DestinationTicketCard> drawn, int minKeep, int maxDraw, Player player) {
        // when ui come out press on dra destination card?
        // then 3 cards will appear
        // the user then can use checkbox to click what they want
        // do validation where if click less than 2 cards then it will promopt a error using jdiaglog
        // once done then move on

        while (true){
            JCheckBox[] cards = new JCheckBox[drawn.size()];
            JPanel panel = new JPanel();

            for (int i = 0; i< drawn.size();i++){
                cards[i] = new JCheckBox(drawn.get(i).toString());


                panel.add(cards[i]);
            }

            int result = JOptionPane.showConfirmDialog(null,panel, player.getName() + " - Draw Destination Tickets (pick at least " + minKeep + ")",JOptionPane.OK_CANCEL_OPTION);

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
       // return null;
    }
}
