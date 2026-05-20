package test; 

import core.model.Categorie;
import logic.Typologie;
import core.model.Caracteristique;
import core.model.domaine.Domaine;
import core.model.domaine.DomaineEnsemble;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set; 

public class TypologieTest {

    @Test 
    public void TestajouterCategorie (){
        Typologie t = new Typologie();
        Categorie c = new Categorie("nuage");
        t.ajouterCategorie(c);
        assertEquals(c, t.getCategorie("nuage"));

        Typologie t2 = new Typologie();
        assertThrows(IllegalArgumentException.class, () -> {
            t2.ajouterCategorie(null);
        });
    }  

    @Test 
    public void TestgetCategorie (){
        Typologie t = new Typologie();
        Categorie c = new Categorie("nuage");
        t.ajouterCategorie(c);
        assertEquals(c, t.getCategorie("nuage"));
        assertNull(t.getCategorie("inexistant"));
    }

    @Test 
    public void TestgetCategories (){
        Typologie t = new Typologie();
        Categorie c1 = new Categorie("nuage");
        Categorie c2 = new Categorie("pluie");
        t.ajouterCategorie(c1);
        t.ajouterCategorie(c2);
        assertEquals(2, t.getCategories().size());
        assertTrue(t.getCategories().containsKey("nuage"));
        assertTrue(t.getCategories().containsKey("pluie"));
    }

    @Test 
    public void TestgetCategoriesRacines (){
        Typologie t = new Typologie();
        Categorie c1 = new Categorie("nuage");
        Categorie c2 = new Categorie("pluie");
        Categorie c3 = new Categorie("orage");
        c2.setParent(c1);
        t.ajouterCategorie(c1);
        t.ajouterCategorie(c2);
        t.ajouterCategorie(c3);
        assertEquals(2, t.getCategoriesRacines().size());
        assertTrue(t.getCategoriesRacines().contains(c1));
        assertTrue(t.getCategoriesRacines().contains(c3));
    }

}