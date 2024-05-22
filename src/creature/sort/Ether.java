package creature.sort;

import creature.Pokemon;
import creature.Type;
import player.Joueur;

import java.util.Scanner;

public class Ether extends Pouvoir{

    public Ether() {
        super("Ether", "Le Pokémon choisi un Pokémon de son camp (éventuellement lui-même).\n " +
                "Le Pokémon change son affinité pour une affinité avec l'Ether.\n " +
                "L'Éther est un nouvel élément ayant un avantage sur tous les autres.", true);
    }

    public String utilise(Joueur joueur, Joueur joueurAdversaire){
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
        poke.setType(Type.ETHER);
        return " utilise Ether sur " + poke.getNom() + " qui est maintenant de type ether !\n";
    }
}
