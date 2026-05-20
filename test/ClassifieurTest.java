package test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import core.model.Caracteristique;
import core.model.Categorie;
import core.model.Observation;
import core.model.domaine.DomaineEnsemble;
import core.model.domaine.DomaineIntervalle;
import logic.Classifieur;
import logic.Typologie;

public class ClassifieurTest {

    @Test
    public void testEstCompatible_Strict() {
        // Préparation : Une catégorie avec 2 critères (Forme et Taille)
        Categorie cat = new Categorie("TestCat");
        cat.ajouterCaracteristique(new Caracteristique("forme", new DomaineEnsemble(Set.of("rond"))));
        cat.ajouterCaracteristique(new Caracteristique("taille", new DomaineIntervalle(0, 10)));

        Classifieur classifieur = new Classifieur();

        // Cas 1 : Observation parfaite -> Compatible
        Observation obsValide = new Observation();
        obsValide.ajouterValeur("forme", "rond");
        obsValide.ajouterValeur("taille", 5.0);
        assertTrue(classifieur.estCompatible(obsValide, cat), "Doit être compatible si tout est bon");

        // Cas 2 : Valeur hors domaine -> Incompatible
        Observation obsInvalideValeur = new Observation();
        obsInvalideValeur.ajouterValeur("forme", "carré"); // "carré" n'est pas "rond"
        obsInvalideValeur.ajouterValeur("taille", 5.0);
        assertFalse(classifieur.estCompatible(obsInvalideValeur, cat), "Doit échouer si valeur hors domaine");

        // Cas 3 : Caractéristique manquante (CRITIQUE pour votre correction) -> Incompatible
        Observation obsManquante = new Observation();
        obsManquante.ajouterValeur("forme", "rond");
        // "taille" manque
        assertFalse(classifieur.estCompatible(obsManquante, cat), "Doit échouer si une caractéristique manque");
    }

    @Test
    public void testClassifier() {
        // Test d'intégration rapide du classifieur complet
        Typologie typ = new Typologie();
        Categorie mere = new Categorie("Mere");
        mere.ajouterCaracteristique(new Caracteristique("a", new DomaineIntervalle(0, 10)));
        
        Categorie fille = new Categorie("Fille");
        // La fille hérite de "a", et on lui ajoute "b"
        fille.ajouterCaracteristique(new Caracteristique("b", new DomaineIntervalle(0, 10)));
        mere.ajouterEnfant(fille);
        
        typ.ajouterCategorie(mere);
        typ.ajouterCategorie(fille);

        Observation obs = new Observation();
        obs.ajouterValeur("a", 5.0);
        obs.ajouterValeur("b", 5.0);

        Classifieur c = new Classifieur();
        List<Categorie> resultats = c.classifier(obs, typ);

        // L'observation a "a" et "b", donc elle est compatible avec Mère et Fille.
        // Mais "Fille" est plus profonde, elle doit arriver en premier.
        assertEquals(2, resultats.size());
        assertEquals(fille, resultats.get(0), "La catégorie la plus spécifique doit être première");
    }
    @Test
    public void testScoreCompatibilite() {
        Classifieur c = new Classifieur();
        
        // Préparation : Catégorie avec 2 critères
        Categorie cat = new Categorie("ScoreCat");
        cat.ajouterCaracteristique(new Caracteristique("A", new DomaineIntervalle(0, 10)));
        cat.ajouterCaracteristique(new Caracteristique("B", new DomaineEnsemble(Set.of("X", "Y"))));

        // Cas 1 : Tout bon (100% -> 1.0)
        Observation obs100 = new Observation();
        obs100.ajouterValeur("A", 5.0);
        obs100.ajouterValeur("B", "X");
        assertEquals(1.0, c.scoreCompatibilite(obs100, cat), 0.001);

        // Cas 2 : Moitié bon (50% -> 0.5)
        Observation obs50 = new Observation();
        obs50.ajouterValeur("A", 5.0);
        obs50.ajouterValeur("B", "Z"); // Invalide
        assertEquals(0.5, c.scoreCompatibilite(obs50, cat), 0.001);
        
        // Cas 3 : Valeur manquante (considérée comme échec dans le score)
        Observation obsManque = new Observation();
        obsManque.ajouterValeur("A", 5.0);
        // B absent
        assertEquals(0.5, c.scoreCompatibilite(obsManque, cat), 0.001);

        // Cas 4 : Catégorie sans contrainte (100% par défaut)
        Categorie catVide = new Categorie("Vide");
        assertEquals(1.0, c.scoreCompatibilite(obs100, catVide), 0.001);
    }
    @Test
    public void testArgumentsNulls() {
        Classifieur c = new Classifieur();
        Categorie cat = new Categorie("Cat");
        Observation obs = new Observation();
        Typologie typ = new Typologie();

        // Couvre les lignes "if (obs == null || cat == null)" de estCompatible
        assertFalse(c.estCompatible(null, cat));
        assertFalse(c.estCompatible(obs, null));

        // Couvre les lignes "if (obs == null || cat == null)" de scoreCompatibilite
        assertEquals(0.0, c.scoreCompatibilite(null, cat), 0.001);
        assertEquals(0.0, c.scoreCompatibilite(obs, null), 0.001);

        // Couvre les protections de classifier
        assertTrue(c.classifier(null, typ).isEmpty());
        assertTrue(c.classifier(obs, null).isEmpty());
    }
    @Test
    public void testMeilleureCategorie_AucuneCorrespondance() {
        Classifieur c = new Classifieur();
        Typologie typ = new Typologie();
        
        // On crée une catégorie impossible à satisfaire pour cette observation
        Categorie catImpossible = new Categorie("Impossible");
        catImpossible.ajouterCaracteristique(new Caracteristique("A", new DomaineIntervalle(0, 5)));
        typ.ajouterCategorie(catImpossible);

        Observation obs = new Observation();
        obs.ajouterValeur("A", 100.0); // 100 est hors de [0, 5]

        // Doit retourner null car aucune catégorie n'est compatible
        assertEquals(null, c.meilleureCategorie(obs, typ));
    }
}