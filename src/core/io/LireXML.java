package core.io;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import core.model.Categorie;
import core.model.Caracteristique;
import core.model.Observation;
import logic.Typologie;
import core.model.domaine.Domaine;
import core.model.domaine.DomaineEnsemble;
import core.model.domaine.DomaineIntervalle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LireXML {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage : java LireXML <fichier.xml>");
            return;
        }
        Typologie typologie = chargerTypologie(args[0]);
        System.out.println("Typologie chargée avec " + typologie.getCategoriesRacines().size() + " catégories racines.");
    }

    public static Typologie chargerTypologie(String cheminFichier) {
        //AJOUT
        Typologie typologie = new Typologie();
        Map<String, Categorie> mapCategories = new HashMap<>();

        try {
            // Charger le fichier XML
            File xmlFile = new File(cheminFichier);
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Parser et normaliser
            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            System.out.println("Racine du document : " + doc.getDocumentElement().getNodeName());
            System.out.println("---------------------------------------");


            // Récupérer toutes les balises <categorie>
            NodeList categories = doc.getElementsByTagName("categorie");

            for (int i = 0; i < categories.getLength(); i++) {
                Element cat = (Element) categories.item(i);

                String nom = cat.getElementsByTagName("nom").item(0).getTextContent();
                String mere = cat.getElementsByTagName("mere").item(0).getTextContent();

                // AJOUT 
                // Création de la catégorie
                Categorie categorie = new Categorie(nom);
                mapCategories.put(nom, categorie);
                typologie.ajouterCategorie(categorie);

                System.out.println("Catégorie : " + nom);
                System.out.println("  Mère : " + mere);

                // Récupérer les caractéristiques
                NodeList caracs = cat.getElementsByTagName("caracteristique");

                for (int j = 0; j < caracs.getLength(); j++) {
                    Element carac = (Element) caracs.item(j);
                    String intitule = carac.getElementsByTagName("intitule").item(0).getTextContent();

                    // AJOUT 
                    Domaine domaine = null;

                    //System.out.print("    Caractéristique : " + intitule + " → ");

                    // Si c’est un ensemble
                    if (carac.getElementsByTagName("ensemble").getLength() > 0) {
                        NodeList elements = carac.getElementsByTagName("element");
            
                        // AJOUT 
                        Set<String> valeurs = new HashSet<>();


                        for (int k = 0; k < elements.getLength(); k++) {
                            //System.out.print(elements.item(k).getTextContent());
                            //if (k < elements.getLength() - 1) {
                            //    System.out.print(", ");
                            //AJOUT 
                            valeurs.add(elements.item(k).getTextContent());
                        } 
                        domaine = new DomaineEnsemble(valeurs);

                        System.out.println("    Caractéristique : " + intitule + " → " + valeurs);
                    }

                    // Si c’est un intervalle
                    if (carac.getElementsByTagName("intervalle").getLength() > 0) {
                        Element intervalle = (Element) carac.getElementsByTagName("intervalle").item(0);
                        String infStr = intervalle.getElementsByTagName("inf").item(0).getTextContent();
                        String supStr = intervalle.getElementsByTagName("sup").item(0).getTextContent();
                        //System.out.println("[" + inf + " ; " + sup + "]");
                        // AJOUT 
                        // Conversion en double
                        double inf = Double.parseDouble(infStr);
                        double sup = Double.parseDouble(supStr);
                        domaine = new DomaineIntervalle(inf, sup);

                        System.out.println("    Caractéristique : " + intitule + " → [" + inf + " ; " + sup + "]");
                    }
                


                    // Création et ajout de la caractéristique
                    if (domaine != null) {
                        Caracteristique car = new Caracteristique(intitule, domaine);
                        categorie.ajouterCaracteristique(car);
                    }
                }
            }

            // Deuxième passe : associer les parents et enfants
            for (int i = 0; i < categories.getLength(); i++) {
                Element cat = (Element) categories.item(i);
                String nom = cat.getElementsByTagName("nom").item(0).getTextContent();
                String mere = cat.getElementsByTagName("mere").item(0).getTextContent();

                if (!mere.isEmpty() && mapCategories.containsKey(mere)) {
                    Categorie parent = mapCategories.get(mere);
                    Categorie enfant = mapCategories.get(nom);
                    parent.ajouterEnfant(enfant); // setParent est appelé automatiquement
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        //AJOUT 
        System.out.println("Retour de chargerTypologie : " + typologie);
        return typologie;
    }
}

