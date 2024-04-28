# Rapport Semaine 1

## Choix de conception

Division en 5 packages:

### Package "creature"

- Une classe Pokemon contenant la création aléatoire d'un pokemon faite à l'aide d'une factory méthode car elle nécessite des instanciations aléatoires des instances de classe. Nous avons fait le choix de faire cette création aléatoire dans une méthode et pas dans le constructeur, afin de permettre la création de Pokemon de façon classique dans un but d’adaptation au potentiel évolution du projet. Il y a également des getters ainsi que des méthodes classiques d'attaque, prise de dégât ou pour savoir si le pokemon est mort.

- Une énumération Type qui permet la gestion des 4 types à l'aide d'une méthode affinite qui compare l'élément du pokemon attaquant / défenseur et ainsi permet de savoir les bonus ou malus d’attaque qui en résulte.

### Package "carte"

- Une classe Deck stockant la liste de pokemon du deck de chaque joueur dans laquelle on peut piocher et savoir si le deck est vide.

- Une classe Main qui représente les pokémons jouables par les participants grâce à une liste qui ne dépassera jamais 5 pokémons. Cette classe peut permettre de connaître la taille de la main, les pokémons qu'elle contient, ajouter des cartes à sa main, retirer des cartes de la main et savoir si celle-ci est vide.

- Une classe Defausse qui contient une liste représentant les pokémons défaussés et une méthode d'ajout de pokémon dans la défausse.

### Package "player"

- Une classe Joueur qui permet de gérer une main et un deck en utilisant les méthodes de ses classes respectives. Joueur peut piocher dans son deck pour avoir 5 pokémons dans sa main, poser des pokémons sur son terrain, ordonner une attaque d'une de ses créatures sur un pokémon adverse et savoir si il a perdu la partie c'est-à-dire si il n'a plus de pokémons ni dans son deck ni dans sa main.

- Une classe Bot enfant de Joueur qui représente l'IA contre qui le joueur se bat; cette classe contient donc les mêmes méthodes et attributs que joueur mais il possède une façon prédéfinie de poser des pokémons et d'attaquer (on redéfini ces 2 méthodes). L’utilisation d’héritage dans ce cas nous paraissait un choix logique car le joueur représenté par un bot possède les mêmes actions que le “vrai” joueur donc cela nous permet de réutiliser son code tout en re-définissant sa façon de piocher et d’attaquer qui suivent un paterne précis.

### Package "deroulement"

- Une classe Partie gérant le cours du jeu comme le tirage au sort du 1er joueur et le déroulement d'un tour.

- Une classe Terrain représentant à l’aide d’un tableau de Pokemon de 3 cases les pokémons sur l’air de jeu du joueur. Il est tout comme Deck, Main et Defausse géré par le Joueur qui le possède.

### Package "visuel"

- Enfin visuel dans lequel nous pensons mettre en place une classe Affichage qui s’occupera de la visualisation du jeu dans le terminal.

## Fonctionnalités déjà implémentées

La classe Pokemon, l’énumération Type, les classes Deck et Main sont déjà implémentées. Les classes Joueur et Bot sont en développement. Nous pouvons donc pour le moment créer des pokémons (ainsi que des jeux de cartes) et les faire s’attaquer entre eux (avec les bonus/malus d'affinité) mais ils n’ont pas encore de lien avec un joueur.

Nous avons aussi rédigé des tests sur l’ensemble des classes développées cette semaine. Ces tests (au nombre de 61) nous ont permis de tester l'ensemble de nos classes et de repérer les potentielles erreurs. De plus, ces tests nous permettent de vérifier à chaque modification du code qu'aucun comportement n'a été affecté.

## Difficultés rencontrées

Nous n’avons pas spécialement rencontré de difficultés notables lors de cette première semaine de projet.

## Ce que nous prévoyons de faire pour le prochain rendu

Pour le prochain rendu nous commencerons par développer la classe Défausse puis Terrain. Une fois cela fait, nous pourrons développer Joueur et Bot. Finalement, si nous en avons le temps, nous commencerons à réfléchir à l’affichage en terminal de notre jeu.