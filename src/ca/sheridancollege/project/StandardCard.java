/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author rfaus
 */
public class StandardCard extends Card{
    private final CardSuit suit;
    private final CardValue value;
    
    public CardSuit getSuit() {
        return suit;
    }

    public CardValue getValue() {
        return value;
    }

 
    public StandardCard(CardSuit suit, CardValue value) {
        this.suit = suit;
        this.value = value;
    }

    @Override
    public String toString() {
        return value + "and" + suit;
    }
}
