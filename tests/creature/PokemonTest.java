package creature;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

public class PokemonTest {

    // Test constructeur de copie
    @Test
    public void test_pokemonCopie()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        Pokemon pok2 = new Pokemon(pok1);
        assertEquals(true, pok1.equals(pok2));
    }

    @Test
    public void test_pokemonCopie_when_Null()
    {
        assertThrows(NullPointerException.class, () -> {
            new Pokemon(null);
        });
    }

    // Test createRandomPokemon
    // La fonction "createRandomPokemon" ce basant beaucoup sur l'aléatoir, l'ensembles des tests de cette fonction sont fonctionel mais peu pratique car ils ne permetent pas la reproductibilité des tests
    @Test
    public void test_pokemonCreateRandomPokemon_test_nomExiste()
    {
        Pokemon pok1 = Pokemon.createRandomPokemon();
        assertEquals(true, Arrays.toString(Pokemon.m_nomPossible).contains(pok1.getNom()));
    }
    
    @Test
    public void test_pokemonCreateRandomPokemon_test_vieBorne()
    {
        Pokemon pok1 = Pokemon.createRandomPokemon();
        assertEquals(true, pok1.getVie() >= 100 && pok1.getVie() <= 200);
    }

    @Test
    public void test_pokemonCreateRandomPokemon_test_vieMultiple10()
    {
        Pokemon pok1 = Pokemon.createRandomPokemon();
        assertEquals(0, pok1.getVie() % 10);
    }

    @Test
    public void test_pokemonCreateRandomPokemon_test_attaqueBorne()
    {
        Pokemon pok1 = Pokemon.createRandomPokemon();
        assertEquals(true, pok1.getAttaque() >= 10 && pok1.getAttaque() <= 40);
    }

    @Test
    public void test_pokemonCreateRandomPokemon_test_attaqueMultiple10()
    {
        Pokemon pok1 = Pokemon.createRandomPokemon();
        assertEquals(0, pok1.getAttaque() % 10);
    }

    @Test
    public void test_pokemonCreateRandomPokemon_test_affiniteExiste()
    {
        Pokemon pok1 = Pokemon.createRandomPokemon();
        assertEquals(true, Arrays.toString(Type.values()).contains(pok1.getType().toString()));
    }

    // Test Getter
    @Test
    public void test_pokemonGetVie()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        assertEquals(120, pok1.getVie());
    }

    @Test
    public void test_pokemonGetAttaque()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        assertEquals(100, pok1.getAttaque());
    }

    @Test
    public void test_pokemonGetNom()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        assertEquals("Salamèche", pok1.getNom());
    }

    @Test
    public void test_pokemonGetType()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        assertEquals(Type.FEU, pok1.getType());
    }

    // Test takeDmg
    @Test
    public void test_pokemonTakeDmg()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.takeDmg(40);
        assertEquals(80, pok1.getVie());
    }

    @Test
    public void test_pokemonTakeDmg_when_DmgNegative()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.takeDmg(-40);
        assertEquals(120, pok1.getVie());
    }

    @Test
    public void test_pokemonTakeDmg_when_DmgEqualsVie()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.takeDmg(120);
        assertEquals(0, pok1.getVie());
    }

    
    @Test
    public void test_pokemonSoin_when_FullVie()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.soin(10);
        assertEquals(120, pok1.getVie());
    }

    @Test
    public void test_pokemonSoin_when_NotFullVie()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.takeDmg(50);
        pok1.soin(30);
        assertEquals(100, pok1.getVie());
    }

    @Test
    public void test_pokemonTakeDmg_when_DmgSupVie()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.takeDmg(140);
        assertEquals(0, pok1.getVie());
    }

    // Test attaque
    @Test
    public void test_pokemonAttaque_when_Resistance()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        Pokemon pok2 = new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0);
        pok1.attaque(pok2);
        assertEquals(30, pok2.getVie());
    }

    @Test
    public void test_pokemonAttaque_when_Neutre()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        Pokemon pok2 = new Pokemon(120, 100, "Carapuce", Type.TERRE, null, 0);
        pok1.attaque(pok2);
        assertEquals(20, pok2.getVie());
    }

    @Test
    public void test_pokemonAttaque_when_Faiblesse()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Carapuce", Type.EAU, null, 0);
        Pokemon pok2 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.attaque(pok2);
        assertEquals(10, pok2.getVie());
    }

    @Test
    public void test_pokemonAttaque_when_Null()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        assertThrows(NullPointerException.class, () -> {
            pok1.attaque(null);
        });
    }


    // Test estMort
    @Test
    public void test_pokemonEstMort()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.takeDmg(120);
        assertEquals(true, pok1.estMort());
    }

    @Test
    public void test_pokemonEstPasMort()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salaméche", Type.FEU, null, 0);
        pok1.takeDmg(50);
        assertEquals(false, pok1.estMort());
    }


    // Test equals
    @Test
    public void test_pokemonEquals_when_Equals()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        Pokemon pok2 = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        assertEquals(true, pok1.equals(pok2));
    }

    @Test
    public void test_pokemonEquals_when_NotEquals()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        Pokemon pok2 = new Pokemon(120, 100, "Salamèche", Type.EAU, null, 0);
        assertEquals(false, pok1.equals(pok2));
    }

    @Test
    public void test_pokemonEquals_when_Null()
    {
        Pokemon pok1 = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        assertEquals(false, pok1.equals(null));
    }
}