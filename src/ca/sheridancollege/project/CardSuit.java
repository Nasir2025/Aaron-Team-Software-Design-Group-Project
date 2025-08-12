/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author rfaus
 */
    
    public enum CardSuit {
        DIAMONDS("Diamonds"),
        HEARTS("Hearts"),
        SPADES("Spades"),
        CLUBS("Clubs");
    
    
    private final String name;
    
    CardSuit(String name){
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
} 

