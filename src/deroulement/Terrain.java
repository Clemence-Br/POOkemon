package deroulement;

import java.util.Arrays;

import carte.Defausse;
import creature.Pokemon;

public class Terrain {
    private Pokemon[] m_terrain;

    public Terrain(){
        m_terrain = new Pokemon[3];
    }

    public Pokemon[] getTerrain(){
        return m_terrain;//Arrays.copyOf(m_terrain, m_terrain.length);
    }

    public boolean caseLibre(int i){
        if(i < 0 || i > 2)
        {
            throw new IllegalArgumentException("i doit être entre 0 et 2");
        }
        return m_terrain[i] == null;
    }

    public void retirerPokemon(Pokemon poke, Defausse defausse){
        if(poke.estMort()) {
            for(int i = 0; i < m_terrain.length; i++){
                if(m_terrain[i] == poke){
                    m_terrain[i] = null;
                    defausse.ajoutCarte(poke);
                }
            }
        }
    }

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
