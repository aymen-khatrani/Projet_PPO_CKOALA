package test; 

import core.model.Categorie;
import core.model.Caracteristique;
import core.model.domaine.Domaine;
import core.model.domaine.DomaineEnsemble;
import core.model.Observation;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ObservationTest {

    @Test 
    public void testGetCategorie(){
        Categorie categorie = new Categorie("nuage");
        Observation observation = new Observation(categorie);
        assertEquals(categorie, observation.getCategorie());
    }

    @Test
    public void testGetValeur() {
        Observation observation = new Observation();
        observation.ajouterValeur("taille", 15);
        assertEquals(15, observation.getValeur("taille"));
    }

    @Test 
    public void testAjouterValeur() {
        Observation observation = new Observation();
        observation.ajouterValeur("couleur", "rouge");
        assertEquals("rouge", observation.getValeur("couleur"));
    }
}