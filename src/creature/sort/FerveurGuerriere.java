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

    /**
     * Utilise le pouvoir FerveurGuerriere sur un Pokémon choisi par le joueur.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utiliseJoueur(Joueur joueur, Joueur joueurAdversaire){
        Scanner saisie = new Scanner(System.in);
        int choix = -1;
        do {
            System.out.println("Sur quel pokémon voulez-vous appliquer cet effet ?");
            System.out.println("Veuillez saisir un nombre entre 0 et 2");
            while (!saisie.hasNextInt()) {
                saisie.next();
            }
            choix = saisie.nextInt();
        }
        while (choix < 0 || choix > 2 || joueur.getMonTerrain().getTerrain()[choix] == null);
        
        Pokemon poke = joueur.getMonTerrain().getTerrain()[choix];
        poke.setAttaque(10);
        return poke.getNom() + " inflige maintenant 10 dégàts supplémentaires !\n";
    }

    /**
     * Utilise le pouvoir FerveurGuerriere sur un Pokémon choisi par automatiquement par le Bot.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utiliseBot(Joueur joueur, Joueur joueurAdversaire){
        Random rnd = new Random();
        int choix = -1;
        do {
            choix = rnd.nextInt(3);
        }
        while (joueur.getMonTerrain().getTerrain()[choix] == null);
        
        Pokemon poke = joueur.getMonTerrain().getTerrain()[choix];
        poke.setAttaque(10);
        return poke.getNom() + " inflige maintenant 10 dégàts supplémentaires !\n";
    }
}
