package creature.sort;

import creature.Pokemon;
import player.Joueur;

public class SoinZone extends Pouvoir {
    public SoinZone() {
        super("Soin de Zone", "Chaque Pokémon de son camp regagne 10 points de vie (utilisable à chaque tour).", false);
    }

     /**
     * Utilise le pouvoir SoinZone en mode joueur.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utiliseJoueur(Joueur joueur, Joueur joueurAdvesaire) {

        String result = "";
        for (Pokemon poke : joueur.getMonTerrain().getTerrain()) {
            poke.soin(10);
            result += poke.getNom() + " a été soigné de 10 points de vie !\n";
        }
        return result;
    }

    /**
     * Utilise le pouvoir SoinZone en mode Bot.
     * 
     * @param joueur: joueur qui utilise le pouvoir.
     * @param joueurAdversaire: joueur adverse.
     * @return Un message indiquant que le Pokémon a utilisé le pouvoir.
     */
    public String utiliseBot(Joueur joueur, Joueur joueurAdvesaire) {
        return utiliseJoueur(joueur, joueurAdvesaire);
    }
}
