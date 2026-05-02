package factory;

import board.BoardMap;
import board.City;
import cards.DestinationTicketCard;
import decks.DestinationTicketCardDeck;
import interfaces.DestinationDeckFactory;

import java.util.ArrayList;

public class LondonDestinationsFactory implements DestinationDeckFactory {

    public LondonDestinationsFactory(){

    }
    @Override
    public DestinationTicketCardDeck createDeck(BoardMap map) {

        ArrayList<DestinationTicketCard> tickets = createTickets(map);

        return new DestinationTicketCardDeck(tickets);
    }

    private DestinationTicketCard createDestinationTicket(BoardMap map, String city1, String city2,int points){
        City cityOne = map.getCityByName(city1);
        City cityTwo = map.getCityByName(city2);


        return new DestinationTicketCard(cityOne,cityTwo,points);
    }


    private ArrayList<DestinationTicketCard> createTickets(BoardMap boardMap){
        ArrayList<DestinationTicketCard> tickets = new ArrayList<>();

        tickets.add(createDestinationTicket(boardMap,"Baker Street","Brick Lane",4));
        //tickets.add(createDestinationTicket(boardMap,"Buckingham Place","Brick Lane",11));
        tickets.add(createDestinationTicket(boardMap,"Baker Street","St Paul's",9));
        tickets.add(createDestinationTicket(boardMap,"St Paul's","Big Ben",5));
        tickets.add(createDestinationTicket(boardMap,"King's Cross","Waterloo",8));
        tickets.add(createDestinationTicket(boardMap,"Buckingham Palace","British Museum",4));
        tickets.add(createDestinationTicket(boardMap,"Buckingham Palace","Tower of London",5));
        tickets.add(createDestinationTicket(boardMap,"Buckingham Palace","Globe Theatre",5));
        tickets.add(createDestinationTicket(boardMap,"Hyde Park","Globe Theatre",5));
        tickets.add(createDestinationTicket(boardMap,"Hyde Park","Elephant & Castle",5));
        tickets.add(createDestinationTicket(boardMap,"Waterloo","Brick Lane",4));
        tickets.add(createDestinationTicket(boardMap,"Waterloo","Tower of London",6));
        tickets.add(createDestinationTicket(boardMap,"Trafalgar Square","Brick Lane",7));
        tickets.add(createDestinationTicket(boardMap,"Big Ben","Brick Lane",5));
        tickets.add(createDestinationTicket(boardMap,"Covent Garden","Elephant & Castle",6));
        tickets.add(createDestinationTicket(boardMap,"Regent's Park","Tower of London",12));
        tickets.add(createDestinationTicket(boardMap,"The Charterhouse","Elephant & Castle",5));
        tickets.add(createDestinationTicket(boardMap,"Piccadilly Circus","Elephant & Castle",11));
        tickets.add(createDestinationTicket(boardMap,"British Museum","Globe Theatre",6));
        tickets.add(createDestinationTicket(boardMap,"Brick Lane","Covent Garden",11));
        tickets.add(createDestinationTicket(boardMap,"King's Cross","Waterloo",8));

        return tickets;

    }
}
