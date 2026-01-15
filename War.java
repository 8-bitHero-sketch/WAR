package Labs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class War {

    // Class Card
    class Card {
        private int value;
        private String name;

        public Card(int value, String name) {
            this.value = value;
            this.name = name;
        }

        // Getters and Setters
        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        // Method to print out information about a card
        public void describe() {
            System.out.println(name + " with value " + value);
        }
    }

    // Class Deck
    class Deck {
        private List<Card> cards;

        public Deck() {
            this.cards = new ArrayList<>();

            // Populate the deck with standard 52 cards
            for (int suit = 1; suit <= 4; suit++) {
                for (int rank = 2; rank <= 14; rank++) {
                    String name = getSuitName(suit) + " of " + getRankName(rank);
                    int value = rank;
                    this.cards.add(new Card(value, name));
                }
            }
        }

        // Method to shuffle the deck
        public void shuffle() {
            Collections.shuffle(this.cards);
        }

        // Method to draw the top card from the deck
        public Card draw() {
            return this.cards.remove(0);
        }

        // Helper methods to get suit and rank names
        private String getSuitName(int suit) {
            switch (suit) {
                case 1:
                    return "Hearts";
                case 2:
                    return "Diamonds";
                case 3:
                    return "Clubs";
                default:
                    return "Spades";
            }
        }

        private String getRankName(int rank) {
            switch (rank) {
                case 2:
                    return "Two";
                case 3:
                    return "Three";
                case 4:
                    return "Four";
                case 5:
                    return "Five";
                case 6:
                    return "Six";
                case 7:
                    return "Seven";
                case 8:
                    return "Eight";
                case 9:
                    return "Nine";
                case 10:
                    return "Ten";
                case 11:
                    return "Jack";
                case 12:
                    return "Queen";
                case 13:
                    return "King";
                default:
                    return "Ace";
            }
        }
    }

    // Class Player
    class Player {
        private List<Card> hand;
        private int score;
        private String name;

        public Player(String name) {
            this.name = name;
            this.hand = new ArrayList<>();
            this.score = 0;
        }

        // Method to print out information about the player and their cards
        public void describe() {
            System.out.println(name + " has a hand with:");
            for (Card card : this.hand) {
                card.describe();
            }
            System.out.println("Score: " + this.score);
        }

        // Method to flip the top card from the player's hand
        public Card flip() {
            return this.hand.remove(0);
        }

        // Method to draw a card from the deck
        public void draw(Deck deck) {
            Card card = deck.draw();
            this.hand.add(card);
        }

        // Method to increment the player's score
        public void incrementScore() {
            this.score++;
        }

        // MISSING GETTER - Added this method
        public int getScore() {
            return this.score;
        }
    }

    // Main method to run the game
    public static void main(String[] args) {
        War game = new War();
        game.playGame();
    }

    // Method to play the game
    public void playGame() {
        // Instantiate a deck and two players
        Deck deck = new Deck();
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");

        // Shuffle the deck
        deck.shuffle();

        // Deal cards to each player
        for (int i = 0; i < 52; i++) {
            if (i % 2 == 0) {
                player1.draw(deck);
            } else {
                player2.draw(deck);
            }
        }

        // Play the game
        for (int i = 0; i < 26; i++) {
            Card card1 = player1.flip();
            Card card2 = player2.flip();

            System.out.println("Player 1 flipped: " + card1.getName());
            System.out.println("Player 2 flipped: " + card2.getName());

            if (card1.getValue() > card2.getValue()) {
                System.out.println("Player 1 wins this round!");
                player1.incrementScore();
            } else if (card2.getValue() > card1.getValue()) {
                System.out.println("Player 2 wins this round!");
                player2.incrementScore();
            } else {
                System.out.println("It's a tie!");
            }

            System.out.println("Current score: Player 1 - " + player1.getScore() + ", Player 2 - " + player2.getScore());
            System.out.println();
        }

        // Print the final scores
        System.out.println("Final score: Player 1 - " + player1.getScore() + ", Player 2 - " + player2.getScore());

        if (player1.getScore() > player2.getScore()) {
            System.out.println("Player 1 wins the game!");
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("Player 2 wins the game!");
        } else {
            System.out.println("It's a draw!");
        }
    }
}
	


