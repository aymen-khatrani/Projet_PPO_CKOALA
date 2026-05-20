package core.model.domaine;

/**
 * Représente un domaine de valeurs numériques sous forme d'intervalle fermé [min, max].
 * Exemple : taille dans [5.0, 50.0]
 */
public class DomaineIntervalle implements Domaine {

    private final double borneInferieure;
    private final double borneSuperieure;

    /**
     * Crée un domaine intervalle [borneInferieure, borneSuperieure].
     *
     * @param borneInferieure borne inférieure de l'intervalle
     * @param borneSuperieure borne supérieure de l'intervalle
     * @throws IllegalArgumentException si borneInferieure > borneSuperieure
     */
    public DomaineIntervalle(double borneInferieure, double borneSuperieure) {
        if (borneInferieure > borneSuperieure) {
            throw new IllegalArgumentException(
                "La borne inférieure doit être inférieure ou égale à la borne supérieure."
            );
        }
        this.borneInferieure = borneInferieure;
        this.borneSuperieure = borneSuperieure;
    }

    @Override
    public boolean contient(Object valeur) {
        if (!(valeur instanceof Number)) {
            return false;
        }

        double val = ((Number) valeur).doubleValue();
        return val >= borneInferieure && val <= borneSuperieure;
    }

    @Override
    public boolean estInclusDans(Domaine domaineMere) {
        if (!(domaineMere instanceof DomaineIntervalle)) {
            return false;
        }

        DomaineIntervalle autreDomaine = (DomaineIntervalle) domaineMere;

        // [a, b] ⊆ [c, d] ssi a >= c et b <= d
        return this.borneInferieure >= autreDomaine.borneInferieure
            && this.borneSuperieure <= autreDomaine.borneSuperieure;
    }

    public double getBorneInferieure() {
        return borneInferieure;
    }

    public double getBorneSuperieure() {
        return borneSuperieure;
    }

    @Override
    public String toString() {
        return "[" + borneInferieure + ", " + borneSuperieure + "]";
    }
}
