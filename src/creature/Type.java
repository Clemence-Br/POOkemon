package creature;

public enum Type {
    TERRE,
    EAU,
    FEU,
    AIR,
    ETHER,
    PLOMB;

    /**
     * Calcule l'affinité entre deux types de créatures.
     * 
     * @param attType: type d'attaque
     * @param defType: type de défense
     * @return l'affinité entre les deux types de créatures:
     *         - 2 si le type d'attaque est super efficace contre le type de défense
     *         - 1 si le type d'attaque est normal contre le type de défense
     *         - 0 si le type d'attaque est peu efficace contre le type de défense
     *         - -1 si les types de créatures sont invalides
     * @throws NullPointerException si attType ou defType est null
     */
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
