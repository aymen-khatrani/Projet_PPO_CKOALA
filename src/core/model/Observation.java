package core.model;

import java.util.HashMap;
import java.util.Map;

public class Observation {

    private Map<String, Object> valeurs;
    private Categorie categorie;

    public Observation() {
        this.valeurs = new HashMap<>();
    }

    public Observation(Categorie categorie) {
        this.categorie = categorie;
        this.valeurs = new HashMap<>();
    }

    public Categorie getCategorie() {
        return this.categorie;  
    }

    /**
     * Récupère la valeur donnée par l'utilisateur pour une caractéristique.
     *
     * @param nomCarac Nom de la caractéristique
     * @return Valeur correspondante ou null si non définie
     */
    public Object getValeur(String nomCarac) {
        return valeurs.get(nomCarac);
    }

    /**
     * Ajoute une valeur associée à une caractéristique.
     *
     * @param nomCarac Nom de la caractéristique
     * @param valeur   Valeur fournie par l'utilisateur
     */
    public void ajouterValeur(String nomCarac, Object valeur) {
        valeurs.put(nomCarac, valeur);
    }
}
