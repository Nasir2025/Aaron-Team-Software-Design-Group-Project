/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author rfaus
 */
public enum CardValue {
    TWO(2, "Two"), THREE(3, "Three"), FOUR(4, "Four"), FIVE(5, "Five"),
    SIX(6, "Six"), SEVEN(7, "Seven"), EIGHT(8, "Eight"), NINE(9, "Nine"),
    TEN(10, "Ten"), JACK(11, "Jack"), QUEEN(12, "Queen"),
    KING(13, "King"), ACE(14, "Ace");
 
    private final int rank;
    private final String label;
 
    CardValue(int rank, String label) { this.rank = rank; this.label = label; }
    public int rank()   { return rank; } 
    public String display() { return label; }
}