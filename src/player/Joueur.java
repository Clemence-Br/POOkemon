package player;

import carte.Deck;
import carte.Main;
import creature.Pokemon;

public class Joueur {
    private Deck m_deck;
    private Main m_main;

    public Joueur(int numJoueur){
        m_deck = new Deck(numJoueur);

        Pokemon[] firstCards = new Pokemon[5];
        for(int i = 0; i < firstCards.length; i++){
            firstCards[i] = Pokemon.createRandomPokemon();
        }
        m_main = new Main(firstCards);
    }

    public void pioche(){ // jsp si on renvoi les pokemon quand on pioche ou juste ajoute à la main?
        int nbCartesAPiocher = 5 - m_main.getNbCartesMain();
        for(int i = 0; i < nbCartesAPiocher; i++){
            m_main.addCarte(m_deck.getFirstCarte());
        }
    }

    public void posePokemon(Pokemon poke){
        // caseVide du terrain = m_main.retirerCarte(poke);
    }

    public void attaque(Pokemon monPoke, Pokemon other){
        // il faudra vérifier si les pokémons en paramètres sont bien dans les bons terrains
        monPoke.attaque(other);
    }

    public boolean gameOver(){
        return m_deck.estVide() ? (m_main.estVide() ? true : false) : false;
    }
}
