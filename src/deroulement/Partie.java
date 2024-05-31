package deroulement;

import creature.Pokemon;
import player.Bot;
import player.Joueur;
import visuel.Affichage;

import java.util.Random;
import java.util.Scanner;

public class Partie {
    private Joueur m_joueur;
    private Bot m_bot;
    private Joueur m_joueurAct;
    private int m_tour;

    /**
    * Constructeur de la classe Partie.
    * Initialise une nouvelle partie en créant un joueur humain et un bot.
    * Détermine aléatoirement le premier joueur et attribue le chiffre inverse au bot.
    * Initialise le tour à 0.
    */
    public Partie(){
        // nombre aléatoire pour déterminer si le joueur est 1er(0) ou 2ème(1)
        // et donne le chiffre inverse au bot
        Random r = new Random();
        int n = r.nextInt(2);

        m_joueur = new Joueur(n, this);
        m_bot = new Bot(n == 0 ? 1 : 0, this);
        m_joueurAct = n == 0 ? m_joueur : m_bot;
        m_tour = 0;
    }

    /**
     * Renvoie le joueur humain associé à cette partie.
     *
     * @return Le joueur humain associé à cette partie.
     */
    public Joueur getJoueur() {
        return m_joueur;
    }

    /**
     * Renvoie le joueur bot de la partie.
     *
     * @return Le joueur bot de la partie.
     */
    public Joueur getBot() {
        return m_bot;
    }

    /**
     * Passe au joueur suivant.
     * Cette méthode met à jour le joueur actuel en fonction du joueur actuel :
     * - Si le joueur actuel est égal au joueurhumain, le joueur actuel devient le bot.
     * - Sinon, le joueur actuel devient le joueur humain.
     */
    private void joueurSuivant(){
        m_joueurAct = m_joueurAct == m_joueur ? m_bot : m_joueur;
    }

    /**
     * Renvoie les Pokémon présents sur le terrain du joueur actuel.
     *
     * @return un tableau de Pokémon représentant les Pokémon présents sur le terrain du joueur actuel.
     */
    private Pokemon[] getPokemonTerrain(){
        return m_joueurAct.getMonTerrain().getTerrain();
    }

