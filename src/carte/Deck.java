package carte;

import java.util.ArrayList;

import creature.Pokemon;

public class Deck {
    private ArrayList<Pokemon> m_deck;

    // Création du deck selon si le joueur est 1er ou 2eme
    public Deck(int numJoueur){
        if(numJoueur == 1){
            for(int i = 0; i < 20; i++){
                m_deck.add(Pokemon.createRandomPokemon());
            }
        }
        else{
            for(int i = 0; i < 21; i++){
                m_deck.add(Pokemon.createRandomPokemon());
            }
        }
    }

    // Le deck est vide ?
    public boolean estVide(){
        return m_deck.isEmpty();
    }

    // Renvoi et enlève la première carte du deck
    public Pokemon getFirstCarte(){
        Pokemon carte =  new Pokemon(m_deck.get(m_deck.size()-1));
        m_deck.remove(m_deck.size()-1);
        return carte;
    }
}
