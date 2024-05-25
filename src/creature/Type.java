package creature;

public enum Type {
    TERRE,
    EAU,
    FEU,
    AIR,
    ETHER,
    PLOMB;

    // Renvoie 0, 1 ou 2 en fonction de la faiblesse ou de la resistance de defPoke :
    // - 0 : Resistance
    // - 1 : Neutre
    // - 2 : Faiblesse
    public static int affinite(Type attType, Type defType)
    {
        if(attType == null || defType == null)
        {
            throw new NullPointerException("attType et defType doivent être non null");
        }
        switch (attType) {
            case TERRE:
                if(defType == EAU) return 2;
                else if(defType == AIR) return 0;
                else return 1;
            case EAU:
                if(defType == FEU) return 2;
                else if(defType == Type.TERRE) return 0;
                else return 1;
            case FEU:
                if(defType == AIR) return 2;
                else if(defType == EAU) return 0;
                else return 1;
            case AIR:
                if(defType == TERRE) return 2;
                else if(defType == FEU) return 0;
                else return 1;
            case ETHER:
                return 2;
            case PLOMB:
                return 0;
            default:
                return -1; // Cas impossible
        }
    }
}
