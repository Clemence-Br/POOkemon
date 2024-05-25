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
        int n = r.nextInt(2);

        m_joueur = new Joueur(n, this);
        m_bot = new Bot(n == 0 ? 1 : 0, this);
        m_joueurAct = n == 0 ? m_joueur : m_bot;
        m_tour = 0;
    }

    public Joueur getJoueur() {
        return m_joueur;
    }

    public Joueur getBot() {
        return m_bot;
    }

    private void joueurSuivant(){
        m_joueurAct = m_joueurAct == m_joueur ? m_bot : m_joueur;
    }

    private Pokemon[] getPokemonTerrain(){
        return m_joueurAct.getMonTerrain().getTerrain();
    }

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
