/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author rfaus
 */
public class Deck extends GroupOfCards{
    
    public Deck() {
        super(52);
        getCards().clear();
        for (CardSuit suit : CardSuit.values()) {
            for (CardValue value : CardValue.values()) {
                getCards().add(new StandardCard(suit, value));
            }
        }
        shuffle();
    }
 
    /** Deal one from the top; returns null if empty. */
    public Card dealOne() {
        if (getCards().isEmpty()) return null;
        return getCards().remove(0);
    }
}
