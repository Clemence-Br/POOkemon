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

    /**
     * Constructeur de la classe Joueur.
     * 
     * @param numJoueur le numéro du joueur (0 ou 1)
     * @param partie l'instance de la partie à laquelle le joueur appartient
     * @throws IllegalArgumentException si le numéro du joueur n'est pas 0 ou 1
     */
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

    /**
     * Pioche un certain nombre de cartes du deck du joueur.
     * Affiche le nombre de cartes à piocher et ajoute les cartes au main du joueur.
     */
    public void pioche(){
        int nbCartesAPiocher = 5 - m_main.getNbCartesMain();
        Affichage.afficherActionPiocher(m_nom, nbCartesAPiocher);
        for(int i = 0; i < nbCartesAPiocher; i++){
            m_main.addCarte(m_deck.getFirstCarte());
        }
    }

    /**
     * Place un Pokémon sur le terrain du joueur à l'indice spécifié.
     * 
     * @param indice l'indice de la case sur laquelle placer le Pokémon (entre 0 et 2)
     * @param poke le Pokémon à placer sur le terrain
     * @throws NullPointerException si le Pokémon est null
     * @throws IllegalArgumentException si l'indice est invalide ou si la case choisie n'est pas vide
     */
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

    /**
     * Effectue une attaque du Pokémon 'monPoke' sur le Pokémon 'other'.
     *
     * @param monPoke Le Pokémon qui effectue l'attaque.
     * @param other Le Pokémon qui subit l'attaque.
     */
    public void attaque(Pokemon monPoke, Pokemon other){
        monPoke.attaque(other);
    }

    /**
     * Utilise le pouvoir du pokemon 'monPoke'.
     * 
     * @param monPoke le Pokémon sur lequel le pouvoir sera utilisé
     * @return la valeur de retour de l'appel à la méthode utilisePouvoir du Pokémon
     */
    public String pouvoir(Pokemon monPoke){
        return monPoke.utilisePouvoir(this, m_appartient.getBot(), false);
    }

    /**
     * Vérifie si la partie est terminée.
     * 
     * @return true si la partie est terminée, sinon false.
     */
    public boolean gameOver(){
        return m_deck.estVide() && m_main.estVide() && m_terrain.caseLibre(0) && m_terrain.caseLibre(1) && m_terrain.caseLibre(2);
    }

    /**
     * Renvoie le terrain du joueur.
     *
     * @return terrain du joueur.
     */
    public Terrain getMonTerrain(){
        return m_terrain;
    }

    /**
     * Renvoie la main associé à ce joueur.
     *
     * @return main associé à ce joueur.
     */
    public Main getMaMain(){
        return m_main;
    }

    /**
     * Renvoie le deck du joueur.
     *
     * @return deck du joueur.
     */
    public Deck getMonDeck(){return m_deck;}

    /**
     * Renvoie la défausse du joueur.
     *
     * @return défausse du joueur.
     */
    public Defausse getMaDefausse(){return m_defausse;}

    /**
     * Renvoie le nom du joueur.
     *
     * @return nom du joueur.
     */
    public String getNom(){return m_nom;}
}