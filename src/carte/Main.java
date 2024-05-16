package carte;

import java.util.ArrayList;

import creature.Pokemon;

public class Main {
    private ArrayList<Pokemon> m_main = new ArrayList<>();

    public Main(Pokemon[] cartes){
        if(cartes == null)
        {
            throw new NullPointerException("cartes doit être non null");
        }
        else if(cartes.length != 5)
        {
            throw new IllegalArgumentException("cartes doit être de taille 5");
        }
        for(Pokemon poke : cartes){
            m_main.add(poke);
        }
    }

    public ArrayList<Pokemon> getMain() {
        return new ArrayList<Pokemon>(m_main);
    }

    public int getNbCartesMain(){
        return m_main.size();
    }

    public Pokemon getLeftCard(){
        return m_main.get(0);
    }

    public void addCarte(Pokemon pokemon){
        if(pokemon == null)
        {
            throw new NullPointerException("pokemon doit être non null");
        }
        m_main.add(pokemon);
    }

    public Pokemon retirerCarte(Pokemon poke){
        if(poke == null)
        {
            throw new NullPointerException("poke doit être non null");
        }
        for(int i = 0; i < m_main.size(); i++){
            if(m_main.get(i).equals(poke)){
                return m_main.remove(i);
            }
        }
        return null;
    }

    public boolean estVide(){
        return m_main.isEmpty();
    }
}
