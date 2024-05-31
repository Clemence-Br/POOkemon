package creature;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import creature.sort.*;
import player.Joueur;
public class Pokemon {
    private int m_vie;
    private int m_vieMax;
    private int m_attaque;
    private String m_nom;
    private Type m_type;
    private int m_resistance;
    private Pouvoir m_pouvoir;

    // Public a des fin de test uniquement | DOIT ETRE MIS PRIVE EN VERSION PRODUCTION
    public static ArrayList<String> m_nomPossible = new ArrayList<>(Arrays.asList("Flamouss", "Voltiflame", "Aquavolt", "Feuillume", "Glaciala",
            "Terralame", "Pyrosang", "Elecfang", "Rochebrise", "Plantesprit",
            "Pyromagma", "Hydrosaure", "Végéclair", "Psykron", "Rocamax",
            "Nuagel", "Fulguris", "Florarcanin", "Géodraco", "Phytocroc",
            "Brasecume", "Voltivap", "Aqualame", "Feuillaglace", "Glacefeu",
            "Pyronde", "Elecrazor", "Rocasaut", "Plantevif", "Pyroplante",
            "Hydrobrûle", "Voltigrêle", "Rochedure", "Plantebrûl", "Électroroche",
            "Glacifoudre", "Pyrosarde", "Terredragon", "Hydroflamme", "Aquaterra",
            "Feuilliquide", "Glacevolcan", "Pyrotempête", "Électroglace", "Planteéclair",
            "Hydrorage", "Rocachaleur", "Voltiplante", "Aquarequin", "Feuillacier",
            "Glaceorage", "Pyrométéore", "Électroterre", "Planteincendie", "Hydrolave",
            "Rocatempête", "Voltiflamme", "Aqualaser", "Feuilluminé", "Glaceinferno",
            "Pyrofoudre", "Électrorafale", "Planteflamme", "Hydrosismique", "Rocafusion",
            "Voltisécousse", "Aquaforce", "Feuillazur", "Glaceélectrique", "Pyropercutant",
            "Électroincendie", "Planteséisme", "Hydronova", "Rocacanon", "Voltifusion",
            "Aquadynamique", "Feuilloglace", "Glaceaquatique", "Pyrosismique", "Électrovortex",
            "Plantevague", "Hydrocristal", "Rocaplus", "Voltiglace", "Aquamétéore",
            "Feuillomagnétique", "Glacechoc", "Pyrosubsonique", "Électromagma", "Planteaile",
            "Hydrofurie", "Rocarafale", "Voltistalactite", "Aqualumière", "Feuillorage"));

    private static ArrayList<Pouvoir> powerList = new ArrayList<>(Arrays.asList(new Ether(), new FerveurGuerriere(), new Kamikaze(), new Peur(), new Plomb(), new Resistance(), new SoinTotal(), new SoinTotal(), new SoinZone()));


    /**
     * Constructeur de la classe Pokemon.
     * 
     * @param vie: valeur de vie du Pokemon
     * @param attaque: valeur d'attaque du Pokemon
     * @param nom: nom du Pokemon
     * @param type: type du Pokemon
     * @param pouvoir: pouvoir du Pokemon
     * @param resistance: résistance du Pokemon
     */
    public Pokemon(int vie, int attaque, String nom, Type type, Pouvoir pouvoir, int resistance){ // Public a des fin de test uniquement | DOIT ETRE MIS PRIVE EN VERSION PRODUCTION
        m_vie = vie;
        m_vieMax = vie;
        m_attaque = attaque;
        m_nom = nom;
        m_type = type;
        m_pouvoir = pouvoir;
        m_resistance = resistance;
    }


    /**
     * Constructeur de copie pour la classe Pokemon.
     * 
     * @param otherPok: le Pokemon à copier.
     */
    public Pokemon(Pokemon otherPok)
    {
        m_vie = otherPok.m_vie;
        m_vieMax = otherPok.m_vieMax;
        m_attaque = otherPok.m_attaque;
        m_nom = otherPok.m_nom;
        m_type = otherPok.m_type;
        m_pouvoir = otherPok.m_pouvoir;
        m_resistance = otherPok.m_resistance;
    }

