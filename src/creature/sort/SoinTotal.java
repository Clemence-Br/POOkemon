package creature.sort;

import java.util.Random;
import java.util.Scanner;

import creature.Pokemon;
import player.Joueur;

public class SoinTotal extends Pouvoir {
    
    public SoinTotal() {
        super("Soin Total", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Celui-ci regagne toute sa vie.", true);
    }

    /**
     * Utilise le pouvoir SoinTotal sur un Pokémon choisi par le joueur.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utiliseJoueur(Joueur joueur, Joueur joueurAdvesaire) {
        Scanner saisie = new Scanner(System.in);
        int choixPokemon = -1;
        do {
            System.out.println("Quel pokemon vouler vous soigné ?");
            System.out.println("Veuillez saisir un nombre entre 0 et 2");
            while (!saisie.hasNextInt()) {
                saisie.next();
            }
            choixPokemon = saisie.nextInt();
        }
        while (choixPokemon < 0 || choixPokemon > 2 || joueur.getMonTerrain().getTerrain()[choixPokemon] == null);

        Pokemon pokeChoix = joueur.getMonTerrain().getTerrain()[choixPokemon];
        int vie = pokeChoix.getVieMax() - pokeChoix.getVie();
        pokeChoix.soin(vie);

        return pokeChoix.getNom() + " a été soigné de " + vie + " points de vie. Il est desormait full vie !\n";
    }

    /**
     * Utilise le pouvoir SoinTotal sur un Pokémon choisi automatiquement par le Bot.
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
        while (joueur.getMonTerrain().getTerrain()[choixPokemon] == null);

        Pokemon pokeChoix = joueur.getMonTerrain().getTerrain()[choixPokemon];
        int vie = pokeChoix.getVieMax() - pokeChoix.getVie();
        pokeChoix.soin(vie);

        return pokeChoix.getNom() + " a été soigné de " + vie + " points de vie. Il est desormait full vie !\n";
    }
}
