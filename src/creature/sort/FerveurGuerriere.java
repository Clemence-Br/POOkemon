package creature.sort;

import creature.Pokemon;
import player.Joueur;

import java.util.Random;
import java.util.Scanner;

public class FerveurGuerriere extends Pouvoir{

    public FerveurGuerriere() {
        super("Ferveur guerrière", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même).\n " +
                "Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, les attaques de celui-ci infligent 10 dégâts de plus.", true);
    }

    public String utiliseJoueur(Joueur joueur, Joueur joueurAdversaire){
        Scanner saisie = new Scanner(System.in);
        int choix = -1;
        do {
            System.out.println("Sur quel pokémon voulez-vous appliquer cet effet ?");
            System.out.println("Veuillez choisir saisir un nombre entre 0 et 2");
            while (!saisie.hasNextInt()) {
                saisie.next();
            }
            choix = saisie.nextInt();
        }
        while (choix < 0 || choix > 2 || joueur.getMonTerrain().getTerrain()[choix] == null);
        saisie.close();
        
        Pokemon poke = joueur.getMonTerrain().getTerrain()[choix];
        poke.setAttaque(10);
        return poke.getNom() + "inflige maintenant 10 dégàts supplémentaires !\n";
    }

    public String utiliseBot(Joueur joueur, Joueur joueurAdversaire){
        Random rnd = new Random();
        int choix = -1;
        do {
            choix = rnd.nextInt(3);
        }
        while (joueur.getMonTerrain().getTerrain()[choix] == null);
        
        Pokemon poke = joueur.getMonTerrain().getTerrain()[choix];
        poke.setAttaque(10);
        return poke.getNom() + "inflige maintenant 10 dégàts supplémentaires !\n";
    }
}
