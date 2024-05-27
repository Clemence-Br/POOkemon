package player;

import org.junit.jupiter.api.Test;

import creature.*;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

public class JoueurTest {

    // Test constructeur
    @Test
    public void test_joueurConstructeur_when_j1()
    {
        Joueur joueur = new Joueur(0, null);
        assertEquals(15, joueur.m_deck.getNbCartesDeck());
        assertEquals(5, joueur.m_main.getNbCartesMain());
        assertNotNull(joueur.m_defausse);
        assertNotNull(joueur.m_terrain);
    }

    @Test
    public void test_joueurConstructeur_when_j2()
    {
        Joueur joueur = new Joueur(1, null);
        assertEquals(16, joueur.m_deck.getNbCartesDeck());
        assertEquals(5, joueur.m_main.getNbCartesMain());
        assertNotNull(joueur.m_defausse);
        assertNotNull(joueur.m_terrain);
    }

    @Test
    public void test_joueurConstructeur_when_IllegalNumJoueur()
    {
        assertThrows(IllegalArgumentException.class, () -> {
            Joueur joueur = new Joueur(5, null);
        });
    }

    // Test pioche
    @Test
    public void test_jouerPioche()
    {
        Joueur joueur = new Joueur(0, null);
        joueur.m_main.retirerCarte(joueur.m_main.getLeftCard());
        joueur.m_main.retirerCarte(joueur.m_main.getLeftCard());
        assertEquals(3, joueur.m_main.getNbCartesMain());
        joueur.pioche();
        assertEquals(5, joueur.m_main.getNbCartesMain());
    }

    @Test
    public void test_jouerPioche_when_mainPlein()
    {
        Joueur joueur = new Joueur(0, null);
        assertEquals(5, joueur.m_main.getNbCartesMain());
        joueur.pioche();
        assertEquals(5, joueur.m_main.getNbCartesMain());
    }

    // Test posePokemon
    @Test
    public void test_jouerPosePokemon()
    {
        Joueur joueur = new Joueur(0, null);
        ArrayList<Pokemon> tabPokemons = joueur.m_main.getMain();
        assertEquals(5, joueur.m_main.getNbCartesMain());
        joueur.posePokemon(0, joueur.m_main.getLeftCard());
        assertEquals(4, joueur.m_main.getNbCartesMain());
        tabPokemons.remove(0);
        assertEquals(true, joueur.m_main.getMain().equals(tabPokemons));
    }

    @Test
    public void test_jouerPosePokemon_when_pokeNull()
    {
        Joueur joueur = new Joueur(0, null);
        assertThrows(NullPointerException.class, () -> {
            joueur.posePokemon(0, null);
        });
    }

    @Test
    public void test_jouerPosePokemon_when_indiceInf0()
    {
        Joueur joueur = new Joueur(0, null);
        assertThrows(IllegalArgumentException.class, () -> {
            joueur.posePokemon(-5, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        });
    }

    @Test
    public void test_jouerPosePokemon_when_indiceSup5()
    {
        Joueur joueur = new Joueur(0, null);
        assertThrows(IllegalArgumentException.class, () -> {
            joueur.posePokemon(5, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        });
    }

    @Test
    public void test_jouerPosePokemon_when_caseNotLibre()
    {
        Joueur joueur = new Joueur(0, null);
        joueur.m_terrain.placerPokemon(0, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        assertThrows(IllegalArgumentException.class, () -> {
            joueur.posePokemon(0, new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0));
        });
    }

    // Test gameOver
    @Test
    public void test_jouerGameOver_when_deckNotVide()
    {
        Joueur joueur = new Joueur(0, null);

        for (int i = 0; i < 5; i++) {
            joueur.m_main.retirerCarte(joueur.m_main.getLeftCard());
        }

        joueur.m_terrain.placerPokemon(0, null);
        joueur.m_terrain.placerPokemon(1, null);
        joueur.m_terrain.placerPokemon(2, null);

        assertEquals(false, joueur.gameOver());
    }

    @Test
    public void test_jouerGameOver_when_mainNotVide()
    {
        Joueur joueur = new Joueur(0, null);

        int nbCarte = joueur.m_deck.getNbCartesDeck();
        for (int i = 0; i < nbCarte; i++) {
            joueur.m_deck.getFirstCarte();
        }

        joueur.m_terrain.placerPokemon(0, null);
        joueur.m_terrain.placerPokemon(1, null);
        joueur.m_terrain.placerPokemon(2, null);

        assertEquals(false, joueur.gameOver());
    }

    @Test
    public void test_jouerGameOver_when_terrainNotVide()
    {
        Joueur joueur = new Joueur(0, null);

        for (int i = 0; i < 5; i++) {
            joueur.m_main.retirerCarte(joueur.m_main.getLeftCard());
        }

        int nbCarte = joueur.m_deck.getNbCartesDeck();
        for (int i = 0; i < nbCarte; i++) {
            joueur.m_deck.getFirstCarte();
        }
        assertEquals(true, joueur.m_deck.estVide());

        joueur.m_terrain.placerPokemon(0, null);
        joueur.m_terrain.placerPokemon(1, Pokemon.createRandomPokemon());
        joueur.m_terrain.placerPokemon(2, null);

        assertEquals(false, joueur.gameOver());
    }

    @Test
    public void test_jouerGameOver_when_Vide()
    {
        Joueur joueur = new Joueur(0, null);

        for (int i = 0; i < 5; i++) {
            joueur.m_main.retirerCarte(joueur.m_main.getLeftCard());
        }

        int nbCarte = joueur.m_deck.getNbCartesDeck();
        for (int i = 0; i < nbCarte; i++) {
            joueur.m_deck.getFirstCarte();
        }
        assertEquals(true, joueur.m_deck.estVide());

        joueur.m_terrain.placerPokemon(0, null);
        joueur.m_terrain.placerPokemon(1, null);
        joueur.m_terrain.placerPokemon(2, null);

        assertEquals(true, joueur.gameOver());
    }
}