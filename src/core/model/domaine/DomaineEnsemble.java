package core.model.domaine;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Représente un domaine de valeurs symboliques sous forme d'ensemble discret.
 * Exemple : forme ∈ {conique, arrondi, irrégulier}
 */
public class DomaineEnsemble implements Domaine {

    private final Set<String> valeursAutorisees;

    /**
     * Construit un domaine ensemble.
     *
     * @param valeurs l'ensemble des valeurs autorisées
     * @throws IllegalArgumentException si l'ensemble est vide ou null
     */
    public DomaineEnsemble(Set<String> valeurs) {
        if (valeurs == null || valeurs.isEmpty()) {
            throw new IllegalArgumentException(
                "L'ensemble de valeurs ne peut pas être vide."
            );
        }
        this.valeursAutorisees = new HashSet<>(valeurs);
    }

    @Override
    public boolean contient(Object valeur) {
        if (!(valeur instanceof String)) {
            return false;
        }

        return valeursAutorisees.contains((String) valeur);
    }

    @Override
    public boolean estInclusDans(Domaine domaineMere) {
        // Un ensemble ne peut être inclus que dans un autre ensemble
        if (!(domaineMere instanceof DomaineEnsemble)) {
            return false;
        }

        DomaineEnsemble autreDomaine = (DomaineEnsemble) domaineMere;

        // this ⊆ autreDomaine ssi tous les éléments de this sont dans autreDomaine
        return autreDomaine.valeursAutorisees.containsAll(this.valeursAutorisees);
    }

    public Set<String> getValeursAutorisees() {
        return Collections.unmodifiableSet(valeursAutorisees);
    }

    @Override
    public String toString() {
        return "{" + String.join(", ", valeursAutorisees) + "}";
    }
}
