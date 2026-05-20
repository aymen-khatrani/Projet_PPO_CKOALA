# Projet CKOALA - Noyau Fonctionnel


**CKOALA** (*C'est Quoi Là ?*) est un assistant numérique d'aide à la classification d'observations naturelles. Ce projet constitue le **noyau fonctionnel** (Phase 1) permettant de charger une typologie, de valider des données et de classifier des observations (nuages, arbres, etc.).

---

## 📋 Fonctionnalités (Phase 1)

Ce noyau implémente la logique métier complète :

1. **Modélisation Hiérarchique :** Gestion de catégories (parents/enfants) avec héritage des caractéristiques.
2. **Domaines de Valeurs :** Support des domaines de type **Intervalle** (ex: `[0.5 ; 12.0]`) et **Ensemble** (ex: `{rond, carré}`).
3. **Validation Stricte :** Respect du principe de substitution (LSP) : une sous-catégorie ne peut pas élargir le domaine de son parent.
4. **Classification :** Algorithme calculant la compatibilité d'une observation et identifiant la catégorie la plus spécifique.
5. **Chargement XML :** Parsing automatique des fichiers de typologie (`arbres.xml`, `nuages.xml`).

---

## 📂 Architecture du Projet

Le projet respecte une séparation en couches (Modèle / Logique / Entrées-Sorties) :

```text
projet_ppo_ckoala/
├── CONTRIBUTING.md
├── README.md
├── resources/
│   ├── arbres.xml
│   └── nuages.xml
├── src/
│   ├── core/
│   │   ├── io/
│   │   │   └── LireXML.java         # Parsing XML
│   │   └── model/
│   │       ├── Caracteristique.java
│   │       ├── Categorie.java       # Structure d'arbre
│   │       ├── Observation.java
│   │       └── domaine/
│   │           ├── Domaine.java
│   │           ├── DomaineEnsemble.java
│   │           └── DomaineIntervalle.java
│   └── logic/
│       ├── Classifieur.java         # Algorithme de classification
│       └── Typologie.java           # Conteneur principal
├── test/
│   ├── CaracteristiqueTest.java
│   ├── CategorieTest.java
│   ├── ClassifieurTest.java
│   ├── DomaineEnsembleTest.java
│   ├── DomaineIntervalleTest.java
│   ├── LireXMLTest.java
│   ├── ObservationTest.java
│   └── TypologieTest.java
├── out/                              # Fichiers compilés
└── target/                           # Sortie Maven (optionnel)
    ├── classes/
    └── test-classes/
```

---

## 🚀 Installation et Utilisation

### Prérequis

- Java 17 ou supérieur
- Un terminal (Linux/Mac/Windows)

### 1. Compilation

Placez-vous à la racine du projet et compilez les sources dans le dossier `out` :

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

### 2. Exécution (Démonstration)

Le programme principal permet de charger une typologie XML et d'afficher sa structure pour vérification :

```bash
# Exemple avec la typologie des nuages
java -cp out core.io.LireXML resources/nuages.xml
```

**Sortie attendue :** Affichage de la racine "nuage", des catégories filles et de leurs caractéristiques.

---

## ✅ Tests et Qualité

Le projet met l'accent sur la robustesse avec une couverture de code supérieure à **90%**.

### Lancer les tests

Pour exécuter les tests unitaires (nécessite les librairies JUnit dans un dossier `lib` ou via votre IDE) :

```bash
# Exemple de commande générique (si junit-platform-console-standalone.jar est présent)
java -jar lib/junit-platform-console-standalone.jar -cp out --scan-class-path
```

### Couverture de code (Coverage)

La couverture est calculée via **JaCoCo**.

- **Pipeline CI/CD :** Un rapport est généré automatiquement sur GitLab à chaque push.
- **Points vérifiés :**
  - Incohérences hiérarchiques (ex: enfant incompatible avec le parent).
  - Gestion des erreurs (fichiers inexistants, valeurs nulles).
  - Types de domaines mixtes (comparaison Intervalle vs Ensemble).

---

## 👥 Auteurs

**Polytech Lille** - Spécialité IS

- Khatrani Aymen 
- Leane Labis

Projet réalisé dans le cadre du module **PPO & TM** - Automne 2025.

---

## 📄 Informations Complémentaires

Pour plus de détails sur la méthodologie de travail et la répartition des tâches, consultez le fichier `CONTRIBUTING.md`.# Projet_PPO_CKOALA
