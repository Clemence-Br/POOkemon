package visuel;

import carte.Deck;
import carte.Defausse;
import carte.Main;
import creature.Pokemon;
import deroulement.Partie;
import deroulement.Terrain;
import player.Joueur;
import player.RecapDegat;

import java.util.ArrayList;

public class Affichage {
    public static void afficherTerrain(Terrain terrain) {
        String[] attaques = new String[3];
        String[] vies = new String[3];
        String[] affinites = new String[3];
        String[] noms = new String[3];

        for (int i = 0; i < 3; i++) {
            if (i < terrain.getTerrain().length && terrain.getTerrain()[i] != null){
                attaques[i] = String.valueOf(terrain.getTerrain()[i].getAttaque());
                vies[i] = terrain.getTerrain()[i].getVie() + "/" + terrain.getTerrain()[i].getVieMax();
                affinites[i] = String.valueOf(terrain.getTerrain()[i].getType());
                noms[i] = terrain.getTerrain()[i].getNom();
            } else {
                attaques[i] = " /";
                vies[i] = " /";
                affinites[i] = " /";
                noms[i] = " ";
            }
        }

        String result = String.format(
                "*--------------------*    *--------------------*    *--------------------*\n" +
                "| Attaque: %-10s|    | Attaque: %-10s|    | Attaque: %-10s|\n" +
                "| Vie: %-14s|    | Vie: %-14s|    | Vie: %-14s|\n" +
                "| Affinite: %-9s|    | Affinite: %-9s|    | Affinite: %-9s|\n" +
                "|   %-17s|    |   %-17s|    |   %-17s|\n" +
                "*--------------------*    *--------------------*    *--------------------*\n",
                attaques[0], attaques[1], attaques[2],
                vies[0], vies[1], vies[2],
                affinites[0], affinites[1], affinites[2],
                noms[0], noms[1], noms[2]
        );
        System.out.print(result);
    }


    public static void afficherTour(int numTour, String nom){
        String result = "********************************************************************************\n" +
                "                           Tour " + numTour + " de " + nom +
                "\n********************************************************************************\n";

        System.out.println(result);
    }

    public static void afficherMain(Main main){
        String result = "En main :\n";
        for(Pokemon poke : main.getMain()){
            result += "- " + poke.getNom() + ", " + poke.getType() + ", Vie: " + poke.getVieMax() + ", Attaque: " + poke.getAttaque() + "\n";
        }

        System.out.println(result);
    }

    public static void afficherPioche(Deck deck){
        String result = "pioche : " + deck.getNbCartesDeck() + " pokemons";
        System.out.println(result);
    }

    public static void afficherDefausse(Defausse defausse){
        String result = "defausse : " + defausse.getNbCartesDefausse() + " pokemons\n";
        System.out.println(result);
    }

    public static void afficherQuiPoser(Main main){
        String result = "Quel pokemon souhaitez-vous jouer ?\n";
        for(int i = 0; i < main.getMain().size(); i++){
            result += "- " + main.getMain().get(i).getNom() + " : " + i + "\n";
        }
        System.out.println(result);
    }

    public static void afficherSiAttaquer(Pokemon poke){
        System.out.println("Voulez-vous attaquer avec " + poke.getNom() + " ? (o/n) : ");
    }

    public static void afficherQuiAttaquer(Terrain terrain){
        String result = "Quel pokémon voulez-vous attaquer :\n";
        for(int i = 0; i < terrain.getTerrain().length; i++){
            if(terrain.getTerrain()[i] != null){
                result += terrain.getTerrain()[i].getNom() + " : " + i + "\n";
            }
        }
        System.out.println(result);
    }

    public static void afficherAttaqueBot(ArrayList<RecapDegat> tab){
        String result = "";
        for(RecapDegat recap : tab){
            result += recap.getNomPokeAtt() + " inflige " + recap.getDmgInflige() + " à " + recap.getNomPokeDef() + "\n";
        }
        System.out.println(result);
    }

    public static void afficherFinJeu(boolean gagne){
        if(gagne){
            System.out.println("********************************************************************************\n" +
                    "                   Félicitation vous gagnez la partie !" +
                    "\n********************************************************************************\n");
        }
        else{
            System.out.println("********************************************************************************\n" +
                    "                               Game Over vous avez perdu !" +
                    "\n********************************************************************************\n");
        }
    }

    public static void ligneDeDemarcation(){
        System.out.println("\n----------------------------------------------------------------------------------------------------\n");
    }

    public static void afficherActionPiocher(String nom, int nbCartes){
        System.out.println(nom + " pioche " + nbCartes + " pokémons dans son deck...\n");
    }
}