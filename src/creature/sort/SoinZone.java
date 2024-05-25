package creature.sort;

import creature.Pokemon;
import player.Joueur;

public class SoinZone extends Pouvoir {
    public SoinZone() {
        super("Soin de Zone", "Chaque Pokémon de son camp regagne 10 points de vie (utilisable à chaque tour).", false);
    }

    public String utiliseJoueur(Joueur joueur, Joueur joueurAdvesaire) {

        String result = "";
        for (Pokemon poke : joueur.getMonTerrain().getTerrain()) {
            poke.soin(10);
            result += poke.getNom() + " a été soigné de 10 points de vie !\n";
        }
        return result;
    }

    public String utiliseBot(Joueur joueur, Joueur joueurAdvesaire) {
        return utiliseJoueur(joueur, joueurAdvesaire);
    }
}
