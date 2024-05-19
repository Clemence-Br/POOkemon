package player;

public class RecapDegat {
    private String m_nomPokeAtt;
    private String m_nomPokeDef;
    private int m_dmgInflige;

    RecapDegat(String pokeAtt, String pokeDef, int dmg) {
        m_nomPokeAtt = pokeAtt;
        m_nomPokeDef = pokeDef;
        m_dmgInflige = dmg;
    }

    public String getNomPokeAtt() {
        return m_nomPokeAtt;
    }

    public String getNomPokeDef() {
        return m_nomPokeDef;
    }

    public int getDmgInflige() {
        return m_dmgInflige;
    }
}
