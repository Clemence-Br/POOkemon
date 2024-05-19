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
    Partie p = new Partie();
    p.partieGlobal();
  }
}
