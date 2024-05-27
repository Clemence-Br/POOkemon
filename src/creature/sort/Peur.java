package creature.sort;

import creature.Pokemon;
import player.Joueur;

import java.util.Random;
import java.util.Scanner;

public class Peur extends Pouvoir{
    public Peur() {
        super("Peur", "Le Pokémon choisi un Pokémon du camp adverse.\n" +
                " Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, " +
                "les attaques de celui-ci infligent 10 dégâts de moins.", true);
    }

    /**
     * Utilise le pouvoir Peur sur un Pokémon choisi par le joueur.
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
            System.out.println("Veuillez choisir saisir un nombre entre 0 et 2");
            while (!saisie.hasNextInt()) {
                saisie.next();
            }
            choix = saisie.nextInt();
        }
        while (choix < 0 || choix > 2 || joueurAdversaire.getMonTerrain().getTerrain()[choix] == null);

        Pokemon poke = joueurAdversaire.getMonTerrain().getTerrain()[choix];
        poke.setAttaque(-10);
        return poke.getNom() + " inflige maintenant 10 dégàts de moins !\n";
    }

    /**
     * Utilise le pouvoir Peur sur un Pokémon choisi automatiquement par le Bot.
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
        while (joueurAdversaire.getMonTerrain().getTerrain()[choix] == null);

        Pokemon poke = joueurAdversaire.getMonTerrain().getTerrain()[choix];
        poke.setAttaque(-10);
        return poke.getNom() + " inflige maintenant 10 dégàts de moins !\n";
    }
}
