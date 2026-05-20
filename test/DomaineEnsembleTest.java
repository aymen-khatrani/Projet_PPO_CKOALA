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

public class DomaineEnsembleTest {

    @Test 
    public void TestContient(){
        DomaineEnsemble domaine = new DomaineEnsemble(Set.of("blanc", "gris", "noir"));
        assertTrue(domaine.contient("noir"));
        assertFalse(domaine.contient("bleu"));
    }

    @Test 
    public void TestestInclusDans(){
        DomaineEnsemble domaine1 = new DomaineEnsemble(Set.of("blanc", "gris"));
        DomaineEnsemble domaine2 = new DomaineEnsemble(Set.of("blanc", "gris", "noir"));
        assertTrue(domaine1.estInclusDans(domaine2));
        assertFalse(domaine2.estInclusDans(domaine1));
    }

    @Test 
    public void TestgetValeursAutorisees(){
        DomaineEnsemble domaine = new DomaineEnsemble(Set.of("blanc", "gris", "noir"));
        Set<String> valeurs = domaine.getValeursAutorisees();
        assertEquals(3, valeurs.size());
        assertTrue(valeurs.contains("blanc"));
        assertTrue(valeurs.contains("gris"));
        assertFalse(valeurs.contains("bleu"));
    }
    @Test
    public void testConstructeurInvalide() {
        // Couvre : "if (valeurs == null || valeurs.isEmpty())"
        
        // 1. Cas Null
        assertThrows(IllegalArgumentException.class, () -> {
            new DomaineEnsemble(null);
        });

        // 2. Cas Vide
        assertThrows(IllegalArgumentException.class, () -> {
            new DomaineEnsemble(Set.of());
        });
    }

    @Test
    public void testContient_MauvaisType() {
        // Couvre : "if (!(valeur instanceof String))"
        DomaineEnsemble domaine = new DomaineEnsemble(Set.of("A", "B"));
        // On teste avec un entier au lieu d'une String
        assertFalse(domaine.contient(123)); 
    }

    @Test
    public void testEstInclusDans_MauvaisType() {
        // Couvre : "if (!(domaineMere instanceof DomaineEnsemble))"
        DomaineEnsemble ensemble = new DomaineEnsemble(Set.of("A"));
        // On compare avec un Intervalle (type incompatible)
        DomaineIntervalle intervalle = new DomaineIntervalle(0, 10);

        assertFalse(ensemble.estInclusDans(intervalle));
    }

    @Test
    public void testToString() {
        // Couvre la méthode toString()
        DomaineEnsemble domaine = new DomaineEnsemble(Set.of("Rouge"));
        // On vérifie juste que ça contient la valeur, car l'ordre des Sets n'est pas garanti
        String resultat = domaine.toString();
        assertTrue(resultat.contains("Rouge"));
        assertTrue(resultat.startsWith("{"));
        assertTrue(resultat.endsWith("}"));
    }
}