    /**
     * Crée un Pokémon aléatoire.
     * 
     * @return Pokemon avec des attributs générés aléatoirement.
     */
    public static Pokemon createRandomPokemon(){
        Random r = new Random();
        int vie = 0;
        do {
            vie = 100 + r.nextInt(101);
        }
        while(vie % 10 != 0);

        int attaque = 0;
        do {
            attaque = 10 + r.nextInt(31);
        }
        while(attaque % 10 != 0);

        String nom = m_nomPossible.remove(r.nextInt(m_nomPossible.size()));

        Type type = Type.values()[new Random().nextInt(4)];

        Pouvoir pouvoir = null;
        if(new Random().nextInt(5) == 1 && !powerList.isEmpty()) {
            int nb = new Random().nextInt(powerList.size());
            pouvoir = powerList.remove(nb);
        }

        int resistance = 0;

        return new Pokemon(vie,attaque,nom,type, pouvoir, resistance);
    }

    /**
     * Renvoie la valeur de vie du Pokémon.
     *
     * @return valeur de vie du Pokémon.
     */
    public int getVie() {
        return m_vie;
    }

    /**
     * Renvoie la valeur maximale de points de vie du Pokémon.
     *
     * @return valeur maximale de points de vie du Pokémon.
     */
    public int getVieMax(){
        return m_vieMax;
    }

    /**
     * Renvoie la valeur de l'attaque du Pokémon.
     *
     * @return valeur de l'attaque du Pokémon.
     */
    public int getAttaque() {
        return m_attaque;
    }

    /**
     * Renvoie le nom du Pokémon.
     *
     * @return nom du Pokémon.
     */
    public String getNom() {
        return m_nom;
    }

    /**
     * Renvoie le type du Pokémon.
     *
     * @return type du Pokémon.
     */
    public Type getType() {
        return m_type;
    }

    /**
     * Renvoie la résistance du Pokémon.
     *
     * @return résistance du Pokémon.
     */
    public int getResistance(){return m_resistance;}

    /**
     * Renvoie le pouvoir du Pokémon.
     *
     * @return pouvoir du Pokémon.
     */
    public Pouvoir getPouvoir(){return m_pouvoir;}

    /**
     * Modifie la valeur de vie du Pokémon.
     * 
     * @param vie: nouvelle valeur de vie du Pokémon.
     */
    public void setVie(int vie) {
        m_vie = vie;
    }

    /**
     * Modifie la valeur de l'attaque du Pokémon.
     * 
     * @param ajout: valeur à ajouter à l'attaque du Pokémon
     */
    public void setAttaque(int ajout){
        m_attaque += ajout;
    }

    /**
     * Définit le type du Pokémon.
     * 
     * @param type: type du Pokémon.
     */
    public void setType(Type type){
        m_type = type;
    }

    /**
     * Modifie la résistance du Pokémon en ajoutant la valeur spécifiée.
     * 
     * @param ajout: valeur à ajouter à la résistance du Pokémon
     */
    public void setResistance(int ajout){
        m_resistance += ajout;
    }

    /**
     * Utilise le pouvoir du Pokémon.
     * 
     * @param joueur: joueur qui utilise le pouvoir du Pokémon.
     * @param joueurAdversaire: joueur adverse.
     * @param isBot: indique si le joueur est un bot ou non.
     * @return chaîne de caractères représentant le résultat de l'utilisation du pouvoir.
     */
    public String utilisePouvoir(Joueur joueur, Joueur joueurAdversaire, boolean isBot) {
        String result = "";

        if (isBot) {
            result += m_pouvoir.utiliseBot(joueur, joueurAdversaire) + "\n";
        } else {
            result += m_pouvoir.utiliseJoueur(joueur, joueurAdversaire) + "\n";
        }

        if(m_pouvoir.getNom() == "Kamikaze") {
            this.setVie(0);
            result += this.getNom() + " c'est suicidé\n";
            joueur.getMonTerrain().retirerPokemon(this, joueur.getMaDefausse());
        }

        if(m_pouvoir.getUnique()) {
            m_pouvoir = null;
        }

        return result;
    }

