package creature.sort;

import org.junit.jupiter.api.Test;

import creature.Pokemon;
import creature.Type;
import deroulement.Partie;
import player.Joueur;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class PouvoirTest {
    
    @Test
    public void test_pouvoirEther()
    {
        String input = "0";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        Partie partie = new Partie();

        Pokemon pokeJoueur = Pokemon.createRandomPokemon();
        partie.getJoueur().getMonTerrain().placerPokemon(0, pokeJoueur);

        Pokemon pokeJoueur2 = Pokemon.createRandomPokemon();
        partie.getBot().getMonTerrain().placerPokemon(0, pokeJoueur2);

        Ether ether = new Ether();

        Pokemon pokeUser = partie.getJoueur().getMonTerrain().getTerrain()[0];
        assertEquals(pokeUser.getNom() + " est maintenant de type ether !\n", ether.utilise(partie.getJoueur(), partie.getBot()));
        assertEquals(Type.ETHER, pokeUser.getType());
    }

    @Test
    public void test_pouvoirPlomb()
    {
        String input = "0";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        Partie partie = new Partie();

        Pokemon pokeJoueur = Pokemon.createRandomPokemon();
        partie.getJoueur().getMonTerrain().placerPokemon(0, pokeJoueur);

        Pokemon pokeJoueur2 = Pokemon.createRandomPokemon();
        partie.getBot().getMonTerrain().placerPokemon(0, pokeJoueur2);

        Plomb plomb = new Plomb();

        Pokemon pokeCible = partie.getBot().getMonTerrain().getTerrain()[0];
        assertEquals(pokeCible.getNom() + " est maintenant de type plomb !\n", plomb.utilise(partie.getJoueur(), partie.getBot()));
        assertEquals(Type.PLOMB, pokeCible.getType());
    }

    @Test
    public void test_pouvoirFerveurGuerriere()
    {
        String input = "0";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        Partie partie = new Partie();

        Pokemon pokeJoueur = Pokemon.createRandomPokemon();
        partie.getJoueur().getMonTerrain().placerPokemon(0, pokeJoueur);

        Pokemon pokeJoueur2 = Pokemon.createRandomPokemon();
        partie.getBot().getMonTerrain().placerPokemon(0, pokeJoueur2);

        FerveurGuerriere ferveurGuerriere = new FerveurGuerriere();

        Pokemon pokeUser = partie.getJoueur().getMonTerrain().getTerrain()[0];
        int pokeAttaque = pokeUser.getAttaque();
        assertEquals(pokeUser.getNom() + " inflige maintenant 10 dégàts supplémentaires !\n", ferveurGuerriere.utilise(partie.getJoueur(), partie.getBot()));
        assertEquals(pokeAttaque + 10, pokeUser.getAttaque());
    }

    @Test
    public void test_pouvoirKamikaze()
    {
        String input = "0";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        Partie partie = new Partie();

        Pokemon pokeJoueur = Pokemon.createRandomPokemon();
        partie.getJoueur().getMonTerrain().placerPokemon(0, pokeJoueur);

        Pokemon pokeJoueur2 = Pokemon.createRandomPokemon();
        partie.getBot().getMonTerrain().placerPokemon(0, pokeJoueur2);

        Kamikaze kamikaze = new Kamikaze();

        Pokemon pokeCible = partie.getBot().getMonTerrain().getTerrain()[0];
        assertEquals(pokeCible.getNom() + " a été tué !\n", kamikaze.utilise(partie.getJoueur(), partie.getBot()));
        assertEquals(true, pokeCible.estMort());
    }

    @Test
    public void test_pouvoirPeur()
    {
        String input = "0";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        Partie partie = new Partie();

        Pokemon pokeJoueur = Pokemon.createRandomPokemon();
        partie.getJoueur().getMonTerrain().placerPokemon(0, pokeJoueur);

        Pokemon pokeJoueur2 = Pokemon.createRandomPokemon();
        partie.getBot().getMonTerrain().placerPokemon(0, pokeJoueur2);

        Peur peur = new Peur();

        Pokemon pokeCible = partie.getBot().getMonTerrain().getTerrain()[0];
        int pokeAttaque = pokeCible.getAttaque();
        assertEquals(pokeCible.getNom() + " inflige maintenant 10 dégàts de moins !\n", peur.utilise(partie.getJoueur(), partie.getBot()));
        assertEquals(pokeAttaque - 10, pokeCible.getAttaque());
    }

    @Test
    public void test_pouvoirResistance()
    {
        String input = "0";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        Partie partie = new Partie();

        Pokemon pokeJoueur = Pokemon.createRandomPokemon();
        partie.getJoueur().getMonTerrain().placerPokemon(0, pokeJoueur);

        Pokemon pokeJoueur2 = Pokemon.createRandomPokemon();
        partie.getBot().getMonTerrain().placerPokemon(0, pokeJoueur2);

        Resistance peur = new Resistance();

        Pokemon pokeUser = partie.getJoueur().getMonTerrain().getTerrain()[0];
        int pokeResistance = pokeUser.getResistance();
        assertEquals(pokeUser.getNom() + " subit maintenant 10 dégàts de moins !\n", peur.utilise(partie.getJoueur(), partie.getBot()));
        assertEquals(pokeResistance + 10, pokeUser.getResistance());
    }

    @Test
    public void test_pouvoirSoinTotal()
    {
        String input = "0";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        Partie partie = new Partie();

        Pokemon pokeJoueur = Pokemon.createRandomPokemon();
        partie.getJoueur().getMonTerrain().placerPokemon(0, pokeJoueur);

        Pokemon pokeJoueur2 = Pokemon.createRandomPokemon();
        partie.getBot().getMonTerrain().placerPokemon(0, pokeJoueur2);

        SoinTotal soinTotal = new SoinTotal();

        Pokemon pokeUser = partie.getJoueur().getMonTerrain().getTerrain()[0];
        int vie = pokeUser.getVieMax() - pokeUser.getVie();
        assertEquals(pokeUser.getNom() + " a été soigné de " + vie + " points de vie. Il est desormait full vie !\n", soinTotal.utilise(partie.getJoueur(), partie.getBot()));
        assertEquals(true, pokeUser.getVie() == pokeUser.getVieMax());
    }

    // @Test
    // public void test_pouvoirSoinZone()
    // {
    //     Partie partie = new Partie();
    //     Joueur joueur = new Joueur(0, partie);
    //     Joueur joueur2 = new Joueur(1, partie);

    //     Pokemon poke =  new Pokemon(100, 50, "Salamèche", Type.FEU, null, 0);
    //     joueur.getMonTerrain().placerPokemon(0, poke);
    //     joueur.getMonTerrain().placerPokemon(1, poke);
    //     joueur.getMonTerrain().placerPokemon(2, poke);

    //     String result = "";
    //     int[] tabVie = new int[3];
    //     for (int i = 0; i < joueur.getMonTerrain().getTerrain().length; i++) {
    //         joueur.getMonTerrain().getTerrain()[i].takeDmg(20);
    //         tabVie[i] = joueur.getMonTerrain().getTerrain()[i].getVie();
    //         result += joueur.getMonTerrain().getTerrain()[i].getNom() + " a été soigné de 10 points de vie !\n";
    //     }

    //     SoinZone soinZone = new SoinZone();

    //     assertEquals(result, soinZone.utilise(joueur, joueur2));

    //     for (int i = 0; i < joueur.getMonTerrain().getTerrain().length; i++) {
    //         assertEquals(tabVie[i] + 10, joueur.getMonTerrain().getTerrain()[i].getVie());
    //     }
    // }
}