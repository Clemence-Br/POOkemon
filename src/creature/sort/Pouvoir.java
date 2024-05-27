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

    /**
     * Renvoie le nom du pouvoir.
     *
     * @return Le nom du pouvoir.
     */
    public String getNom() {
        return m_nom;
    }

    /**
     * Renvoie la description du pouvoir.
     *
     * @return la description du pouvoir
     */
    public String getDescription() {
        return m_description;
    }

    /**
     * Renvoie si le pouvoir est unique.
     *
     * @return true si le pouvoir est unique, sinon false.
     */
    public boolean getUnique() {
        return m_unique;
    }

    /**
     * Utilise le pouvoir du Pokemon sur le joueur spécifié et le joueur adversaire en mode joueur.
     *
     * @param joueur: joueur sur lequel le pouvoir est utilisé.
     * @param joueurAdversaire: joueur adversaire sur lequel le pouvoir est utilisé.
     * @return Une chaîne de caractères représentant le résultat de l'utilisation du pouvoir.
     */
    public abstract String utiliseJoueur(Joueur joueur, Joueur joueurAdversaire);

    /**
     * Utilise le pouvoir du Pokemon sur le joueur spécifié et le joueur adversaire en mode bot.
     *
     * @param joueur: joueur sur lequel le pouvoir est utilisé.
     * @param joueurAdversaire: joueur adversaire sur lequel le pouvoir est utilisé.
     * @return Une chaîne de caractères représentant le résultat de l'utilisation du pouvoir.
     */
    public abstract String utiliseBot(Joueur joueur, Joueur joueurAdversaire);
}
