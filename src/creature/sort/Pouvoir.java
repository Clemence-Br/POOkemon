package creature.sort;

import player.Joueur;

public abstract class Pouvoir {
    private String m_nom;
    private String m_description;
    private boolean m_unique;

    public Pouvoir(String nom, String description, boolean unique) {
        m_nom = nom;
        m_description = description;
        m_unique = unique;
    }

    public String getNom() {
        return m_nom;
    }

    public String getDescription() {
        return m_description;
    }

    public boolean getUnique() {
        return m_unique;
    }

    public abstract String utiliseJoueur(Joueur joueur, Joueur joueurAdversaire);
    public abstract String utiliseBot(Joueur joueur, Joueur joueurAdversaire);
}
