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

    public Partie(){
        // nombre aléatoire pour déterminer si le joueur est 1er(0) ou 2ème(1)
        // et donne le chiffre inverse au bot
        Random r = new Random();
        int n = r.nextInt(1);

        m_joueur = new Joueur(n);
        m_bot = new Bot(n == 0 ? 1 : 0);
        m_joueurAct = n == 0 ? m_joueur : m_bot;
        m_tour = 0;
    }

    private void joueurSuivant(){
        m_joueurAct = m_joueurAct == m_joueur ? m_bot : m_joueur;
    }

    private Pokemon[] getPokemonTerrain(){
        return m_joueurAct.getMonTerrain().getTerrain();
    }

    private void tourJoueur(){
        Scanner saisie = new Scanner(System.in);
        reloadTerrain();
        // Pioche
        m_joueurAct.pioche();
        if(m_joueurAct.getNom().equals("Joueur")){
            // Place
            for(int i = 0; i < getPokemonTerrain().length; i++){
                if(getPokemonTerrain()[i] == null){
                    Affichage.afficherQuiPoser(m_joueur.getMaMain());
                    int choix = -1;
                    do {
                        choix = saisie.nextInt();
                    }
                    while(choix < 0 || choix > 4);

                    Pokemon pokemon = new Pokemon(m_joueur.getMaMain().getMain().get(choix));
                    m_joueur.posePokemon(i,pokemon);
                    reloadTerrain();
                }
            }
            //Attaque
            if(!m_bot.getMonTerrain().estVide()){
                for(Pokemon poke : getPokemonTerrain()){
                    Affichage.afficherSiAttaquer(poke);
                    String choixAttaque = saisie.next();
                    boolean attaque = !choixAttaque.equals("o") ? false : true;
                    if(attaque){
                        int choixPokemon = -1;
                        do {
                            Affichage.afficherQuiAttaquer(m_bot.getMonTerrain());
                            choixPokemon = saisie.nextInt();
                        }
                        while(choixPokemon < 0 || choixPokemon > 2);

                        Pokemon otherPoke = m_bot.getMonTerrain().getTerrain()[choixPokemon];
                        m_joueur.attaque(poke,otherPoke);
                        reloadTerrain();
                    }
                }
            }
        }
        else{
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
                //Affichage.afficherAttaqueBot(m_bot.attaque(m_joueur.getMonTerrain()));
                reloadTerrain();
            }
        }
    }

    public void partieGlobal(){
        while(!m_joueur.gameOver() && !m_bot.gameOver()){
            tourJoueur();
            joueurSuivant();
            reloadTerrain();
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
