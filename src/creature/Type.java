package creature;

public enum Type {
    TERRE,
    EAU,
    FEU,
    AIR;

    // Renvoie 0, 1 ou 2 en fonction de la faiblesse ou de la resistance de defPoke :
    // - 0 : Resistance
    // - 1 : Neutre
    // - 2 : Faiblesse
    public static int affinite(Pokemon attPoke, Pokemon defPoke)
    {
        switch (attPoke.m_type) {
            case TERRE:
                if(defPoke.m_type == EAU) return 2;
                else if(defPoke.m_type == AIR) return 0;
                else return 1;
            case EAU:
                if(defPoke.m_type == FEU) return 2;
                else if(defPoke.m_type == Type.TERRE) return 0;
                else return 1;
            case FEU:
                if(defPoke.m_type == AIR) return 2;
                else if(defPoke.m_type == EAU) return 0;
                else return 1;
            case AIR:
                if(defPoke.m_type == TERRE) return 2;
                else if(defPoke.m_type == FEU) return 0;
                else return 1;
            default:
                return -1; // Cas impossible
        }
    }
}
