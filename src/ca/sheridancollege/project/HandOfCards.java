/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author rfaus
 */
public class HandOfCards extends GroupOfCards {
    public HandOfCards() 
    {
        super(52); // Standard deck of 52 cards
    }

    /**
     * @param card 
     * Adds a card to the hand
     */
    public void giveCard(Card card)
    {
        if (card != null)
        {
            getCards().add(card);
        }
    }

    /**
     * plays the very top card from the hand
     * @return the card played, or null if no cards are left
     */
    public Card playCard()
    {
        if (getCards().isEmpty()) {
            return null; // No cards to play
        }
        Card cardToPlay = getCards().remove(getCards().size() - 1);
        return cardToPlay;
    }

    /**
     * "Peeks" at the top card of the hand without removing it. Useful for 
     * when WAR is initiated; we need to compare three cards from both players
     * without removing them from the hand.
     * @return the top card of the hand, or null if no cards are left
     */
    public Card peekTopCard()
    {
        if (getCards().isEmpty()) {
            return null; // No cards to peek at
        }
        return getCards().get(getCards().size() - 1);
    }

    /**
     * Transfers all cards from this hand to another hand. Useful for giving all cards
     * to the winner.
     * @param otherHand
     */
    public void transferAllTo(HandOfCards otherHand)
    {
        if (otherHand == null) {
            throw new IllegalArgumentException("Other hand cannot be null");
        }
        otherHand.getCards().addAll(getCards());
        getCards().clear(); // Clear the current hand after transferring
    }

    @Override
    public String toString()
    {
        return "HandOfCards with " + getCards().size() + " cards.";
    }
}
