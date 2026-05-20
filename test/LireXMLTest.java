package test;

import core.model.Categorie;
import logic.Typologie;
import org.junit.jupiter.api.Test;
import core.io.LireXML;

import static org.junit.jupiter.api.Assertions.*;

import java.net.URL;

public class LireXMLTest {

    @Test
    public void testChargerTypologie() {
        String chemin = "resources/nuages.xml";
        var typologie = LireXML.chargerTypologie(chemin);
        assertNotNull(typologie);
        assertFalse(typologie.getCategories().isEmpty());

        assertEquals(1, typologie.getCategoriesRacines().size(), "Il doit y avoir exactement une racine");

        Categorie racine = typologie.getCategoriesRacines().iterator().next();
        assertEquals("nuage", racine.getNom(), "La racine doit être 'nuage'");

        }
}
