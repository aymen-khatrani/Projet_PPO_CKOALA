package logic;

import core.model.Categorie;
import core.model.Caracteristique;
import core.model.Observation;
import core.model.domaine.Domaine;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * Classe utilitaire pour classifier une observation dans une typologie.
 */
public class Classifieur {

    /**
     * Teste si une observation est compatible avec une catégorie.
     * Règle stricte : L'observation DOIT fournir une valeur pour chaque
     * caractéristique de la catégorie (et de ses parents).
     * Cette valeur doit appartenir au domaine défini.
     *
     * @param obs observation à tester
     * @param cat catégorie de la typologie
     * @return true si compatible (complète et valide), false sinon
     */
    public boolean estCompatible(Observation obs, Categorie cat) {
        if (obs == null || cat == null) return false;

        // Récupération de TOUTES les caractéristiques (locales + héritées)
        Map<String, Caracteristique> caracts = cat.getCaracteristiquesHeritees();

        for (Map.Entry<String, Caracteristique> e : caracts.entrySet()) {
            String nom = e.getKey();
            Caracteristique caracteristique = e.getValue();
            
            // 1. L'observation possède-t-elle cette caractéristique ?
            Object valeur = obs.getValeur(nom);
            if (valeur == null) {
                // Règle stricte : si caractéristique manquante -> incompatible
                return false; 
            }

            // 2. La valeur est-elle dans le domaine autorisé ?
            Domaine domaine = caracteristique.getDomaine();
            if (!domaine.contient(valeur)) {
                // Valeur hors domaine -> incompatible
                return false;
            }
        }

        return true;
    }

    /**
     * Calcule un score de compatibilité (informatif).
     * Dans le contexte strict, si estCompatible() est vrai, le score est généralement 1.0.
     * On garde cette méthode pour d'éventuels usages d'IHM ou de "matching partiel".
     */
    public double scoreCompatibilite(Observation obs, Categorie cat) {
        if (obs == null || cat == null) return 0.0;

        Map<String, Caracteristique> caracts = cat.getCaracteristiquesHeritees();
        if (caracts.isEmpty()) return 1.0; // Pas de contraintes = compatible

        int totalAttendu = caracts.size();
        int valide = 0;

        for (Map.Entry<String, Caracteristique> e : caracts.entrySet()) {
            String nom = e.getKey();
            Object valeur = obs.getValeur(nom);
            
            if (valeur != null && e.getValue().getDomaine().contient(valeur)) {
                valide++;
            }
        }

        return (double) valide / (double) totalAttendu;
    }

    /**
     * Classe une observation sur toutes les catégories de la typologie.
     * Ne retient que les catégories STRICTEMENT compatibles.
     * Retourne la liste triée par profondeur (plus spécifique d'abord).
     *
     * @param obs observation
     * @param typ typologie contenant les catégories
     * @return liste triée de catégories compatibles
     */
    public List<Categorie> classifier(Observation obs, Typologie typ) {
        List<Categorie> candidats = new ArrayList<>();
        if (obs == null || typ == null) return candidats;

        // 1. Filtrage : on ne garde que ce qui est compatible
        List<Categorie> compatibles = new ArrayList<>();
        for (Categorie c : typ.getCategories().values()) {
            if (estCompatible(obs, c)) {
                compatibles.add(c);
            }
        }

        // 2. Tri : on privilégie les catégories les plus profondes (les plus précises)
        // Exemple : si "Conifère" et "Épicéa" sont compatibles, on veut "Épicéa" en premier.
        compatibles.sort(Comparator.comparingInt(this::profondeur).reversed());

        return compatibles;
    }

    /**
     * Renvoie la meilleure catégorie (première de la liste triée) ou null.
     */
    public Categorie meilleureCategorie(Observation obs, Typologie typ) {
        List<Categorie> liste = classifier(obs, typ);
        return liste.isEmpty() ? null : liste.get(0);
    }

    private int profondeur(Categorie c) {
        int p = 0;
        Categorie cur = c;
        while (cur.getParent() != null) {
            p++;
            cur = cur.getParent();
        }
        return p;
    }
}