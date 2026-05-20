package test; 

import core.model.Categorie;
import core.model.Caracteristique;
import core.model.domaine.Domaine;
import core.model.domaine.DomaineEnsemble;
import core.model.domaine.DomaineIntervalle;
import core.model.Observation;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Set;

public class DomaineIntervalleTest {

    @Test 
    public void Testcontient(){
        DomaineIntervalle domaine = new DomaineIntervalle(10, 20);
        assertTrue(domaine.contient(15));
        assertFalse(domaine.contient(25));
    }

    @Test 
    public void TestestInclusDans(){
        DomaineIntervalle domaine1 = new DomaineIntervalle(10, 20);
        DomaineIntervalle domaine2 = new DomaineIntervalle(5, 25);
        assertTrue(domaine1.estInclusDans(domaine2));
        assertFalse(domaine2.estInclusDans(domaine1));
    }

    @Test 
    public void TestgetBorneInferieure(){
        DomaineIntervalle domaine = new DomaineIntervalle(10, 20);
        assertEquals(10, domaine.getBorneInferieure());
    }

    @Test 
    public void TestgetBorneSuperieure(){
        DomaineIntervalle domaine = new DomaineIntervalle(10, 20);
        assertEquals(20, domaine.getBorneSuperieure());
    }
    @Test
    public void testConstructeurInvalide() {
        // Couvre : "if (borneInferieure > borneSuperieure) throw ..."
        assertThrows(IllegalArgumentException.class, () -> {
            new DomaineIntervalle(20.0, 10.0); // Min > Max
        });
    }

    @Test
    public void testContient_MauvaisType() {
        // Couvre : "if (!(valeur instanceof Number)) return false;"
        DomaineIntervalle domaine = new DomaineIntervalle(0, 10);
        assertFalse(domaine.contient("ceci n'est pas un nombre"));
    }

    @Test
    public void testEstInclusDans_MauvaisType() {
        // Couvre : "if (!(domaineMere instanceof DomaineIntervalle)) return false;"
        DomaineIntervalle intervalle = new DomaineIntervalle(0, 10);
        // On compare avec un Ensemble (type incompatible)
        DomaineEnsemble ensemble = new DomaineEnsemble(Set.of("A"));
        
        assertFalse(intervalle.estInclusDans(ensemble));
    }

    @Test
    public void testToString() {
        // Couvre la méthode toString()
        DomaineIntervalle domaine = new DomaineIntervalle(5.5, 10.5);
        assertEquals("[5.5, 10.5]", domaine.toString());
    }
}