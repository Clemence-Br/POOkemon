package creature.sort;

import creature.Pokemon;
import creature.Type;
import player.Joueur;

import java.util.Random;
import java.util.Scanner;

public class Ether extends Pouvoir{

    public Ether() {
        super("Ether", "Le Pokémon choisi un Pokémon de son camp (éventuellement lui-même).\n " +
                "Le Pokémon change son affinité pour une affinité avec l'Ether.\n " +
                "L'Éther est un nouvel élément ayant un avantage sur tous les autres.", true);
    }

    /**
     * Utilise le pouvoir Ether sur un Pokémon choisi par le joueur.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon est maintenant de type Ether.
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
        while (choix < 0 || choix > 2 || joueur.getMonTerrain().getTerrain()[choix] == null);

        Pokemon poke = joueur.getMonTerrain().getTerrain()[choix];
        poke.setType(Type.ETHER);
        return poke.getNom() + " est maintenant de type ether !\n";
    }

    /**
     * Utilise le pouvoir Ether sur un Pokémon choisi par automatiquement par le Bot.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon est maintenant de type Ether.
     */
    public String utiliseBot(Joueur joueur, Joueur joueurAdversaire){
        Random rnd = new Random();
        int choix = -1;
        do {
            choix = rnd.nextInt(3);
        }
        while (joueur.getMonTerrain().getTerrain()[choix] == null);

        Pokemon poke = joueur.getMonTerrain().getTerrain()[choix];
        poke.setType(Type.ETHER);
        return poke.getNom() + " est maintenant de type ether !\n";
    }
}
