package deroulement;

import org.junit.jupiter.api.Test;

import carte.Terrain;
import creature.*;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

public class TerrainTest {

    // Test getTerrain
    @Test
    public void test_terrainGetTerrain_when_vide()
    {
        Terrain terrain = new Terrain(null);
        Pokemon[] tabPokemon = new Pokemon[3];
        assertEquals(true, Arrays.equals(terrain.getTerrain(), tabPokemon));
    }

    // Test placerPokemon
    @Test
    public void test_terrainPlacerPokemon()
    {
        Terrain terrain = new Terrain(null);
        Pokemon[] tabPokemon = new Pokemon[3];
        terrain.placerPokemon(0, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        tabPokemon[0] = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        assertEquals(true, Arrays.equals(terrain.getTerrain(), tabPokemon));
    }

    @Test
    public void test_terrainPlacerPokemon_when_null()
    {
        Terrain terrain = new Terrain(null);
        Pokemon[] tabPokemon = new Pokemon[3];
        terrain.placerPokemon(0, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        tabPokemon[0] = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        terrain.placerPokemon(1, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        tabPokemon[1] = new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0);
        terrain.placerPokemon(0, null);
        tabPokemon[0] = null;
        assertEquals(true, Arrays.equals(terrain.getTerrain(), tabPokemon));
    }

    public void test_terrainPlacerPokemon_when_iInf0()
    {
        Terrain terrain = new Terrain(null);
        assertThrows(IllegalArgumentException.class, () -> {
            terrain.placerPokemon(-5, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        });
    }

    public void test_terrainPlacerPokemon_when_iSup2()
    {
        Terrain terrain = new Terrain(null);
        assertThrows(IllegalArgumentException.class, () -> {
            terrain.placerPokemon(5, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        });
    }

    // Test caseLibre()
    @Test
    public void test_terrainCaseLibre()
    {
        Terrain terrain = new Terrain(null);
        terrain.placerPokemon(0, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        assertEquals(true, terrain.caseLibre(1));
    }

    @Test
    public void test_terrainCaseLibre_when_notLibre()
    {
        Terrain terrain = new Terrain(null);
        terrain.placerPokemon(0, new Pokemon(120, 100, "Salamèche", Type.FEU, null, 0));
        assertEquals(false, terrain.caseLibre(0));
    }

    @Test
    public void test_terrainCaseLibre_when_iInf0()
    {
        Terrain terrain = new Terrain(null);
        assertThrows(IllegalArgumentException.class, () -> {
            terrain.caseLibre(-5);
        });
    }

    @Test
    public void test_terrainCaseLibre_when_iSup2()
    {
        Terrain terrain = new Terrain(null);
        assertThrows(IllegalArgumentException.class, () -> {
            terrain.caseLibre(5);
        });
    }
}