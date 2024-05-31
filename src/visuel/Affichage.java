package visuel;

import carte.Deck;
import carte.Defausse;
import carte.Main;
import creature.Pokemon;
import creature.Type;
import deroulement.Partie;
import deroulement.Terrain;

public class Affichage {
    public static void afficherTerrain(Terrain terrain) {
        String[] attaques = new String[3];
        String[] vies = new String[3];
        String[] affinites = new String[3];
        String[] noms = new String[3];
        String[] resistance = new String[3];
        String[] pouvoirs = new String[3];
        String[] barre = new String[3];
        String[] cote = new String[3];

        for (int i = 0; i < 3; i++) {
            if (terrain.getTerrain()[i] != null){
                attaques[i] = "Attaque: " + terrain.getTerrain()[i].getAttaque();
                vies[i] = "Vie: " + terrain.getTerrain()[i].getVie() + "/" + terrain.getTerrain()[i].getVieMax();
                affinites[i] = "Affinite: " + terrain.getTerrain()[i].getType();
                switch(terrain.getTerrain()[i].getType()){
                    case FEU:
                      affinites[i] += " \uD83D\uDD25";
                      break;
                    case EAU:
                        affinites[i] += " \uD83D\uDCA7";
                        break;
                    case AIR:
                        affinites[i] += " \uD83D\uDCA8";
                        break;
                    case TERRE:
                        affinites[i] += " \uD83C\uDF31";
                        break;
                    case PLOMB:
                        affinites[i] += " \uD83D\uDD28";
                        break;
                    case ETHER:
                        affinites[i] += " \uD83C\uDF00";
                        break;
                }
                noms[i] = terrain.getTerrain()[i].getNom();
                barre[i] = "*---------------------*";
                cote[i] = "|";

                if(terrain.getTerrain()[i].getResistance() == 0){
                    resistance[i] = "";
                }
                else{
                    resistance[i] = "Resistance: " + terrain.getTerrain()[i].getResistance();
                }

                if(terrain.getTerrain()[i].getPouvoir() == null){
                    pouvoirs[i] = "";
                }
                else{
                    pouvoirs[i] = terrain.getTerrain()[i].getPouvoir().getNom();
                }
            }
            else{
                attaques[i] = "                    ";
                vies[i] = "                    ";
                affinites[i] = "                    ";
                noms[i] = "                    ";
                resistance[i] = "                    ";
                pouvoirs[i] = "                    ";
                barre[i] = "                        ";
                cote[i] = " ";
            }
        }

        String result = String.format(
                "%s    %s    %s\n" +
                "%s %-19s %s    %s %-19s %s    %s %-19s %s\n" +
                "%s %-19s %s    %s %-19s %s    %s %-19s %s\n" +
                "%s %-19s %s    %s %-19s %s    %s %-19s %s\n" +
                "%s %-19s %s    %s %-19s %s    %s %-19s %s\n" +
                "%s %-19s %s    %s %-19s %s    %s %-19s %s\n" +
                "%s %-19s %s    %s %-19s %s    %s %-19s %s\n" +
                "%s    %s    %s\n",
                barre[0], barre[1], barre[2],
                cote[0],attaques[0], cote[0], cote[1],  attaques[1], cote[1], cote[2], attaques[2], cote[2],
                cote[0],vies[0], cote[0], cote[1],  vies[1], cote[1], cote[2], vies[2], cote[2],
                cote[0],affinites[0], cote[0], cote[1],  affinites[1], cote[1], cote[2], affinites[2], cote[2],
                cote[0],centrerTexte(noms[0]) + noms[0] + centrerTexte(noms[0]), cote[0], cote[1],centrerTexte(noms[1]) + noms[1] + centrerTexte(noms[1]), cote[1], cote[2],centrerTexte(noms[2]) + noms[2] + centrerTexte(noms[2]), cote[2],
                cote[0],resistance[0], cote[0], cote[1],  resistance[1], cote[1], cote[2], resistance[2], cote[2],
                cote[0],centrerTexte(pouvoirs[0]) + pouvoirs[0] + centrerTexte(pouvoirs[0]), cote[0], cote[1],centrerTexte(pouvoirs[1]) + pouvoirs[1] + centrerTexte(pouvoirs[1]), cote[1], cote[2],centrerTexte(pouvoirs[2]) + pouvoirs[2] + centrerTexte(pouvoirs[2]), cote[2],
                barre[0], barre[1], barre[2]
        );
        System.out.print(result);
    }

    private static String centrerTexte(String mot){
        String espace = "";
        for(int i = 0; i < (19 - mot.length()) / 2; i++){
            espace += " ";
        }
        return espace;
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
            result += "- " + poke.getNom() + ", " + poke.getType() + ", Vie: " + poke.getVieMax() + ", Attaque: " + poke.getAttaque();
            if(poke.getResistance() != 0){
                result += ", Resistance: " + poke.getResistance();
            }
            else if(poke.getPouvoir() != null){
                result += ", Pouvoir: " + poke.getPouvoir().getNom();
                result += " >>> (" + poke.getPouvoir().getDescription() + ")";
            }
            result += "\n";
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

    public static void afficherSiUtiliserPouvoir(Pokemon poke){
        System.out.println("Voulez-vous utiliser le pouvoir de " + poke.getNom() + " ? (o/n) : ");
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

    public static void afficherAttaqueBot(String result){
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

    public static void reloadTerrain(Partie partie){
        Affichage.afficherTour(partie.getTour(), partie.getJoueurAct().getNom());
        Affichage.afficherPioche(partie.getBot().getMonDeck());
        Affichage.afficherDefausse(partie.getBot().getMaDefausse());
        Affichage.afficherTerrain(partie.getBot().getMonTerrain());

        Affichage.ligneDeDemarcation();

        Affichage.afficherTerrain(partie.getJoueur().getMonTerrain());
        Affichage.afficherPioche(partie.getJoueur().getMonDeck());
        Affichage.afficherDefausse(partie.getJoueur().getMaDefausse());
        Affichage.afficherMain(partie.getJoueur().getMaMain());
    }
}