package creature.sort;

import creature.Pokemon;
import creature.Type;
import player.Joueur;

import java.util.Random;
import java.util.Scanner;

public class Plomb extends Pouvoir{
    public Plomb() {
        super("Plomb", "Le Pokémon choisi un Pokémon adverse.\n " +
                "Le Pokémon change son affinité pour une affinité avec le plomb.\n " +
                "Le Plomb est un nouvel élément sur lequel tous les autres éléments ont un avantage.\n", true);
    }

    /**
     * Utilise le pouvoir Plomb sur un Pokémon choisi par le joueur.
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
        poke.setType(Type.PLOMB);
        return poke.getNom() + " est maintenant de type plomb !\n";
    }

    /**
     * Utilise le pouvoir Plomb sur un Pokémon choisi automatiquement par le Bot.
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
        poke.setType(Type.PLOMB);
        return poke.getNom() + " est maintenant de type plomb !\n";
    }
}
