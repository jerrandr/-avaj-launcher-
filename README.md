# avaj-launcher

Simulateur d’aéronefs écrit en Java.

> ## ⚠️ Projet d’école (42)
>
> Ce dépôt contient **mon** travail pour un projet de l’école 42. Il est public à titre de portfolio et de référence.
>
> **Si tu es étudiant·e de 42 : ne copie-colle pas ce code.** La copie est considérée comme de la triche, et tu devras de toute façon expliquer chaque ligne en évaluation. Lis le sujet, conçois ta propre solution et discute avec tes pairs. Cette solution n’est pas non plus une correction officielle : elle peut contenir des erreurs.
>
> *42 students: please do not copy-paste this code. Build your own solution.*

## Le projet

Le programme lit un fichier de scénario, crée des aéronefs (`Balloon`, `JetPlane`, `Helicopter`), puis simule des changements de météo. Chaque aéronef réagit à la météo, se déplace et atterrit quand son altitude atteint 0.

L’objectif pédagogique est de traduire un diagramme de classes UML en code orienté objet et d’appliquer des patrons de conception (*Observer*, *Singleton*, *Factory*).

## Prérequis

- JDK 14 ou plus récent
- `make`

## Utilisation

```bash
make
```

Le programme demande le chemin du fichier de scénario :

```
Enter the scenario file path: scenario.txt
```

Le résultat est écrit dans `simulation.txt`. Ce fichier ne doit pas exister avant le lancement : `make` le supprime automatiquement, mais pas `make exec` seul.

| Commande     | Effet                                        |
|--------------|----------------------------------------------|
| `make`       | Nettoie, compile et exécute                  |
| `make build` | Compile dans le dossier `Class/`             |
| `make exec`  | Exécute le programme compilé                 |
| `make clean` | Supprime `Class/` et `simulation.txt`        |

## Format du scénario

La première ligne indique le nombre de changements de météo (entier strictement positif). Chaque ligne suivante décrit un aéronef :

```
TYPE NOM LONGITUDE LATITUDE ALTITUDE
```

Exemple :

```
25
Helicopter H1 98 68 99
```

- `TYPE` : `Balloon`, `JetPlane` ou `Helicopter`
- Les coordonnées sont des entiers positifs
- L’altitude est comprise entre 0 et 100
- Le nom doit être unique pour un même type