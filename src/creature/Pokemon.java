package creature;

import java.util.Random;
public class Pokemon {
    private int m_vie;
    private int m_attaque;
    private String m_nom;
    Type m_type;
    private static String[] m_nomPossible = {"Flamouss", "Voltiflame", "Aquavolt", "Feuillume", "Glaciala",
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

    private Pokemon(int vie, int attaque, String nom, Type type){
        m_vie = vie;
        m_attaque = attaque;
        m_nom = nom;
        m_type = type;
    }

    public static Pokemon createRandomPokemon(){
        Random r = new Random();
        int vie = 100 + r.nextInt(101);
        while(vie % 10 != 0){
            vie = 100 + r.nextInt(101);
        }

        int attaque = 100 + r.nextInt(101);
        while(attaque % 10 != 0){
            attaque = 10 + r.nextInt(41);
        }

        int nbAleatoire = r.nextInt(101);
        String nom = m_nomPossible[nbAleatoire];

        Type type = Type.values()[new Random().nextInt(Type.values().length)];

        Pokemon pokemon = new Pokemon(vie,attaque,nom,type);
        return pokemon;
    }

    public int getVie() {
        return m_vie;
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

    public boolean takeDmg(int dmg){
        if(dmg >= 0){
            if(m_vie - dmg < 0){
                m_vie = 0;
            }
            else{
                m_vie -= dmg;
            }
            return true;
        }
        return false;
    }

    public void attaque(Pokemon other){
        if(Type.affinite(this,other) == 0){      // 0 = resistance
            other.takeDmg(m_attaque - 10);
        }
        else if(Type.affinite(this,other) == 1){ // 1 = neutre
            other.takeDmg(m_attaque);
        }
        else{                               // 2 = faiblesse
            other.takeDmg(m_attaque + 10);
        }
    }

    public boolean estMort(){
        return m_vie == 0 ? true : false;
    }
}
