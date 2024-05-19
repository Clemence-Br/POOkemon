import creature.Pokemon;
import creature.Type;
import deroulement.Partie;
import deroulement.Terrain;
import visuel.Affichage;
import visuel.Affichage.*;
public class POOkemon
{
  public static void main(String args[])
  {
    System.out.println("Lancement du jeu ...");
    System.out.println("  ____   ____   ____  _  __  ____  ___  __  __   ____  _   _  _  _ \r\n" + //
            " |  _ \\ |  _ \\ / ___|| |/ / |  _ \\|_ _||  \\/  | / ___|| | | || || |\r\n" + //
            " | |_) || | | |\\___ \\| ' /  | |_) || | | |\\/| || |  _ | |_| || || |\r\n" + //
            " |  __/ | |_| | ___) | . \\  |  __/ | | | |  | || |_| ||  _  || || |\r\n" + //
            " |_|    |____/ |____/|_|\\_\\ |_|   |___||_|  |_| \\____||_| |_||_||_|\r\n" + //
            "                                                                   \r\n" + //
            "");
    Partie p = new Partie();
    p.partieGlobal();
  }
}
