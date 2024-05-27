package carte;

import java.util.ArrayList;

import creature.Pokemon;

public class Deck {
    // Package a des fin de test uniquement | DOIT ETRE MIS PRIVE EN VERSION PRODUCTION
    ArrayList<Pokemon> m_deck = new ArrayList<>();

    /**
     * Crée un nouveau deck pour un joueur donné.
     * 
     * @param numJoueur le numéro du joueur (0 ou 1)
     * @throws IllegalArgumentException si numJoueur n'est pas égal à 0 ou 1
     */
    public Deck(int numJoueur){
        if(numJoueur == 0){
            for(int i = 0; i < 20; i++){
                m_deck.add(Pokemon.createRandomPokemon());
            }
        }
        else if(numJoueur == 1){
            for(int i = 0; i < 21; i++){
                m_deck.add(Pokemon.createRandomPokemon());
            }
        }
        else{
            throw new IllegalArgumentException("numJoueur doit valoir 0 ou 1");
        }
    }

    /**
     * Renvoie le nombre de cartes dans le deck.
     *
     * @return Le nombre de cartes dans le deck.
     */
    public int getNbCartesDeck(){
        return m_deck.size();
    }

    /**
     * Vérifie si le deck est vide.
     * 
     * @return true si le deck est vide, sinon false.
     */
    public boolean estVide(){
        return m_deck.isEmpty();
    }

    /**
     * Récupère et renvoie la première carte du deck.
     *
     * @return La première carte du deck.
     */
    public Pokemon getFirstCarte(){
        return new Pokemon(m_deck.remove(m_deck.size()-1));
    }
}
