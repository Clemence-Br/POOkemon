package carte;

import org.junit.jupiter.api.Test;

import creature.*;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

public class MainTest {

    // Test constructeur
    @Test
    public void test_mainConstructeur_when_paramNul()
    {
        assertThrows(NullPointerException.class, () -> {
            new Main(null);
        });
    }

    @Test
    public void test_mainConstructeur_when_cartesBadLength()
    {
        Pokemon[] cartes = new Pokemon[] {Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon()};
        assertThrows(IllegalArgumentException.class, () -> {
            new Main(cartes);
        });
    }

    // Test getMain
    @Test
    public void test_mainGetMain()
    {
        Pokemon[] cartes = new Pokemon[] {new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0)};
        Main main = new Main(cartes);
        assertEquals(true, Arrays.equals(main.getMain().toArray(), cartes));
    }

    // Test getNbCartesMain
    @Test
    public void test_mainGetNbCartesMain()
    {
        Pokemon[] cartes = new Pokemon[] {Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon()};
        Main main = new Main(cartes);
        assertEquals(5, main.getNbCartesMain());
    }

    // Test retirerCarte
    @Test
    public void test_mainRetirerCarte()
    {
        Pokemon[] cartes = new Pokemon[] {new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0)};
        Main main = new Main(cartes);
        assertEquals(true, main.retirerCarte(new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0)).equals(new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0)));
    }

    @Test
    public void test_mainRetirerCarte_when_pokemonPasDansMain()
    {
        Pokemon[] cartes = new Pokemon[] {new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0)};
        Main main = new Main(cartes);
        assertEquals(null, main.retirerCarte(new Pokemon(120, 100, "Roucool", Type.AIR, null, 0)));
    }

    @Test
    public void test_mainRetirerCarte_when_pokemonNull()
    {
        Pokemon[] cartes = new Pokemon[] {new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0)};
        Main main = new Main(cartes);
        assertThrows(NullPointerException.class, () -> {
            main.retirerCarte(null);
        });
    }

    // Test getNbCartesMain
    @Test
    public void test_mainAddCarte()
    {
        Pokemon[] cartes = new Pokemon[] {Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon()};
        Main main = new Main(cartes);
        main.addCarte(new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        assertEquals(6, main.getNbCartesMain());
        assertEquals(true, main.retirerCarte(new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0)).equals(new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0)));
    }

    @Test
    public void test_mainAddCarte_when_pokemonNull()
    {
        Pokemon[] cartes = new Pokemon[] {new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0)};
        Main main = new Main(cartes);
        assertThrows(NullPointerException.class, () -> {
            main.addCarte(null);
        });
    }

    // Test estVide
    @Test
    public void test_mainEstVide_when_pasVide()
    {
        Pokemon[] cartes = new Pokemon[] {Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon(), Pokemon.createRandomPokemon()};
        Main main = new Main(cartes);
        assertEquals(false, main.estVide());
    }

    @Test
    public void test_mainEstVide_when_vide()
    {
        Pokemon[] cartes = new Pokemon[] {new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0)};
        Main main = new Main(cartes);
        for(int i = 0; i < 5; i++)
        {
            main.retirerCarte(new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        }
        assertEquals(true, main.estVide());
    }

    // Test getLeftCard
    @Test
    public void test_mainGetLeftCard()
    {
        Pokemon[] cartes = new Pokemon[] {new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0), new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0)};
        Main main = new Main(cartes);
        assertEquals(true, main.getLeftCard().equals(new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0)));
    }
}