    /**
     * Réduit les points de vie du Pokémon en fonction des dégâts infligés.
     * 
     * @param dmg: dégâts infligés au Pokémon
     * @return true si les dégâts ont été appliqués avec succès, false sinon
     */
    public boolean takeDmg(int dmg){
        if(dmg >= 0){
            if(m_vie - dmg + m_resistance < 0){
                m_vie = 0;
            }
            else{
                m_vie = m_vie - dmg + m_resistance;
            }
            return true;
        }
        return false;
    }

    /**
     * Permet de soigner le Pokémon en ajoutant une quantité de points de vie spécifiée.
     * 
     * @param vi: quantité de points de vie à ajouter
     * @return true si les points de vie ont été modifiés, false sinon
     */
    public boolean soin(int vie) {
        if(vie >= 0) {
            if(m_vie + vie > m_vieMax) {
                m_vie = m_vieMax;
            }
            else {
                m_vie += vie;
            }
            return true;
        }
        return false;
    }

    /**
     * Effectue une attaque sur un autre Pokémon.
     * 
     * @param othe: Pokémon sur lequel l'attaque est effectuée
     * @return les dégâts infligés par l'attaque
     * @throws NullPointerException si le Pokémon cible est null
     */
    public int attaque(Pokemon other){
        if(other == null)
        {
            throw new NullPointerException("other doit être non null");
        }
        int dmg = 0;
        // 0 = resistance
        if(Type.affinite(m_type,other.m_type) == 0){
            dmg = m_attaque - 10;
        }

        // 1 = neutre
        else if(Type.affinite(m_type,other.m_type) == 1){
            dmg = m_attaque;
        }
        // 2 = faiblesse
        else if(Type.affinite(m_type,other.m_type) == 2){
            dmg = m_attaque + 10;
        }
        other.takeDmg(dmg);
        return dmg;
    }

    /**
     * Vérifie si le Pokémon est mort.
     * 
     * @return true si le Pokémon est mort, sinon false.
     */
    public boolean estMort(){
        return m_vie == 0 ? true : false;
    }

    /**
     * Retourne la valeur minimale de la vie parmi les Pokémon donnés.
     *
     * @param pokemons: liste des Pokémon.
     * @return La valeur minimale de la vie parmi les Pokémon.
     * @throws IllegalArgumentException si la liste de Pokémon est vide ou nulle.
     */
    public static int getMinVie(ArrayList<Pokemon> pokemons) {
        if (pokemons == null || pokemons.isEmpty()) {
            throw new IllegalArgumentException("La liste de pokemon ne pas être vide ou null");
        }

        int minHealth;
        if(pokemons.get(0) != null){
            minHealth = pokemons.get(0).m_vie;
        }
        else if (pokemons.get(0) == null && pokemons.get(1) != null) {
            minHealth = pokemons.get(1).m_vie;
        }
        else{
            minHealth = pokemons.get(2).m_vie;
        }

        for (Pokemon pokemon : pokemons) {
            if (pokemon != null && pokemon.m_vie < minHealth) {
                minHealth = pokemon.m_vie;
            }
        }

        return minHealth;
    }

    /**
     * Vérifie si l'objet spécifié est égal à ce Pokémon.
     * 
     * @param other: objet à comparer avec ce Pokémon
     * @return true si l'objet spécifié est égal à ce Pokémon, false sinon
     */
    @Override
    public boolean equals(Object other) {
        if(other == null || other.getClass() != getClass())
        {
            return false;
        }
        else
        {
            Pokemon conversion = (Pokemon) other;
            return (m_vie == conversion.m_vie) && (m_attaque == conversion.m_attaque) && (m_nom.equals(conversion.m_nom)) && (m_type.equals(conversion.m_type));
        }
    }
}
