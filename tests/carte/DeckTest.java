package carte;

import org.junit.jupiter.api.Test;

import creature.*;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeckTest {
    // Test constructeur
    @Test
    public void test_deckConstructeur_when_BadNum()
    {
        assertThrows(IllegalArgumentException.class, () -> {
            new Deck(5);
        });
    }

    // Test getNbCartesDeck
    @Test
    public void test_deckGetNbCartesDeck_when_joueur1()
    {
        Deck deck = new Deck(0);
        assertEquals(20, deck.getNbCartesDeck());
    }

    @Test
    public void test_deckGetNbCartesDeck_when_joueur2()
    {
        Deck deck = new Deck(0);
        assertEquals(20, deck.getNbCartesDeck());
    }

    // Test getFirstCarte
    @Test
    public void test_deckGetFirstCarte()
    {
        Deck deck = new Deck(0);
        Pokemon pok = deck.m_deck.get(deck.getNbCartesDeck()-1);
        assertEquals(true, deck.getFirstCarte().equals(pok));
    }

    // Test estVide
    @Test
    public void test_deckEstVide_when_vide()
    {
        Deck deck = new Deck(0);
        for(int i = 0; i < 20; i++)
        {
            deck.getFirstCarte();
        }
        assertEquals(true, deck.estVide());
    }

    @Test
    public void test_deckEstVide_when_pasVide()
    {
        Deck deck = new Deck(0);
        assertEquals(false, deck.estVide());
    }
}
