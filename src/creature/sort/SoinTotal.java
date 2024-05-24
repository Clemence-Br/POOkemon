package creature.sort;

import java.util.Random;
import java.util.Scanner;

import creature.Pokemon;
import player.Joueur;

public class SoinTotal extends Pouvoir {
    
    public SoinTotal() {
        super("Soin Total", "le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Celui-ci regagne toute sa vie.", true);
    }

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
        saisie.close();

        Pokemon pokeChoix = joueur.getMonTerrain().getTerrain()[choixPokemon];
        int vie = pokeChoix.getVieMax() - pokeChoix.getVie();
        pokeChoix.soin(vie);

        return pokeChoix.getNom() + " a été soigné de " + vie + " points de vie. Il est desormait full vie !\n";
    }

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
