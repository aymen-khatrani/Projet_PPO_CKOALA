package core.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import core.model.domaine.Domaine;

/**
 * Représente une catégorie de la typologie (ex : "Arbre", "Conifère", "Épicéa").
 * Une catégorie assure la cohérence de la hiérarchie :
 * - Elle hérite des caractéristiques de son parent.
 * - Si elle redéfinit une caractéristique, son domaine doit être inclus dans celui du parent.
 */
public class Categorie {

    private String nom;
    private Categorie parent;
    private final List<Categorie> enfants;
    private final Map<String, Caracteristique> caracteristiques;

    /**
     * Crée une catégorie sans parent.
     *
     * @param nom nom de la catégorie (non vide)
     */
    public Categorie(String nom) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Le nom de la catégorie ne doit pas être vide.");
        }
        this.nom = nom;
        this.enfants = new ArrayList<>();
        this.caracteristiques = new HashMap<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Le nom de la catégorie ne doit pas être vide.");
        }
        this.nom = nom;
    }

    public Categorie getParent() {
        return parent;
    }

    /**
     * Change le parent de la catégorie.
     * Cette méthode est principalement utilisée en interne par ajouterEnfant().
     */
    public void setParent(Categorie parent) {
        this.parent = parent;
    }

    /**
     * Retourne la liste des enfants (en lecture seule pour préserver l'encapsulation).
     */
    public List<Categorie> getEnfants() {
        return Collections.unmodifiableList(enfants);
    }

    /**
     * Indique si la catégorie est une feuille (pas d'enfants).
     */
    public boolean estFeuille() {
        return enfants.isEmpty();
    }

    /**
     * Ajoute un enfant à cette catégorie.
     * VERIFIE IMMÉDIATEMENT la cohérence de la hiérarchie (Domaines inclus).
     *
     * @param enfant catégorie enfant à ajouter
     * @throws IllegalArgumentException si l'enfant n'est pas compatible avec ce parent.
     */
    public void ajouterEnfant(Categorie enfant) {
        if (enfant == null) {
            throw new IllegalArgumentException("L'enfant ne doit pas être null.");
        }

        // 1. Établissement du lien
        if (!enfants.contains(enfant)) {
            enfants.add(enfant);
        }
        if (enfant.getParent() != this) {
            enfant.setParent(this);
        }

        // 2. Validation stricte de la spécialisation (Règle du projet)
        // Si l'enfant restreint trop ou mal un domaine hérité, on refuse l'ajout.
        if (!enfant.estCompatibleAvecParent()) {
            // Nettoyage préventif en cas d'erreur (optionnel mais propre)
            enfants.remove(enfant);
            enfant.setParent(null);
            
            throw new IllegalArgumentException(
                "La catégorie enfant '" + enfant.getNom() + 
                "' n'est pas compatible avec le parent '" + this.nom + 
                "' : un de ses domaines n'est pas inclus dans celui du parent."
            );
        }
    }    

    public Map<String, Caracteristique> getCaracteristiques() {
        return caracteristiques;
    }

    /**
     * Ajoute ou remplace une caractéristique locale (propre à cette catégorie).
     *
     * @param caracteristique caractéristique à ajouter
     */
    public void ajouterCaracteristique(Caracteristique caracteristique) {
        if (caracteristique == null) {
            throw new IllegalArgumentException("La caractéristique ne doit pas être null.");
        }
        String nomCar = caracteristique.getNom();
        if (nomCar == null || nomCar.isEmpty()) {
            throw new IllegalArgumentException("Le nom de la caractéristique ne doit pas être vide.");
        }
        caracteristiques.put(nomCar, caracteristique);
    }

    /**
     * Retourne les caractéristiques définies directement sur cette catégorie
     * (sans celles héritées du parent).
     */
    public Map<String, Caracteristique> getCaracteristiquesLocales() {
        return Collections.unmodifiableMap(caracteristiques);
    }

    /**
     * Retourne une caractéristique locale à partir de son nom.
     */
    public Caracteristique getCaracteristiqueLocale(String nomCaracteristique) {
        return caracteristiques.get(nomCaracteristique);
    }

    /**
     * Retourne toutes les caractéristiques visibles pour cette catégorie :
     * - celles du parent (et ancêtres),
     * - celles définies localement (qui écrasent/spécialisent celles héritées).
     */
    public Map<String, Caracteristique> getCaracteristiquesHeritees() {
        Map<String, Caracteristique> resultat = new HashMap<>();

        if (parent != null) {
            // On récupère d'abord tout ce qui vient du parent (récursif)
            resultat.putAll(parent.getCaracteristiquesHeritees());
        }

        // On ajoute/écrase avec les caractéristiques locales
        resultat.putAll(caracteristiques);

        return Collections.unmodifiableMap(resultat);
    }

    /**
     * Vérifie la compatibilité de cette catégorie avec sa mère.
     * Règle : Si la fille redéfinit une caractéristique du parent,
     * le domaine de la fille doit être INCLUS dans celui du parent.
     *
     * @return true si la hiérarchie est cohérente.
     */
    public boolean estCompatibleAvecParent() {
        if (parent == null) {
            return true;
        }

        Map<String, Caracteristique> caracParent = parent.getCaracteristiquesHeritees();

        // On vérifie seulement les caractéristiques que la fille redéfinit
        for (Map.Entry<String, Caracteristique> entreeFille : caracteristiques.entrySet()) {
            String nomCar = entreeFille.getKey();
            Caracteristique carFille = entreeFille.getValue();
            
            // Si le parent possède aussi cette caractéristique (par héritage ou définition)
            Caracteristique carParent = caracParent.get(nomCar);

            if (carParent != null) {
                Domaine domaineFille = carFille.getDomaine();
                Domaine domaineParent = carParent.getDomaine();

                // Vérification de l'inclusion stricte
                if (!domaineFille.estInclusDans(domaineParent)) {
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public String toString() {
        return "Categorie{nom='" + nom + "'}";
    }
}