    /**
     * Méthode qui gère le tour du joueur.
     * Elle effectue les actions suivantes :
     * 1. Charge terrain.
     * 2. Pioche une carte si le deck du joueur n'est pas vide.
     * 3. Si le joueur est humain :
     *    - Demande au joueur de placer un Pokémon sur le terrain s'il y a de la place et des cartes en main.
     *    - Si le Pokémon sur le terrain possède un pouvoir, demande au joueur s'il souhaite l'utiliser.
     *    - Si le Pokémon sur le terrain peut attaquer, demande au joueur s'il souhaite attaquer et contre quel Pokémon.
     * 4. Si le joueur est un bot :
     *    - Attend pendant 2 secondes pour simuler la réflexion du bot.
     *    - Place un Pokémon sur le terrain.
     *    - Attend à nouveau pendant 2 secondes.
     *    - Si le bot a des Pokémon sur le terrain, attaque avec l'un d'eux.
     * 5. Recharge le terrain après chaque action.
     */
    private void tourJoueur(){
        reloadTerrain();
        // Pioche
        if(!m_joueurAct.getMonDeck().estVide()){
            m_joueurAct.pioche();
        }

        if(m_joueurAct.getNom().equals("Joueur")){
            Scanner saisie = new Scanner(System.in);
            // Place
            for(int i = 0; i < getPokemonTerrain().length; i++){
                if(getPokemonTerrain()[i] == null && !m_joueur.getMaMain().estVide()){
                    Affichage.afficherQuiPoser(m_joueur.getMaMain());
                    int choix = -1;
                    do {
                        while (!saisie.hasNextInt()) {
                            saisie.next();
                        }
                        choix = saisie.nextInt();
                    }
                    while (choix < 0 || choix > m_joueur.getMaMain().getMain().size() - 1);

                    Pokemon pokemon = new Pokemon(m_joueur.getMaMain().getMain().get(choix));
                    m_joueur.posePokemon(i,pokemon);
                    reloadTerrain();
                }
            }

            if(!m_bot.getMonTerrain().estVide()){
                for(int i = 0; i < getPokemonTerrain().length; i++){
                    // Pouvoir
                    if(getPokemonTerrain()[i] != null) {
                        if(getPokemonTerrain()[i].getPouvoir() != null){
                            Affichage.afficherSiUtiliserPouvoir(getPokemonTerrain()[i]);
                            String choixPouvoir = "";

                            do {
                                choixPouvoir = saisie.next();
                            }
                            while (!choixPouvoir.equals("o") && !choixPouvoir.equals("n"));
                            boolean pouvoir = !choixPouvoir.equals("o") ? false : true;
                            if(pouvoir){
                                System.out.println(m_joueur.pouvoir(getPokemonTerrain()[i]));
                            }
                            reloadTerrain();
                        }

                        //Attaque
                        if(getPokemonTerrain()[i] != null){
                            Affichage.afficherSiAttaquer(getPokemonTerrain()[i]);
                            String choixAttaque = "";

                            do {
                                choixAttaque = saisie.next();
                            }
                            while (!choixAttaque.equals("o") && !choixAttaque.equals("n"));
                            boolean attaque = !choixAttaque.equals("o") ? false : true;

                            if (attaque) {
                                int choixPokemon = -1;
                                do {
                                    Affichage.afficherQuiAttaquer(m_bot.getMonTerrain());
                                    while (!saisie.hasNextInt()) {
                                        Affichage.afficherQuiAttaquer(m_bot.getMonTerrain());
                                        saisie.next();
                                    }
                                    choixPokemon = saisie.nextInt();
                                }
                                while (choixPokemon < 0 || choixPokemon > 2 || m_bot.getMonTerrain().getTerrain()[choixPokemon] == null);

                                Pokemon otherPoke = m_bot.getMonTerrain().getTerrain()[choixPokemon];
                                m_joueur.attaque(getPokemonTerrain()[i], otherPoke);
                                m_bot.getMonTerrain().retirerPokemon(otherPoke, m_bot.getMaDefausse());
                                reloadTerrain();
                            }
                        }
                    }
                }
            }
        }
        else{
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Veuillez attendre que le bot finisse son action");
            }
            // Place
            reloadTerrain();
            m_bot.posePokemon();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Veuillez attendre que le bot finisse son action");
            }
            reloadTerrain();

            // Attaque
            if(!m_joueur.getMonTerrain().estVide()){
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    System.out.println("Veuillez attendre que le bot finisse son action");
                }
                Affichage.afficherAttaqueBot(m_bot.attaque(m_joueur.getMonTerrain(), m_joueur.getMaDefausse()));
                reloadTerrain();
            }
        }
    }

    /**
     * Méthode qui gère le déroulement global de la partie.
     * La partie se déroule tant que le joueur et le bot ne sont pas en game over.
     * À chaque tour, le joueur joue, puis le joueur suivant joue.
     * Le tour est incrémenté à chaque fois.
     * Une fois la partie terminée, affiche un message de fin de jeu en fonction du résultat.
     */
    public void partieGlobal(){
        while(!m_joueur.gameOver() && !m_bot.gameOver()){
            tourJoueur();
            joueurSuivant();
            tourJoueur();
            m_tour++;
            joueurSuivant();
        }
        if(m_joueur.gameOver()){
            Affichage.afficherFinJeu(false);
        }
        else{
            Affichage.afficherFinJeu(true);
        }
    }

    private void reloadTerrain(){
        Affichage.afficherTour(m_tour, m_joueurAct.getNom());
        Affichage.afficherPioche(m_bot.getMonDeck());
        Affichage.afficherDefausse(m_bot.getMaDefausse());
        Affichage.afficherTerrain(m_bot.getMonTerrain());

        Affichage.ligneDeDemarcation();

        Affichage.afficherTerrain(m_joueur.getMonTerrain());
        Affichage.afficherPioche(m_joueur.getMonDeck());
        Affichage.afficherDefausse(m_joueur.getMaDefausse());
        Affichage.afficherMain(m_joueur.getMaMain());
    }
}
