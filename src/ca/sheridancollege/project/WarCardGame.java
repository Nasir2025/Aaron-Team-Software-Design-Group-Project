/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author Abdullah Khan
 */

import java.util.ArrayList;
import java.util.List;

public class WarCardGame extends Game {

    private final WarPlayer playerOne;
    private final WarPlayer playerTwo;
    private final Deck gameDeck;

    public WarCardGame(String name, String playerOneName, String playerTwoName) {
        super(name);
        this.playerOne = new WarPlayer(playerOneName);
        this.playerTwo = new WarPlayer(playerTwoName);
        this.gameDeck = new Deck();

        ArrayList<Player> playersList = new ArrayList<>();
        playersList.add(playerOne);
        playersList.add(playerTwo);
        setPlayers(playersList);

        dealDeckEvenly();
        System.out.println("Game: " + getName() + " — Dealt 52 cards evenly.");
        System.out.println(playerOne);
        System.out.println(playerTwo);
    }

    @Override
    public void play() {
        int roundNumber = 1;
        while (playerOne.hasAnyCards() && playerTwo.hasAnyCards()) {
            System.out.println("\n===== Round " + roundNumber + " =====");
            playSingleRound();
            roundNumber++;
        }
        declareWinner();
    }

    @Override
    public void declareWinner() {
        String winnerName;
        if (playerOne.hasAnyCards() && !playerTwo.hasAnyCards()) {
            winnerName = playerOne.getName();
        } else if (playerTwo.hasAnyCards() && !playerOne.hasAnyCards()) {
            winnerName = playerTwo.getName();
        } else {
            winnerName = (playerOne.getCardCount() > playerTwo.getCardCount())
                    ? playerOne.getName() : playerTwo.getName();
        }
        System.out.println("\n=== Winner: " + winnerName + " ===");
    }

    private void dealDeckEvenly() {
        boolean dealToFirst = true;
        while (!gameDeck.getCards().isEmpty()) {
            Card dealtCard = gameDeck.dealOne();
            if (dealtCard == null) break;
            if (dealToFirst) {
                playerOne.receiveDealtCard(dealtCard);
            } else {
                playerTwo.receiveDealtCard(dealtCard);
            }
            dealToFirst = !dealToFirst;
        }
    }

    private void playSingleRound() {
        Card flippedCardPlayerOne = playerOne.drawTopCard();
        Card flippedCardPlayerTwo = playerTwo.drawTopCard();
        if (flippedCardPlayerOne == null || flippedCardPlayerTwo == null) return;

        System.out.println(playerOne.getName() + " plays: " + flippedCardPlayerOne);
        System.out.println(playerTwo.getName() + " plays: " + flippedCardPlayerTwo);

        List<Card> centralPileCards = new ArrayList<>();
        centralPileCards.add(flippedCardPlayerOne);
        centralPileCards.add(flippedCardPlayerTwo);

        int rankComparison = compareByValue(flippedCardPlayerOne, flippedCardPlayerTwo);
        if (rankComparison == 0) {
            System.out.println("WAR! Both cards have the same value.");
        }

        handleRoundOutcome(rankComparison, centralPileCards);

        System.out.println("Counts → " + playerOne + " | " + playerTwo);
    }

    private void resolveWar(List<Card> centralPileCards) {
        while (true) {
            boolean playerOneCanContinue = canContinueWar(playerOne);
            boolean playerTwoCanContinue = canContinueWar(playerTwo);

            if (!playerOneCanContinue && !playerTwoCanContinue) {
                WarPlayer winnerByCardCount = (playerOne.getCardCount() >= playerTwo.getCardCount())
                        ? playerOne : playerTwo;
                System.out.println("Both players cannot continue WAR. Awarding pile to: " + winnerByCardCount.getName());
                awardPileTo(winnerByCardCount, centralPileCards);
                return;
            }
            if (!playerOneCanContinue) {
                System.out.println(playerOne.getName() + " cannot continue WAR. Pile goes to " + playerTwo.getName());
                awardPileTo(playerTwo, centralPileCards);
                return;
            }
            if (!playerTwoCanContinue) {
                System.out.println(playerTwo.getName() + " cannot continue WAR. Pile goes to " + playerOne.getName());
                awardPileTo(playerOne, centralPileCards);
                return;
            }

            Card revealedCardPlayerOne = placeWarCardsAndReveal(playerOne, centralPileCards);
            Card revealedCardPlayerTwo = placeWarCardsAndReveal(playerTwo, centralPileCards);

            System.out.println("\n--- WAR REVEAL ---");
            System.out.println(playerOne.getName() + " reveals: " + revealedCardPlayerOne);
            System.out.println(playerTwo.getName() + " reveals: " + revealedCardPlayerTwo);

            int rankComparison = compareByValue(revealedCardPlayerOne, revealedCardPlayerTwo);
            if (rankComparison == 0) {
                System.out.println("WAR again! Values matched.");
                continue;
            }
            handleRoundOutcome(rankComparison, centralPileCards);
            return;
        }
    }

    private void handleRoundOutcome(int rankComparison, List<Card> centralPileCards) {
        if (rankComparison == 0) {
            resolveWar(centralPileCards);
            return;
        }
        WarPlayer roundWinner = (rankComparison > 0) ? playerOne : playerTwo;
        awardPileTo(roundWinner, centralPileCards);
    }

    private void awardPileTo(WarPlayer winner, List<Card> centralPileCards) {
        System.out.println(winner.getName() + " wins this exchange and takes " + centralPileCards.size() + " cards.");
        winner.addAllCardsToBottom(centralPileCards);
    }

    private Card placeWarCardsAndReveal(WarPlayer player, List<Card> centralPileCards) {
        for (int i = 0; i < 3; i++) {
            Card faceDownCard = player.drawTopCard();
            if (faceDownCard != null) {
                centralPileCards.add(faceDownCard);
            }
        }
        Card revealedCard = player.drawTopCard();
        if (revealedCard != null) {
            centralPileCards.add(revealedCard);
        }
        return revealedCard;
    }

    private boolean canContinueWar(WarPlayer player) {
        return player.getCardCount() >= 4;
    }

    private int compareByValue(Card firstCard, Card secondCard) {
        CardValue firstValue = ((StandardCard) firstCard).getValue();
        CardValue secondValue = ((StandardCard) secondCard).getValue();
        int firstRank = firstValue.rank();
        int secondRank = secondValue.rank();
        if (firstRank > secondRank) return 1;
        if (firstRank < secondRank) return -1;
        return 0;
    }
}