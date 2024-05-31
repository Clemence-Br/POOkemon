package deroulement;

import carte.Defausse;
import creature.Pokemon;
import player.Joueur;

public class Terrain {
    private Pokemon[] m_terrain;
    private Joueur m_appartient;

    /**
    * Constructeur de la classe Terrain.
    * 
    * @param joueur: joueur auquel le terrain appartient.
    */
    public Terrain(Joueur joueur){
        m_terrain = new Pokemon[3];
        m_appartient = joueur;
    }

    /**
     * Renvoie le tableau de Pokémon représentant le terrain.
     *
     * @return Le tableau de Pokémon représentant le terrain.
     */
    public Pokemon[] getTerrain(){
        return m_terrain;
    }

    /**
     * Renvoie le joueur auquel appartient le terrain.
     *
     * @return Le joueur auquel appartient le terrain.
     */
    public Joueur getJoueur() {
        return m_appartient;
    }

    /**
     * Vérifie si la case spécifiée est libre.
     * 
     * @param i: indice de la case à vérifier
     * @return true si la case est libre, false sinon
     * @throws IllegalArgumentException si l'indice est en dehors de la plage valide (0 à 2)
     */
    public boolean caseLibre(int i){
        if(i < 0 || i > 2)
        {
            throw new IllegalArgumentException("i doit être entre 0 et 2");
        }
        return m_terrain[i] == null;
    }

    /**
     * Retire un Pokémon du terrain et le place dans la défausse si celui-ci est mort.
     * 
     * @param poke: Pokémon à retirer
     * @param defausse: défausse où placer le Pokémon retiré
     */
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

    /**
     * Place un Pokémon sur le terrain à l'indice spécifié.
     * 
     * @param i: indice où placer le Pokémon
     * @param poke le Pokémon à placer sur le terrain
     * @throws IllegalArgumentException si l'indice est en dehors de la plage valide (0 à 2)
     */
    public void placerPokemon(int i, Pokemon poke){
        if(i < 0 || i > 2)
        {
            throw new IllegalArgumentException("i doit être entre 0 et 2");
        }
        m_terrain[i] = poke;
    }

    /**
     * Vérifie si un Pokémon appartient au terrain.
     * 
     * @param poke: Pokémon à vérifier.
     * @return true si le Pokémon appartient au terrain, sinon false.
     */
    public boolean appartientAuTerrain(Pokemon poke){
        for(Pokemon p : m_terrain){
            if(p.equals(poke)){
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si le terrain est vide.
     * 
     * @return true si le terrain est vide, sinon false.
     */
    public boolean estVide(){
        for(Pokemon poke : m_terrain){
            if(poke != null){
                return false;
            }
        }
        return true;
    }
}
