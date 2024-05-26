# Rapport Semaine 3

## Choix de conception

Nous avons décidé de retirer la classe qui stockait les attaques du bot que nous avions conçue pour permettre leur affichage car elle n’avait pas vraiment d'intérêt. A la place nous utilisons directement dans la méthode d’attaque du bot une variable de type String qui se met à jour au fur et à mesure que les pokémons attaques et est renvoyée lorsque la méthode est appelée.

Pour ce qui est de l’implémentation des pouvoirs, nous avons choisi de faire une classe abstraite possédant un nom, une description et un booléen définissant si le pouvoir en question est unique ou non (c’est-à-dire s'il s’utilise une seule fois ou plus), avec une méthode d’utilisation pour le joueur et une autre pour le bot qui possèdent en paramètre les 2 joueurs de la partie.
Nous avons alors créé une classe fille qui hérite de la classe abstraite pour chaque pouvoir que nous souhaitons implémenter et celles-ci définissent alors les méthodes d’utilisation comme souhaité.
Nous avons choisi d’implémenter les pouvoirs sous cette forme car nous trouvons celà plus propice à des ajouts de pouvoirs; nous n’aurions qu’à ajouter une nouvelle classe fille à la classe Pouvoir. De plus, hormis l’utilisation qui est différente pour chacun, les pouvoirs possèdent tous les mêmes caractéristiques soit : un nom, une description et si il est unique ou non c’est pourquoi la classe abstraite paraissait être la meilleure option.

## Fonctionnalités déjà implémentées

Actuellement nous avons développé tout le nécessaire au déroulement d’une partie avec des pouvoirs. Les changements majeurs depuis le dernier rendu sont le développement des pouvoirs ainsi que l’affichage qui en découle. De plus, les noms de pokémons et noms de pouvoirs sont à présent centrés sur la carte et les tests des pouvoirs sont faits.

## Difficultés rencontrées

Nous avons éprouvé des difficultés du fait que pour chaque pouvoir nous avons besoin de paramètres différents comme par exemple la vie d’un pokémon ou le deck de tel ou tel joueur car il aurait fallu que l’on sache à l’avance le pouvoir en question pour passer les bons éléments ce qui aurait été bien trop long et inefficace.
C’est pourquoi nous avons opté pour appeler le pouvoir dans la classe Partie quand c’est le tour du joueur en passant le bot et le joueur en paramètre ce qui nous permet d’utiliser des getters pour récupérer directement dans notre méthode d’utilisation de pouvoir ce qui nous intéresse. D’autre part, l’appel du pouvoir chez le bot se fait dans sa méthode d’attaque avec une chance sur 2 d’être appelé.
Ces appels se font par l’intermédiaire d’une méthode d’utilisation du pouvoir dans la classe pokémon car nous avons besoin de mettre l’attribut m_pouvoir du pokémon en question à null quand il est utilisé.

Cette méthode intermédiaire est également ici pour résoudre un autre problème que nous avons eu; le fait que pour certains pouvoir il est nécessaire de connaître le pokémon lanceur du sort comme par exemple pour “Kamikaze” qui nécessite le suicide du pokemon qui l’utilise.

D’autre part, ce qui nous a posé problème est que dans notre code nous avons une classe majeure : Partie qui est ascendante sur Joueur qui l’est sur Deck, Main,Terrain qui le sont sur Pokémon. Donc nous ne pouvions pas savoir depuis un Pokemon dans quel terrain il se trouve ou encore à quel joueur il appartient par exemple. C’est pourquoi nous avons ajouté des attributs pour pouvoir remonter dans notre structure.
Ex : la classe Joueur à un attribut m_appartient de type Partie nous permettant de savoir à quelle partie le joueur appartient et pas seulement de connaître les joueurs appartenant à telle ou telle Partie. Le lien se fait dans les 2 sens !

Enfin, un de nos tests des pouvoirs ne fonctionne pas mais nous n’avons pas encore trouvé la cause.

## Ce que nous prévoyons de faire pour le prochain rendue

Pour le prochain rendu nous prévoyons de peaufiner notre projet en ajoutant la description des pouvoirs dans l’affichage, et peut-être modifier celle-ci pour refresh moins souvent le terrain de jeu. De plus, nous réglerons le test du pouvoir “SoinZone” qui ne fonctionne pas.