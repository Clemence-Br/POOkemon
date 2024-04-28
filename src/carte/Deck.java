package carte;

import java.util.ArrayList;

import creature.Pokemon;

public class Deck {
    // Package a des fin de test uniquement | DOIT ETRE MIS PRIVE EN VERSION PRODUCTION
    ArrayList<Pokemon> m_deck = new ArrayList<>();

    // Création du deck selon si le joueur est 1er ou 2eme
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

    public int getNbCartesDeck(){
        return m_deck.size();
    }

    // Le deck est vide ?
    public boolean estVide(){
        return m_deck.isEmpty();
    }

    // Renvoi et enlève la première carte du deck
    public Pokemon getFirstCarte(){
        return new Pokemon(m_deck.remove(m_deck.size()-1));
    }
}
