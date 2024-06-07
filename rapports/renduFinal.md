# Rapport rendu final

## Choix de conception

Division en 5 packages:
Le projet a été organisé en cinq packages principaux pour structurer les différentes composantes du jeu :

### Package "creature"
- **Classe Pokemon** : Cette classe gère la création des Pokémon de manière aléatoire grâce à une méthode factory. La classe possède aussi un constructeur permettant la création manuelle de Pokémon. Les Pokémon possèdent des méthodes pour attaquer, subir des dégâts et vérifier s'ils sont KO.
- **Énumération Type** : Gestion des types élémentaires et des affinités entre eux pour appliquer des bonus ou malus lors des combats.

### Package "carte"
- **Classe Deck** : Gère la liste des Pokémon disponibles dans le deck de chaque joueur. Elle permet de piocher des cartes et de vérifier si le deck est vide.
- **Classe Main** : Représente la main du joueur, limitée à 5 Pokémon. Elle permet de gérer l'ajout, le retrait de cartes et de vérifier si la main est vide.
- **Classe Defausse** : Stocke les Pokémon défaussés avec une méthode pour ajouter des cartes à cette liste.
- **Classe Terrain** : Représente les Pokémon actifs d’un joueur sur ses trois emplacements (Stockés dans un tableau de 3 cases).

### Package "player"
- **Classe Joueur** : Permet de gérer le deck, la main, la défausse et le terrain d'un joueur, d'organiser les attaques, de poser des Pokémon sur le terrain ou encore de déterminer si le joueur a perdu la partie.
- **Classe Bot** : Hérite de Joueur pour représenter l'IA contre laquelle le joueur humain se bat. Les méthodes d'attaque et de pose de Pokémon sont redéfinies pour suivre un comportement spécifique.

### Package "deroulement"
- **Classe Partie** : Gère le déroulement du jeu, y compris le tirage au sort du premier joueur et la gestion des tours.

### Package "visuel"
- **Classe Affichage** : Gère la visualisation du jeu dans le terminal avec des méthodes statiques pour simplifier l'appel des affichages dans Partie.

## Fonctionnalités déjà implémentées
Tout au long du développement, les fonctionnalités suivantes ont été implémentées :

### Pokémon et Types :
Création aléatoire et manuelle des Pokémon.
Gestion des affinités élémentaires pour les combats.

### Decks et Mains :
Gestion des cartes dans le deck et la main des joueurs.
Interaction entre le deck, la main et la défausse.

### Joueurs et Bot :
Gestion complète des actions des joueurs humains et du bot.
Stratégies prédéfinies pour le bot.

### Pouvoirs des Pokémon :
Introduction de pouvoirs spécifiques pour les Pokémon, certains étant utilisables une fois et d'autres de manière répétée.
Implémentation de chaque pouvoir sous forme de classes héritant d'une classe abstraite, facilitant l'ajout de nouveaux pouvoirs.

### Affichage :
Représentation visuelle des éléments du jeu, comme le terrain et les cartes, dans le terminal.

### Tests :
Développement de tests unitaires pour valider les fonctionnalités et détecter les erreurs.

## Difficultés rencontrées
**Méthodes d'Attaque du Bot** :
Nous avons eu des difficultés sur le développement de la méthode attaque de la classe Bot. En effet, nous avons déjà pris du temps avant de comprendre la façon d'on fonctionnait le choix du pokemon cible. Après cela nous avons aussi rencontré certaines difficultés, afin de développer cette stratégie de choix.

**Gestion des Pouvoirs** :
Nécessité de passer des paramètres différents pour chaque pouvoir, rendant la méthode d'appel des pouvoirs complexe.
Choix de passer en paramètre les deux joueurs afin de pouvoir accéder à tous les éléments nécessaires en fonction du pouvoir.

**Test des Pouvoirs** :
Un test particulier sur le pouvoir "Soin Total" ne fonctionne pas et nous n’avons pas réussi à déterminer l’erreur.


Le projet a atteint un niveau où le jeu est fonctionnel et offre une expérience de jeu complète avec une gestion des combats, des pouvoirs et un affichage dans le terminal.