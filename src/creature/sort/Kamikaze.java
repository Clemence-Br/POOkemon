package creature.sort;

import java.util.Scanner;

import creature.Pokemon;
import player.Joueur;

public class Kamikaze extends Pouvoir {
    
    public Kamikaze() {
        super("Kamikaze", "le Pokémon choisi un Pokémon du camp adverse. Les deux Pokémons sont alors éliminés.", true);
    }

    public String utilise(Joueur joueur, Joueur joueurAdvesaire) {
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
        saisie.close();

        Pokemon pokeChoix = joueurAdvesaire.getMonTerrain().getTerrain()[choixPokemon];
        pokeChoix.setVie(0);

        return pokeChoix.getNom() + " a été tué !\n";
    }
}
