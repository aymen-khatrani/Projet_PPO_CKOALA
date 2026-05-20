package core.model.domaine;

/**
 * Représente un domaine de valeurs possible pour une caractéristique.
 * Les implémentations concrètes (DomaineIntervalle, DomaineEnsemble, ...)
 * devront définir la logique de contient() et estInclusDans().
 */
public interface Domaine {

    /**
     * Indique si la valeur passée en paramètre appartient à ce domaine.
     *
     * @param valeur valeur à tester (peut être un Number, String, etc.)
     * @return true si la valeur est dans le domaine, false sinon
     */
    boolean contient(Object valeur);

    /**
     * Indique si ce domaine est inclus dans un autre domaine.
     *
     * @param domaineMere domaine "plus général" (par exemple celui de la catégorie mère)
     * @return true si ce domaine est inclus dans domaineMere, false sinon
     */
    boolean estInclusDans(Domaine domaineMere);
}
