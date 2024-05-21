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

    public String attaque(Terrain adversaire, Defausse defausseAdverse){
        String attaquesBot = "";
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
                attaquesBot += pokemonBot.getNom() + " inflige " + pokemonBot.attaque(pokemonPossible.get(0)) + "pv à " + pokemonPossible.get(0).getNom() + "\n";
                adversaire.retirerPokemon(pokemonPossible.get(0), defausseAdverse);
                continue;
            }

            pokemonPossible = pokemonPossible.size() == 0 ? new ArrayList<>(Arrays.asList(adversaire.getTerrain())) : pokemonPossible;

            ArrayList<Pokemon> pokeMinHealth = new ArrayList<>();
            int minHealth = Pokemon.getMinVie(pokemonPossible);
            for (Pokemon pokemonAdversaire : pokemonPossible) {
                if(pokemonAdversaire != null && pokemonAdversaire.getVie() == minHealth) {
                    pokeMinHealth.add(pokemonAdversaire);
                }
            }

            if(pokeMinHealth.size() == 1) {
                attaquesBot += pokemonBot.getNom() + " inflige " + pokemonBot.attaque(pokeMinHealth.get(0)) + "pv à " + pokeMinHealth.get(0).getNom() + "\n";
                adversaire.retirerPokemon(pokeMinHealth.get(0), defausseAdverse);
                continue;
            }

            Random rnd = new Random();
            int rndNumber = rnd.nextInt(pokeMinHealth.size());
            Pokemon pokeAattaquer = pokeMinHealth.get(rndNumber);
            attaquesBot += pokemonBot.getNom() + " inflige " + pokemonBot.attaque(pokeAattaquer) + "pv à " + pokeMinHealth.get(rndNumber).getNom() + "\n";
            adversaire.retirerPokemon(pokeAattaquer, defausseAdverse);
        }
        return attaquesBot;
    }
}