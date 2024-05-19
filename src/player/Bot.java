package player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import carte.Defausse;
import creature.Pokemon;
import creature.Type;
import deroulement.Terrain;

public class Bot extends Joueur {

    public Bot(int numJoueur){
        super(numJoueur);
        m_nom = "Bot";
    }

    public void posePokemon(){
        for(int i = 0; i < m_terrain.getTerrain().length; i++){
            if(m_terrain.caseLibre(i) && !m_main.estVide()){
                m_terrain.placerPokemon(i, m_main.retirerCarte(m_main.getLeftCard()));
            }
        }
    }

    public void attaque(Terrain adversaire, Defausse defausseAdverse){
        for (Pokemon pokemonBot : super.m_terrain.getTerrain()) {
            if(pokemonBot == null){
                continue;
            }
            ArrayList<Pokemon> pokemonPossible = new ArrayList<>();
            for (Pokemon pokemonAdversaire : adversaire.getTerrain()) {
                if(pokemonAdversaire != null && Type.affinite(pokemonBot.getType(), pokemonAdversaire.getType()) == 2) {
                    pokemonPossible.add(pokemonAdversaire);
                }
            }

            if(pokemonPossible.size() == 1) {
                pokemonBot.attaque(pokemonPossible.get(0));
                adversaire.retirerPokemon(pokemonPossible.get(0), defausseAdverse);
                continue;
            }

            pokemonPossible = pokemonPossible.size() == 0 ? new ArrayList<>(Arrays.asList(adversaire.getTerrain())) : pokemonPossible;
            pokemonPossible.removeIf(pokemon -> pokemon == null);
            if(pokemonPossible.isEmpty()){
             continue;
            }

            ArrayList<Pokemon> pokeMinHealth = new ArrayList<>();
            int minHealth = Pokemon.getMinVie(pokemonPossible);
            for (Pokemon pokemon : pokemonPossible) {
                if(pokemon.getVie() == minHealth) {
                    pokeMinHealth.add(pokemon);
                }
            }

            if(pokeMinHealth.size() == 1) {
                pokemonBot.attaque(pokeMinHealth.get(0));
                adversaire.retirerPokemon(pokeMinHealth.get(0), defausseAdverse);
                continue;
            }

            Random rnd = new Random();
            Pokemon pokeAattaquer = pokeMinHealth.get(rnd.nextInt(pokeMinHealth.size()));
            pokemonBot.attaque(pokeAattaquer);
            adversaire.retirerPokemon(pokeAattaquer, defausseAdverse);
        }
    }
}