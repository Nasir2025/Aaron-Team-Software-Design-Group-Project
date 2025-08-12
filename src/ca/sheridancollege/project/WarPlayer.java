/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author Abdullah Khan
 */
import java.util.List;

public class WarPlayer extends Player {

    private final HandOfCards hand = new HandOfCards();

    public WarPlayer(String name) {
        super(name);
    }

    public boolean hasAnyCards() {
        return !hand.getCards().isEmpty();
    }

    public int getCardCount() {
        return hand.getCards().size();
    }

    public Card drawTopCard() {
        return hand.playCard();
    }

    public void addCardToBottom(Card card) {
        hand.giveCard(card);
    }

    public void addAllCardsToBottom(List<Card> cards) {
        for (Card c : cards) hand.giveCard(c);
    }

    void receiveDealtCard(Card card) {
        hand.giveCard(card);
    }

    public HandOfCards getHand() {
        return hand;
    }

    @Override
    public void play() {
        drawTopCard();
    }

    @Override
    public String toString() {
        return getName() + " (" + getCardCount() + " cards)";
    }
}
