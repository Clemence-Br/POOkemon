# Rapport Semaine 4

## Choix de conception

Depuis le dernier rendu, nous avons effectué quelques modifications dans nos choix de conception. 
Tout d'abord, nous avons déplacé la classe Terrain dans le package carte, car les terrains ne font pas partie directement du déroulement du jeu, mais plutôt, tout comme deck ou main, d'une classe qui manipule les pokémons des joueurs.

Ensuite, nous avons changé le stockage des noms possibles pour les pokémons et avons opté pour une liste à la place d’un tableau, car nous avions oublié de prendre en compte le fait que deux pokémons ne peuvent pas posséder le même nom. 
Nous pouvons à présent, lors de la génération d’un pokémon, supprimer le nom utilisé de la liste.

Enfin, nous avons modifié notre manière de lancer les pouvoirs puisque nous avons à présent une méthode "utilise" qui fonctionne pour le joueur, mais aussi pour le bot (puisqu’avant, nous séparions en deux méthodes distinctes). 
Dorénavant, la méthode vérifie si le joueur qui utilise le pouvoir est un joueur humain ou un bot et agit ensuite en fonction pour utiliser le pouvoir.

## Fonctionnalités déjà implémentées

Nous avons légèrement modifié l'affichage en ajoutant des emojis correspondant aux différents éléments, et nous affichons maintenant les descriptions des pouvoirs se trouvant dans la main de l'utilisateur. De plus, toutes les modifications de choix expliquées précédemment ont été implémentées. 
Enfin, la Javadoc a été mise en place pour toutes les classes du projet. Le jeu est donc toujours complètement opérationnel.

## Difficultés rencontrées

Cette semaine, nous avons principalement rencontré des difficultés avec nos tests. En effet, étant donné que nous avons changé notre tableau de noms en une liste de noms où l’on supprime des éléments au fur et à mesure, lorsque nous lançons nos tests, ils créent des parties et notre liste de noms disponible pour les pokémons se vide progressivement. 
Ainsi, à un moment donné, les tests plantent puisqu’il n’est plus possible de créer de pokémons. C’est pourquoi il est nécessaire de lancer les tests un à un pour qu’ils fonctionnent.

De plus, notre test sur le pouvoir Soin Total ne fonctionne toujours pas et nous n’avons pas encore réussi à résoudre le problème.

## Ce que nous prévoyons de faire pour le prochain rendue

Pour le prochain rendu, nous ne prévoyons pas de modifications majeures de notre code, si ce n’est quelques retouches et la résolution de l'erreur du test du pouvoir Soin Total. Nous voulons nous concentrer sur la préparation de notre présentation afin de pouvoir argumenter au mieux nos choix de conception.