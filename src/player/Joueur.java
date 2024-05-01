package player;

import carte.Deck;
import carte.Defausse;
import carte.Main;
import creature.Pokemon;
import deroulement.Terrain;

public class Joueur {
    protected Deck m_deck;
    protected Main m_main;
    protected Terrain m_terrain;
    protected Defausse m_defausse;

    public Joueur(int numJoueur){
        m_deck = new Deck(numJoueur);

        Pokemon[] firstCards = new Pokemon[5];
        for(int i = 0; i < firstCards.length; i++){
            firstCards[i] = Pokemon.createRandomPokemon();
        }
        m_main = new Main(firstCards);
    }

    public void pioche(){
        int nbCartesAPiocher = 5 - m_main.getNbCartesMain();
        for(int i = 0; i < nbCartesAPiocher; i++){
            m_main.addCarte(m_deck.getFirstCarte());
        }
    }

    public void posePokemon(int indice, Pokemon poke){
        if(m_terrain.caseLibre(indice) == true){
            m_terrain.placerPokemon(indice, m_main.retirerCarte(poke));
        }
        else{
            throw new IllegalArgumentException("la case choisie doit être vide");
        }
    }

    public void attaque(Pokemon monPoke, Pokemon other){
        // il faudra vérifier si les pokémons en paramètres sont bien dans les bons terrains
        monPoke.attaque(other);
    }

    public boolean gameOver(){
        return m_deck.estVide() ? (m_main.estVide() ? true : false) : false;
    }
}
