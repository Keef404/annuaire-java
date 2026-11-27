# Annuaire téléphonique en Java

Exercice de programmation orientée objet : un annuaire qui associe à chaque personne une liste de numéros.

> **English summary.** Object-oriented Java exercise: a phone directory built around two interfaces, `HashMap` and `ArrayList` implementations, and proper `equals` / `hashCode`.

## Contexte

Module R2.01 (développement orienté objets), BUT Informatique 1re année, IUT de Créteil-Vitry (UPEC), 2025. Le sujet et la structure des interfaces viennent de l'enseignement.

## Stack

Java 14 ou plus récent (expressions `switch`).

## Architecture

| Fichier | Rôle |
|---|---|
| `Annuaire` | interface de l'annuaire |
| `ListeNumTel` | interface d'une liste de numéros |
| `Mon_Annuaire` | implémentation avec `HashMap` |
| `Ma_ListeNumTel` | implémentation avec `ArrayList`, sans doublons |
| `Personne`, `NumTel` | objets métier |
| `TestAnnuaire` | programme de démonstration (noms fictifs) |

## Lancement

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out TestAnnuaire
```

## Droits

Aucune licence n'est accordée.

## Contact

Enock KUEVI : enock.kuevi@gmail.com
