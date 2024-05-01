package deroulement;

import creature.Pokemon;

public class Terrain {
    private Pokemon[] m_terrain;

    public Terrain(){
        m_terrain = new Pokemon[3];
    }

    public Pokemon[] getTerrain(){
        return m_terrain;
    }

    // La case donnée est-elle vide ?
    public boolean caseLibre(int i){
        return m_terrain[i] == null ? true : false;
    }

    // Place un Pokemon à l'emplacement indiqué
    public void placerPokemon(int i, Pokemon poke){
        m_terrain[i] = poke;
    }
}
