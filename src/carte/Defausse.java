package carte;

import creature.Pokemon;

import java.util.ArrayList;

public class Defausse {
    private ArrayList<Pokemon> m_defausse;

    public Defausse(){
        m_defausse = new ArrayList<>();
    }

    public void ajoutCarte(Pokemon poke){
        m_defausse.add(poke);
    }
}
