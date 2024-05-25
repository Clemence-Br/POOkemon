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
    public static String[] m_nomPossible = {"Flamouss", "Voltiflame", "Aquavolt", "Feuillume", "Glaciala",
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
            "Hydrofurie", "Rocarafale", "Voltistalactite", "Aqualumière", "Feuillorage"};

    private static ArrayList<Pouvoir> powerList = new ArrayList<>(Arrays.asList(new Ether(), new FerveurGuerriere(), new Kamikaze(), new Peur(), new Plomb(), new Resistance(), new SoinTotal(), new SoinTotal(), new SoinZone()));

    public Pokemon(int vie, int attaque, String nom, Type type, Pouvoir pouvoir, int resistance){ // Public a des fin de test uniquement | DOIT ETRE MIS PRIVE EN VERSION PRODUCTION
        m_vie = vie;
        m_vieMax = vie;
        m_attaque = attaque;
        m_nom = nom;
        m_type = type;
        m_pouvoir = pouvoir;
        m_resistance = resistance;
    }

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

        String nom = m_nomPossible[r.nextInt(m_nomPossible.length)];

        Type type = Type.values()[new Random().nextInt(4)];

        Pouvoir pouvoir = null;
        if(new Random().nextInt(2) == 1 && !powerList.isEmpty()) {
            int nb = new Random().nextInt(powerList.size());
            pouvoir = powerList.remove(nb);
        }

        int resistance = 0;

        return new Pokemon(vie,attaque,nom,type, pouvoir, resistance);
    }

    public int getVie() {
        return m_vie;
    }

    public int getVieMax(){
        return m_vieMax;
    }

    public int getAttaque() {
        return m_attaque;
    }

    public String getNom() {
        return m_nom;
    }

    public Type getType() {
        return m_type;
    }

    public int getResistance(){return m_resistance;}

    public Pouvoir getPouvoir(){return m_pouvoir;}

    public void setVie(int vie) {
        m_vie = vie;
    }

    public void setAttaque(int ajout){
        m_attaque += ajout;
    }

    public void setType(Type type){
        m_type = type;
    }

    public void setResistance(int ajout){
        m_resistance += ajout;
    }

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
        other.takeDmg(dmg - other.getResistance());
        return dmg;
    }

    public boolean estMort(){
        return m_vie == 0 ? true : false;
    }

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
