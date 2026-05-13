package dk.zealand;

public class Deck {

    private String name;
    private int numberOfCards;

    public Deck(String name, int numberOfCards) {
        this.name = name;
        this.numberOfCards = numberOfCards;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfCards() {
        return numberOfCards;
    }

    @Override
    public String toString() {
        return "Deck{" +
                "name='" + name + '\'' +
                ", numberOfCards=" + numberOfCards +
                '}';
    }
}