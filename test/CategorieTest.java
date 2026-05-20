package test; 

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import core.model.Caracteristique;
import core.model.Categorie;
import core.model.domaine.Domaine;
import core.model.domaine.DomaineEnsemble;
import core.model.domaine.DomaineIntervalle;

public class CategorieTest {

    @Test
    public void testGetNom() {
        Categorie categorie = new Categorie("nuage");
        assertEquals("nuage", categorie.getNom());
    }

    @Test
    public void testSetNom() {
        Categorie categorie = new Categorie("nuage");
        categorie.setNom("cirro");
        assertEquals("cirro", categorie.getNom());
    }

    @Test
    public void testGetParent() {
        Categorie categorieMere = new Categorie("nuage");
        Categorie categorieFille = new Categorie("cirro");
        categorieFille.setParent(categorieMere);
        assertEquals(categorieMere, categorieFille.getParent());
    }

    @Test 
    public void testSetParent() {
        Categorie categorieMere = new Categorie("nuage");
        Categorie categorieFille = new Categorie("cirro");
        categorieFille.setParent(categorieMere);
        assertEquals(categorieMere, categorieFille.getParent());
    }

    @Test 
    public void testgetEnfants(){
        Categorie categorieMere = new Categorie("nuage");
        Categorie categorieFille1 = new Categorie("cirro");
        Categorie categorieFille2 = new Categorie("cumulo");
        categorieMere.ajouterEnfant(categorieFille1);
        categorieMere.ajouterEnfant(categorieFille2);
        assertTrue(categorieMere.getEnfants().contains(categorieFille1));
        assertTrue(categorieMere.getEnfants().contains(categorieFille2));
    }

    @Test 
    public void testEstFeuille(){
        Categorie categorieMere = new Categorie("nuage");
        Categorie categorieFille = new Categorie("cirro");
        categorieMere.ajouterEnfant(categorieFille);
        assertFalse(categorieMere.estFeuille());
        assertTrue(categorieFille.estFeuille());
    }

    @Test 
    public void testAjouterEnfant(){
        Categorie categorieMere = new Categorie("nuage");
        Categorie categorieFille = new Categorie("cirro");
        categorieMere.ajouterEnfant(categorieFille);
        assertTrue(categorieMere.getEnfants().contains(categorieFille));
    }

    @Test
public void testAjouterEnfant_Incompatible() {
    // Parent : forme = {moutonneux, filaments}
    Categorie parent = new Categorie("nuage");
    parent.ajouterCaracteristique(
        new Caracteristique("forme",
            new DomaineEnsemble(Set.of("moutonneux", "filaments")))
    );

    // Enfant : forme = {bancs}
    Categorie fille = new Categorie("cirro");
    fille.ajouterCaracteristique(
        new Caracteristique("forme",
            new DomaineEnsemble(Set.of("bancs")))
    );

    assertThrows(IllegalArgumentException.class, () -> {
        parent.ajouterEnfant(fille);
    });
}

    @Test 
    public void testAjouterCaracteristiques(){
        Categorie categorie = new Categorie("nuage");
        Domaine domaine = new DomaineEnsemble(Set.of("moutonneux", "bancs", "filaments"));
        Caracteristique caracteristique = new Caracteristique("forme", domaine);
        categorie.ajouterCaracteristique(caracteristique);
        assertTrue(categorie.getCaracteristiques().containsKey("forme"));
        assertEquals(caracteristique, categorie.getCaracteristiques().get("forme"));
    }

    @Test 
    public void testGetCaracteristiquesHeritees(){
        Categorie categorieMere = new Categorie("nuage");
        Domaine domaineMere = new DomaineEnsemble(Set.of("moutonneux", "bancs", "filaments"));
        Caracteristique caracteristiqueMere = new Caracteristique("forme", domaineMere);
        categorieMere.ajouterCaracteristique(caracteristiqueMere);

        Categorie categorieFille = new Categorie("cirro");
        categorieFille.setParent(categorieMere);

        // La catégorie fille n'a pas de caractéristiques locales
        assertNull(categorieFille.getCaracteristiqueLocale("forme"));

        // Mais on peut accéder à la caractéristique héritée via la mère
        Caracteristique caracteristiqueHeritee = categorieFille.getCaracteristiquesHeritees().get("forme");
        assertEquals(caracteristiqueMere, caracteristiqueHeritee);
    }

    public void testCompatibleAvecParent_EnsembleInclus() {
        Categorie parent = new Categorie("nuage");
        parent.ajouterCaracteristique(
            new Caracteristique("forme", new DomaineEnsemble(Set.of("moutonneux", "bancs", "filaments")))
        );

        // Fille : caractéristique "forme" ∈ {rond, ovale} -> inclus, donc compatible
        Categorie fille = new Categorie("Fille");
        fille.ajouterCaracteristique(
            new Caracteristique("forme", new DomaineEnsemble(Set.of("bancs", "filaments")))
        );

        parent.ajouterEnfant(fille); // définit parent ET met parent dans fille

        assertTrue(fille.estCompatibleAvecParent());
    }

    @Test
    public void testCompatibleAvecParent_EnsembleNonInclus() {
        // Parent
        Categorie parent = new Categorie("nuage");
        parent.ajouterCaracteristique(
            new Caracteristique("forme", new DomaineEnsemble(Set.of("moutonneux","filaments")))
        );

        // Fille incompatible
        Categorie fille = new Categorie("Fille");
        fille.ajouterCaracteristique(
            new Caracteristique("forme", new DomaineEnsemble(Set.of("bancs")))
        );

        // On TESTE que ajouterEnfant lance bien une exception
        assertThrows(IllegalArgumentException.class, () -> {
            parent.ajouterEnfant(fille);
        });
    }


    @Test
    public void testCompatibleAvecParent_IntervalleInclus() {
        // Parent : taille ∈ [0, 10]
        Categorie parent = new Categorie("nuage");
        parent.ajouterCaracteristique(
            new Caracteristique("altitude", new DomaineIntervalle(200, 12500))
        );

        // Fille : taille ∈ [2, 8] -> inclus
        Categorie fille = new Categorie("Fille");
        fille.ajouterCaracteristique(
            new Caracteristique("altitude", new DomaineIntervalle(500, 5000))
        );

        parent.ajouterEnfant(fille);

        assertTrue(fille.estCompatibleAvecParent());
    }

    @Test
    public void testCompatibleAvecParent_IntervalleNonInclus() {
        // Parent : taille ∈ [0, 10]
        Categorie parent = new Categorie("nuage");
        parent.ajouterCaracteristique(
            new Caracteristique("altitude", new DomaineIntervalle(200, 12500))
        );

        // Fille : taille ∈ [100, 6000] -> non inclus car 100 < 200
        Categorie fille = new Categorie("Fille");
        fille.ajouterCaracteristique(
            new Caracteristique("altitude", new DomaineIntervalle(100, 6000))
        );

        // On TESTE que ajouterEnfant lance bien une exception
        assertThrows(IllegalArgumentException.class, () -> {
            parent.ajouterEnfant(fille);
        });
    }

    @Test
    public void testCompatibleAvecParent_RacineToujoursCompatible() {
        Categorie racine = new Categorie("Racine");
        assertTrue(racine.estCompatibleAvecParent());
    }
}