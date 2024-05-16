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
        if(numJoueur != 0 && numJoueur != 1){
            throw new IllegalArgumentException("numJoueur doit valoir 0 ou 1");
        }
        m_deck = new Deck(numJoueur);

        Pokemon[] firstCards = new Pokemon[5];
        for(int i = 0; i < firstCards.length; i++){
            firstCards[i] = m_deck.getFirstCarte();
        }
        m_main = new Main(firstCards);
        m_defausse = new Defausse();
        m_terrain = new Terrain();
    }

    public void pioche(){
        int nbCartesAPiocher = 5 - m_main.getNbCartesMain();
        for(int i = 0; i < nbCartesAPiocher; i++){
            m_main.addCarte(m_deck.getFirstCarte());
        }
    }

    public void posePokemon(int indice, Pokemon poke){
        if(poke == null){
            throw new NullPointerException("poke doit être non null");
        }
        else if(indice < 0 || indice > 2){
            throw new IllegalArgumentException("indice doit être entre 0 et 2");
        }
        else if(!m_terrain.caseLibre(indice)){
            throw new IllegalArgumentException("la case choisie doit être vide");
        }
        else{
            m_terrain.placerPokemon(indice, m_main.retirerCarte(poke)); 
        }
    }

    public void attaque(Pokemon monPoke, Pokemon other, Terrain terrainAdverse){
        // il faudra vérifier si les pokémons en paramètres sont bien dans les bons terrains
        if(!m_terrain.appartientAuTerrain(monPoke) || terrainAdverse.appartientAuTerrain(other)){
            throw new IllegalArgumentException("les pokémons choisis doivent êtres valide");
        }
        else{
            monPoke.attaque(other);
        }
    }

    public boolean gameOver(){
        return m_deck.estVide() && m_main.estVide() && m_terrain.caseLibre(0) && m_terrain.caseLibre(1) && m_terrain.caseLibre(2);
    }
}
