package deroulement;

import creature.Pokemon;
import player.Bot;
import player.Joueur;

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
        // Pioche
        m_joueurAct.pioche();
        if(m_joueurAct.equals(Joueur.class)){
            // Place
            for(int i = 0; i < getPokemonTerrain().length; i++){
                if(getPokemonTerrain()[i] == null){
                    // Demander pokemon à poser parmis sa main
                    int choix = -1;
                    do {
                        choix = saisie.nextInt();
                    }
                    while(choix < 0 || choix > 4);

                    Pokemon pokemon = new Pokemon(m_joueur.getMaMain().getMain().get(choix));
                    m_joueur.posePokemon(i,pokemon);
                }
            }
            //Attaque
            if(!m_bot.getMonTerrain().estVide()){
                for(Pokemon poke : getPokemonTerrain()){
                    // Demander si il veut attaquer
                    String choixAttaque = saisie.next();
                    boolean attaque = !choixAttaque.equals("o") ? false : true;
                    if(attaque){
                        int choixPokemon = -1;
                        do {
                            choixPokemon = saisie.nextInt();
                        }
                        while(choixPokemon < 0 || choixPokemon > 2);

                        Pokemon otherPoke = new Pokemon(m_bot.getMonTerrain().getTerrain()[choixPokemon]);
                        m_joueur.attaque(poke,otherPoke);
                    }
                }
            }
        }
        else{
            // Place
            m_bot.posePokemon();
            // Attaque
            if(!m_joueur.getMonTerrain().estVide()){
                m_bot.attaque(m_joueur.getMonTerrain());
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
        // fin de partie : affichage du gagnant ?
    }
}
