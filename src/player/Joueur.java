package player;

import carte.Deck;
import carte.Defausse;
import carte.Main;
import creature.Pokemon;
import deroulement.Partie;
import deroulement.Terrain;
import visuel.Affichage;

public class Joueur {
    protected String m_nom;
    protected Deck m_deck;
    protected Main m_main;
    protected Terrain m_terrain;
    protected Defausse m_defausse;
    protected Partie m_appartient;

    public Joueur(int numJoueur, Partie partie){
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
        m_terrain = new Terrain(this);
        m_nom = "Joueur";
        m_appartient = partie;
    }

    public void pioche(){
        int nbCartesAPiocher = 5 - m_main.getNbCartesMain();
        Affichage.afficherActionPiocher(m_nom, nbCartesAPiocher);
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

    public void attaque(Pokemon monPoke, Pokemon other){
        monPoke.attaque(other);
    }

    public String pouvoir(Pokemon monPoke){
        return monPoke.utilisePouvoir(this, m_appartient.getBot(), false);
    }

    public boolean gameOver(){
        return m_deck.estVide() && m_main.estVide() && m_terrain.caseLibre(0) && m_terrain.caseLibre(1) && m_terrain.caseLibre(2);
    }

    public Terrain getMonTerrain(){
        return m_terrain;
    }

    public Main getMaMain(){
        return m_main;
    }

    public Deck getMonDeck(){return m_deck;}

    public Defausse getMaDefausse(){return m_defausse;}

    public String getNom(){return m_nom;}
}