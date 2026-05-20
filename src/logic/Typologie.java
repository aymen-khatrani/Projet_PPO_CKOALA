package logic;

import core.model.Categorie;
import java.util.*;

/**
 * Représente une typologie, c'est-à-dire un ensemble de catégories organisées hiérarchiquement.
 * La typologie permet de gérer les catégories et leurs caractéristiques.
 */

public class Typologie { 
    
     private Map<String, Categorie> categories;
     private List<Categorie> categoriesRacines = new ArrayList<>();

     
     public Typologie() {
          this.categories = new HashMap<>();
     }
     
     public void ajouterCategorie(Categorie categorie) {
          if (categorie == null) {
                throw new IllegalArgumentException("La catégorie ne peut pas être null");
          }
          categories.put(categorie.getNom(), categorie);
     }
     
     public Categorie getCategorie(String nom) {
          return categories.get(nom);
     }

     public Map<String, Categorie> getCategories() {
          return categories;
     }

     public List<Categorie> getCategoriesRacines() {
          List<Categorie> racines = new ArrayList<>();
          for (Categorie c : categories.values()) {
               if (c.getParent() == null) {
                    racines.add(c);
               }
          }
          return racines;
     }       
}
