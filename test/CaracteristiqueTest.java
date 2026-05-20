package test; 

import core.model.Categorie;
import core.model.Caracteristique;
import core.model.domaine.Domaine;
import core.model.domaine.DomaineEnsemble;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set; // pour Set.of(...)

public class CaracteristiqueTest {

    @Test
    public void testGetNom() {
        Domaine domaine = new DomaineEnsemble(Set.of("petit", "moyen", "grand"));
        Caracteristique caracteristique = new Caracteristique("taille", domaine);
        assertEquals("taille", caracteristique.getNom());
    }

    @Test
    public void testGetDomaine() {
        Domaine domaine = new DomaineEnsemble(Set.of("rouge", "vert", "bleu"));
        Caracteristique caracteristique = new Caracteristique("couleur", domaine);
        assertEquals(domaine, caracteristique.getDomaine());
    }

    @Test
    public void testConstructorInvalidName() {
        Domaine domaine = new DomaineEnsemble(Set.of("petit", "moyen", "grand"));
        assertThrows(IllegalArgumentException.class, () -> {
            new Caracteristique("", domaine);
        });
    }

    @Test
    public void testConstructorNullDomaine() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Caracteristique("taille", null);
        });
    }
}