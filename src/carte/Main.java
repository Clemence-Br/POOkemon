package carte;

import java.util.ArrayList;

import creature.Pokemon;

public class Main {
    private ArrayList<Pokemon> m_main = new ArrayList<>();

    /**
     * Constructeur de la classe Main.
     * 
     * @param cartes: tableau de Pokemon représentant les cartes à ajouter à la main
     * @throws NullPointerException si le paramètre cartes est null
     * @throws IllegalArgumentException si le tableau cartes n'a pas une taille de 5
     */
    public Main(Pokemon[] cartes){
        if(cartes == null)
        {
            throw new NullPointerException("cartes doit être non null");
        }
        else if(cartes.length != 5)
        {
            throw new IllegalArgumentException("cartes doit être de taille 5");
        }
        for(Pokemon poke : cartes){
            m_main.add(poke);
        }
    }

    /**
     * Renvoie une copie de la liste des Pokémon dans la main.
     * 
     * @return Une ArrayList contenant une copie des Pokémon dans la main.
     */
    public ArrayList<Pokemon> getMain() {
        return new ArrayList<Pokemon>(m_main);
    }

    /**
     * Retourne le nombre de cartes dans la main.
     *
     * @return Le nombre de cartes dans la main.
     */
    public int getNbCartesMain(){
        return m_main.size();
    }

    /**
     * Récupère la carte située à gauche.
     *
     * @return La carte située à gauche.
     */
    public Pokemon getLeftCard(){
        return m_main.get(0);
    }

    /**
     * Ajoute un Pokémon à la main.
     * 
     * @param pokemon: Pokémon à ajouter
     * @throws NullPointerException si pokemon est null
     */
    public void addCarte(Pokemon pokemon){
        if(pokemon == null)
        {
            throw new NullPointerException("pokemon doit être non null");
        }
        m_main.add(pokemon);
    }

    /**
     * Retire une carte Pokemon de la main.
     * 
     * @param poke: carte Pokemon à retirer
     * @return la carte Pokemon retirée, ou null si elle n'a pas été trouvée dans la main
     * @throws NullPointerException si poke est null
     */
    public Pokemon retirerCarte(Pokemon poke){
        if(poke == null)
        {
            throw new NullPointerException("poke doit être non null");
        }
        for(int i = 0; i < m_main.size(); i++){
            if(m_main.get(i).equals(poke)){
                return m_main.remove(i);
            }
        }
        return null;
    }

    /**
     * Vérifie si la main est vide.
     * 
     * @return true si la main est vide, sinon false.
     */
    public boolean estVide(){
        return m_main.isEmpty();
    }
}
