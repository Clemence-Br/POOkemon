package carte;

import java.util.ArrayList;

import creature.Pokemon;

public class Main {
    private ArrayList<Pokemon> m_main;

    public Main(Pokemon[] cartes){
        for(Pokemon poke : cartes){
            m_main.add(poke);
        }
    }

    public ArrayList<Pokemon> getMain() {
        return m_main;
    }

    public int getNbCartesMain(){
        return m_main.size();
    }

    public void addCarte(Pokemon pokemon){
        m_main.add(pokemon);
    }

    public Pokemon retirerCarte(Pokemon poke){
        for(int i = 0; i < m_main.size(); i++){
            if(m_main.get(i) == poke){
                return m_main.remove(i);
            }
        }
        return null;
    }

    public boolean estVide(){
        return m_main.isEmpty();
    }
}
