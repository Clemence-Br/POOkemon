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

    public int getNbCartesMain(){
        return m_main.size();
    }
}
