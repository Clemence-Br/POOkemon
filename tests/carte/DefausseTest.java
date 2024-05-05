package carte;

import org.junit.jupiter.api.Test;

import creature.*;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DefausseTest {

    // Test getNbCartesDefausse
    @Test
    public void test_defausseGetNbCartesDefausse()
    {
        Defausse defausse = new Defausse();
        assertEquals(0, defausse.getNbCartesDefausse());
    }

    // Test ajoutCarte
    @Test
    public void test_defausseAjoutCarte()
    {
        Defausse defausse = new Defausse();
        Pokemon poke = Pokemon.createRandomPokemon();
        defausse.ajoutCarte(poke);
        assertEquals(1, defausse.getNbCartesDefausse());
    }

    @Test
    public void test_defausseAjoutCarte_multiple()
    {
        Defausse defausse = new Defausse();
        Pokemon poke1 = Pokemon.createRandomPokemon();
        Pokemon poke2 = Pokemon.createRandomPokemon();
        defausse.ajoutCarte(poke1);
        defausse.ajoutCarte(poke2);
        assertEquals(2, defausse.getNbCartesDefausse());
    }

    @Test
    public void test_defausseAjoutCarte_when_null()
    {
        Defausse defausse = new Defausse();
        assertThrows(NullPointerException.class, () -> {
            defausse.ajoutCarte(null);
        });
    }
}