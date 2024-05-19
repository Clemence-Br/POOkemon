# Rapport Semaine 2

## Choix de conception

Pas de changement de conception si ce n’est que notre classe Affichage n’est constituée que de méthodes statiques étant donné que celle-ci n’a jamais besoin d'être instancié ou de posséder des attributs. Le fait d’utiliser des méthodes statiques permet alors de simplifier l’appel de celles-ci dans Partie puisque nous n’avons qu’à utiliser directement le nom de notre classe.

## Fonctionnalités déjà implémentées

Depuis le dernier rendu nous avons finis de développer les classes Defausse, Terrain, Joueur et Bot comme prévu. De plus, nous avons mis en place notre classe Affichage dans un package visuel pour laquelle toutes les méthodes permettant la visualisation du jeu sont développées. Enfin nous avons finis la classe Partie qui gère le déroulement du jeu ainsi que l’appel des méthodes d’Affichage.

Le jeu est donc jouable avec les fonctionnalités demandées dans la première partie du projet.

## Difficultés rencontrées

Dans cette partie du projet nous avons eu des difficultés sur le développement de la méthode attaque de la classe Bot. En effet, nous avons déjà pris du temps avant de comprendre la façon d'on fonctionnait le choix du pokemon cible. Après cela nous avons aussi rencontré certaines difficultés, afin de développer cette stratégie de choix.

Nous avons aussi rencontré certaines difficultés au niveau de la visualisation des cartes (méthode afficherTerrain) notamment à cause des potentielles cases vident dû à la mort d’un pokémon ou pour centrer le nom du pokémon sur la carte (pas encore résolu).

## Ce que nous prévoyons de faire pour le prochain rendue

Nous aimerions continuer à travailler l’affichage de notre jeu en plaçant par exemple le nom du pokemon centré sur la carte ou encore en plaçant les caractéristiques des cartes du bot dans un sens différent de celles du joueur.