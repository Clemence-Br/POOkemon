package carte;

import creature.Pokemon;

import java.util.ArrayList;

public class Defausse {
    private ArrayList<Pokemon> m_defausse;

    public Defausse(){
        m_defausse = new ArrayList<>();
    }

    public int getNbCartesDefausse(){
        return m_defausse.size();
    }

    public void ajoutCarte(Pokemon poke){
        if(poke == null)
        {
            throw new NullPointerException("poke doit être non null");
        }
        m_defausse.add(new Pokemon(poke));
    }
}
