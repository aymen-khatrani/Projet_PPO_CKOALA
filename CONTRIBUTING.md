Ce document explique la répartition des tâches sur le projet CKOALA de PPO

## AYMEN et LEANE
- Modélisation du problème (choix des classes utilisées)


## AYMEN 
- Implémentation des classes 
- Implémentation des tests sur la classe Classifier
- Implementation d'un Main pour tester le code


## LEANE
- Adaptation/modification du fichier LireXML
- Implémentation des tests J-UNIT

## Choix techniques importants
1. Nos classes : 
    - Typologie
    - Categorie
    - Caracteristique
    - Domaine / DomaineEnsemble / DomaineIntervalle
    - Observation 
    - LireXML

2. Notre gestion des Categories via un `Map<String, Categorie>` permet :
    - un accès rapide aux catégories par leur nom,
    - une détection simple des doublons,
    - une structure propre pour l'arbre des catégories.


3. Nos tests unitaires avec JUnit couvrent :
    - création des objets,
    - ajout des catégories,
    - parsing XML,
    - vérification des relations mère/enfant,
    - comportement en cas d'erreurs ou d'entrées incorrectes.
    - ...


## Les règles de collaboration
- Tester toute nos méthodes
