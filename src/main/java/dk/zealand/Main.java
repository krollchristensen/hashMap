import dk.zealand.Deck;

import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        // HashMap hvor:
        // Integer = key
        // ArrayList<Deck> = flere Deck-objekter som value
        HashMap<Integer, ArrayList<Deck>> decksByKey = new HashMap<>();


        Deck deck1 = new Deck("Starter deck", 40);
        Deck deck2 = new Deck("Fire deck", 60);
        Deck deck3 = new Deck("Water deck", 60);


        ArrayList<Deck> decksForKey1 = new ArrayList<>();

        // Tilføj flere Deck-objekter til samme key
        decksForKey1.add(deck1);
        decksForKey1.add(deck2);
        decksForKey1.add(deck3);

        // Put listen ind i HashMap på key 1
        decksByKey.put(1, decksForKey1);

        // Hent alle decks fra key 1
        ArrayList<Deck> decks = decksByKey.get(1);

        // Udskriv alle Deck-objekter for key 1
        for (Deck deck : decks) {
            System.out.println(deck);
        }
    }
}