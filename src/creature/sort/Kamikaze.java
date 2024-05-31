package creature.sort;

import java.util.Random;
import java.util.Scanner;

import creature.Pokemon;
import player.Joueur;

public class Kamikaze extends Pouvoir {
    
    public Kamikaze() {
        super("Kamikaze", "Le Pokémon choisi un Pokémon du camp adverse. Les deux Pokémons sont alors éliminés.", true);
    }

    /**
     * Utilise le pouvoir Kamikaze sur le Pokémon choisie.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utilise(Joueur joueur, Joueur joueurAdvesaire) {
        int choixPokemon = -1;
        if(joueur.getNom() == "Joueur") {
            Scanner saisie = new Scanner(System.in);
            do {
                System.out.println("Quel pokemon vouler vous éliminé ?");
                System.out.println("Veuillez saisir un nombre entre 0 et 2");
                while (!saisie.hasNextInt()) {
                    saisie.next();
                }
                choixPokemon = saisie.nextInt();
            }
            while (choixPokemon < 0 || choixPokemon > 2 || joueurAdvesaire.getMonTerrain().getTerrain()[choixPokemon] == null);
        } else {
            Random rnd = new Random();
            do {
                choixPokemon = rnd.nextInt(3);
            }
            while (joueurAdvesaire.getMonTerrain().getTerrain()[choixPokemon] == null);
        }

        Pokemon pokeChoix = joueurAdvesaire.getMonTerrain().getTerrain()[choixPokemon];
        pokeChoix.setVie(0);
        joueurAdvesaire.getMonTerrain().retirerPokemon(pokeChoix, joueurAdvesaire.getMaDefausse());

        return pokeChoix.getNom() + " a été tué !\n";
    }
}
