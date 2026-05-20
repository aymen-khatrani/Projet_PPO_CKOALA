package core.model;

import core.model.domaine.Domaine;

/**
 * Représente une caractéristique d'une catégorie,
 * par exemple "taille", "forme", "couleur".
 *
 * Une caractéristique a :
 *  - un nom (chaîne non vide),
 *  - un domaine de valeurs autorisées.
 */
public class Caracteristique {

    private final String nom;
    private final Domaine domaine;

    /**
     * Crée une caractéristique avec un nom et un domaine.
     *
     * @param nom     nom de la caractéristique (ex : "taille")
     * @param domaine domaine de valeurs autorisées pour cette caractéristique
     */
    public Caracteristique(String nom, Domaine domaine) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Le nom de la caractéristique ne doit pas être vide.");
        }
        if (domaine == null) {
            throw new IllegalArgumentException("Le domaine ne doit pas être null.");
        }
        this.nom = nom;
        this.domaine = domaine;
    }

    /**
     * @return le nom de la caractéristique
     */
    public String getNom() {
        return nom;
    }

    /**
     * @return le domaine de valeurs autorisées pour cette caractéristique
     */
    public Domaine getDomaine() {
        return domaine;
    }

    @Override
    public String toString() {
        return "Caracteristique{" +
                "nom='" + nom + '\'' +
                ", domaine=" + domaine +
                '}';
    }
}
