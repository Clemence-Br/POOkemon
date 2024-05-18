package deroulement;

import java.util.Arrays;

import creature.Pokemon;

public class Terrain {
    private Pokemon[] m_terrain;

    public Terrain(){
        m_terrain = new Pokemon[3];
    }

    public Pokemon[] getTerrain(){
        return m_terrain;//Arrays.copyOf(m_terrain, m_terrain.length);
    }

    // La case donnée est-elle vide ?
    public boolean caseLibre(int i){
        if(i < 0 || i > 2)
        {
            throw new IllegalArgumentException("i doit être entre 0 et 3");
        }
        return m_terrain[i] == null;
    }

    // Place un Pokemon à l'emplacement indiqué
    public void placerPokemon(int i, Pokemon poke){
        if(i < 0 || i > 2)
        {
            throw new IllegalArgumentException("i doit être entre 0 et 2");
        }
        m_terrain[i] = poke;
    }

    public boolean appartientAuTerrain(Pokemon poke){
        for(Pokemon p : m_terrain){
            if(p.equals(poke)){
                return true;
            }
        }
        return false;
    }

    public boolean estVide(){
        for(Pokemon poke : m_terrain){
            if(poke != null){
                return false;
            }
        }
        return true;
    }
}
