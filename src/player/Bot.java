package player;

import carte.Deck;
import carte.Main;

public class Bot extends Joueur {

    public Bot(int numJoueur){
        super(numJoueur);
    }

    public void posePokemon(){  // pose dans l'ordre de sa main (carte de gauche)
        for(int i = 0; i < m_terrain.getTerrain().length; i++){
            if(m_terrain.caseLibre(i) == true){
                m_terrain.placerPokemon(i, m_main.retirerCarte(m_main.getLeftCard()));
            }
        }
    }

    /*public void attaque(Terrain adversaire){
        // Bon c'est dégueu mais une 1ère version de l'attaque d'un bot
        // Il faudrait alors faire un terrain bot et un terrain joueur

        /*ArrayList<Pokemon> filtre1 = new ArrayList<>();
        for(Pokemon pokeBot : m_terrain.getTerrain()){  // pour chacun de ses pokemon
            for(Pokemon pokeJoueur : adversaire.getTerrain()){  // parcours le terrain adverse
                if(Type.affinite(pokeBot,pokeJoueur) == 2){
                    filtre1.add(pokeJoueur);    // si fort contre un poke adverse, ajouter à une liste
                }
            }
            if(filtre1.size() == 1){
                pokeBot.attaque(filtre1.get(0)); // si 1seul pokemon faible contre selui du bot alors attaquer
            }
            else if(filtre1.isEmpty()){ // si aucun alors attaque aléatoire
                Pokemon cible = filtre1.get(new Random().nextInt(filtre1.size()));
                pokeBot.attaque(cible);
            }
            else{  // sinon compare la vie
                ArrayList<Pokemon> filtre2 = new ArrayList<>();
                filtre2.add(filtre1.remove(0));
                for(Pokemon ciblePossible : filtre1){
                    if(ciblePossible.getVie() == filtre2.get(0).getVie()){ // autant de vie
                        filtre2.add(ciblePossible);
                    }
                    else if(ciblePossible.getVie() < filtre2.get(0).getVie()) { // moins de vie
                        filtre2.clear();
                        filtre2.add(ciblePossible);
                    }
                }
                if(filtre2.size() == 1){    // si 1seul restant on l'attaque
                    pokeBot.attaque(filtre2.get(0));
                }
                else {  // sinon cible aléatoire
                    Pokemon cible  = filtre2.get(new Random().nextInt(filtre2.size()));
                    pokeBot.attaque(cible);
                }
            }
        }
    }*/
}
