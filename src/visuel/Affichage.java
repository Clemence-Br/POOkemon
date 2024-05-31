package visuel;

import carte.Deck;
import carte.Defausse;
import carte.Main;
import creature.Pokemon;
import creature.Type;
import deroulement.Partie;
import deroulement.Terrain;

public class Affichage {
    /**
     * Affiche le terrain en utilisant les informations fournies par l'objet Terrain.
     * 
     * @param terrain Terrain contenant les informations sur le terrain.
     */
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

    /**
     * Méthode permetant de centrer un texte en ajoutant des espaces avant et après le texte.
     * 
     * @param mot Le texte à centrer.
     * @return Le texte centré avec des espaces ajoutés avant et après.
     */
    private static String centrerTexte(String mot){
        String espace = "";
        for(int i = 0; i < (19 - mot.length()) / 2; i++){
            espace += " ";
        }
        return espace;
    }

    /**
     * Affiche le tour spécifié avec le numéro et le nom donnés.
     * 
     * @param numTour Le numéro du tour.
     * @param nom (Bot ou Joueur).
     */
    public static void afficherTour(int numTour, String nom){
        String result = "********************************************************************************\n" +
                "                           Tour " + numTour + " de " + nom +
                "\n********************************************************************************\n";

        System.out.println(result);
    }

    /**
     * Affiche les informations des Pokémon présents dans la main.
     * 
     * @param main, main contenant les Pokémon à afficher.
     */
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

    /**
     * Affiche le nombre de cartes dans la pioche d'un deck.
     * 
     * @param dec, deck contenant la pioche.
     */
    public static void afficherPioche(Deck deck){
        String result = "pioche : " + deck.getNbCartesDeck() + " pokemons";
        System.out.println(result);
    }

    /**
     * Affiche le contenu de la défause.
     * 
     * @param defausse, défause contenant les cartes Pokémon.
     */
    public static void afficherDefausse(Defausse defausse){
        String result = "defausse : " + defausse.getNbCartesDefausse() + " pokemons\n";
        System.out.println(result);
    }

    /**
     * Affiche les options de sélection des Pokémon à jouer.
     * 
     * @param main, Main contenant la liste des Pokémon disponibles.
     */
    public static void afficherQuiPoser(Main main){
        String result = "Quel pokemon souhaitez-vous jouer ?\n";
        for(int i = 0; i < main.getMain().size(); i++){
            result += "- " + main.getMain().get(i).getNom() + " : " + i + "\n";
        }
        System.out.println(result);
    }

    /**
     * Affiche une demande à l'utilisateur s'il souhaite utiliser le pouvoir d'un Pokémon.
     * 
     * @param poke, Pokémon dont on souhaite utiliser le pouvoir
     */
    public static void afficherSiUtiliserPouvoir(Pokemon poke){
        System.out.println("Voulez-vous utiliser le pouvoir de " + poke.getNom() + " ? (o/n) : ");
    }

    /**
     * Affiche une demande à l'utilisateur s'il souhaite attaquer avec un Pokémon donné.
     * 
     * @param poke, Pokémon pour lequel la demande est affichée.
     */
    public static void afficherSiAttaquer(Pokemon poke){
        System.out.println("Voulez-vous attaquer avec " + poke.getNom() + " ? (o/n) : ");
    }

    /**
     * Affiche la liste des Pokémon présents sur le terrain et demande à l'utilisateur quel Pokémon il souhaite attaquer.
     * 
     * @param terrain, terrain contenant les Pokémon.
     */
    public static void afficherQuiAttaquer(Terrain terrain){
        String result = "Quel pokémon voulez-vous attaquer :\n";
        for(int i = 0; i < terrain.getTerrain().length; i++){
            if(terrain.getTerrain()[i] != null){
                result += terrain.getTerrain()[i].getNom() + " : " + i + "\n";
            }
        }
        System.out.println(result);
    }

    /**
     * Affiche le résultat d'une attaque pour le bot.
     * 
     * @param result le résultat de l'attaque à afficher
     */
    public static void afficherAttaqueBot(String result){
        System.out.println(result);
    }

    /**
     * Affiche un message de fin de jeu en fonction du résultat.
     * 
     * @param gagne un booléen indiquant si le joueur a gagné ou non
     */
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

    /**
     * Affiche une ligne de démarcation composée de tirets pour séparer visuellement le contenu.
     */
    public static void ligneDeDemarcation(){
        System.out.println("\n----------------------------------------------------------------------------------------------------\n");
    }

    /**
     * Affiche l'action de piocher des cartes.
     * 
     * @param nom le nom du joueur qui pioche les cartes
     * @param nbCartes le nombre de cartes piochées
     */
    public static void afficherActionPiocher(String nom, int nbCartes){
        System.out.println(nom + " pioche " + nbCartes + " pokémons dans son deck...\n");
    }

    /**
     * Recharge l'affichage du terrain avec les informations de la partie donnée.
     * Affiche le tour actuel et le nom du joueur actuel.
     * Affiche la pioche, la défausse et le terrain du bot.
     * Affiche une ligne de démarcation.
     * Affiche le terrain, la pioche, la défausse et la main du joueur.
     *
     * @param partie, lapartie contenant les informations à afficher.
     */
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