package creature.sort;

import creature.Pokemon;
import creature.Type;
import player.Joueur;

import java.util.Random;
import java.util.Scanner;

public class Plomb extends Pouvoir{
    public Plomb() {
        super("Plomb", "Le Pokémon choisi un Pokémon adverse. " +
                "Le Pokémon change son affinité pour une affinité avec le plomb. " +
                "Le Plomb est un nouvel élément sur lequel tous les autres éléments ont un avantage.", true);
    }

    /**
     * Utilise le pouvoir Plomb sur le Pokémon choisi.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utilise(Joueur joueur, Joueur joueurAdversaire){
        int choix = -1;

        if(joueur.getNom() == "Joueur") {
            Scanner saisie = new Scanner(System.in);
            do {
                System.out.println("Sur quel pokémon voulez-vous appliquer cet effet ?");
                System.out.println("Veuillez choisir saisir un nombre entre 0 et 2");
                while (!saisie.hasNextInt()) {
                    saisie.next();
                }
                choix = saisie.nextInt();
            }
            while (choix < 0 || choix > 2 || joueurAdversaire.getMonTerrain().getTerrain()[choix] == null);
        } else {
            Random rnd = new Random();
            do {
                choix = rnd.nextInt(3);
            }
            while (joueurAdversaire.getMonTerrain().getTerrain()[choix] == null);
        }

        Pokemon poke = joueurAdversaire.getMonTerrain().getTerrain()[choix];
        poke.setType(Type.PLOMB);
        return poke.getNom() + " est maintenant de type plomb !\n";
    }
}
