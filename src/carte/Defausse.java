package carte;

import creature.Pokemon;

import java.util.ArrayList;

public class Defausse {
    private ArrayList<Pokemon> m_defausse;

    /**
    * Constructeur de la classe Defausse.
    * Initialise une nouvelle liste de cartes défaussées vide.
    */
    public Defausse(){
        m_defausse = new ArrayList<>();
    }

    /**
     * Renvoie le nombre de cartes dans la défausse.
     *
     * @return Le nombre de cartes dans la défausse.
     */
    public int getNbCartesDefausse(){
        return m_defausse.size();
    }

    /**
     * Ajoute une carte Pokémon à la défausse.
     * 
     * @param poke: carte Pokémon à ajouter
     * @throws NullPointerException si la carte Pokémon est nulle
     */
    public void ajoutCarte(Pokemon poke){
        if(poke == null)
        {
            throw new NullPointerException("poke doit être non null");
        }
        m_defausse.add(new Pokemon(poke));
    }
}
