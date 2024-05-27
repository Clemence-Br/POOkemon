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
     * Utilise le pouvoir Kamikaze sur un Pokémon choisi par le joueur.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utiliseJoueur(Joueur joueur, Joueur joueurAdvesaire) {
        Scanner saisie = new Scanner(System.in);
        int choixPokemon = -1;
        do {
            System.out.println("Quel pokemon vouler vous éliminé ?");
            System.out.println("Veuillez saisir un nombre entre 0 et 2");
            while (!saisie.hasNextInt()) {
                saisie.next();
            }
            choixPokemon = saisie.nextInt();
        }
        while (choixPokemon < 0 || choixPokemon > 2 || joueurAdvesaire.getMonTerrain().getTerrain()[choixPokemon] == null);

        Pokemon pokeChoix = joueurAdvesaire.getMonTerrain().getTerrain()[choixPokemon];
        pokeChoix.setVie(0);
        joueurAdvesaire.getMonTerrain().retirerPokemon(pokeChoix, joueurAdvesaire.getMaDefausse());

        return pokeChoix.getNom() + " a été tué !\n";
    }

    /**
     * Utilise le pouvoir Kamikaze sur un Pokémon choisi automatiquement par le Bot.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utiliseBot(Joueur joueur, Joueur joueurAdvesaire) {
        Random rnd = new Random();
        int choixPokemon = -1;
        do {
            choixPokemon = rnd.nextInt(3);
        }
        while (joueurAdvesaire.getMonTerrain().getTerrain()[choixPokemon] == null);

        Pokemon pokeChoix = joueurAdvesaire.getMonTerrain().getTerrain()[choixPokemon];
        pokeChoix.setVie(0);
        joueurAdvesaire.getMonTerrain().retirerPokemon(pokeChoix, joueurAdvesaire.getMaDefausse());

        return pokeChoix.getNom() + " a été tué !\n";
    }
}
