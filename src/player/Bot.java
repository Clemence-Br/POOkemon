package player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import creature.Pokemon;
import creature.Type;
import deroulement.Terrain;

public class Bot extends Joueur {

    public Bot(int numJoueur){
        super(numJoueur);
    }

    public void posePokemon(){  // pose dans l'ordre de sa main (carte de gauche)
        for(int i = 0; i < m_terrain.getTerrain().length; i++){
            if(m_terrain.caseLibre(i)){
                m_terrain.placerPokemon(i, m_main.retirerCarte(m_main.getLeftCard()));
            }
        }
    }

    public ArrayList<RecapDegat> attaque(Terrain adversaire){
        ArrayList<RecapDegat> recap = new ArrayList<>();
        for (Pokemon pokemonBot : super.m_terrain.getTerrain()) {
            ArrayList<Pokemon> pokemonPossible = new ArrayList<>();
            
            for (Pokemon pokemonAdversaire : adversaire.getTerrain()) {
                if(Type.affinite(pokemonBot.getType(), pokemonAdversaire.getType()) == 2) {
                    pokemonPossible.add(pokemonAdversaire);
                }
            }

            if(pokemonPossible.size() == 1) {
                recap.add(new RecapDegat(pokemonBot.getNom(),pokemonPossible.get(0).getNom(),pokemonBot.attaque(pokemonPossible.get(0))));
                continue;
            }

            pokemonPossible = pokemonPossible.size() == 0 ? new ArrayList<>(Arrays.asList(adversaire.getTerrain())) : pokemonPossible;
            ArrayList<Pokemon> pokeMinHealth = new ArrayList<>();

            int minHealth = Pokemon.getMinVie(pokemonPossible);
            for (Pokemon pokemon : pokemonPossible) {
                if(pokemon.getVie() == minHealth) {
                    pokeMinHealth.add(pokemon);
                }
            }

            if(pokeMinHealth.size() == 1) {
                recap.add(new RecapDegat(pokemonBot.getNom(),pokeMinHealth.get(0).getNom(),pokemonBot.attaque(pokeMinHealth.get(0))));
                continue;
            }

            Random rnd = new Random();
            int rndNumber = rnd.nextInt(pokeMinHealth.size());
            recap.add(new RecapDegat(pokemonBot.getNom(),pokeMinHealth.get(rndNumber).getNom(),pokemonBot.attaque(pokeMinHealth.get(rndNumber))));
        }
        return recap;
    }
}