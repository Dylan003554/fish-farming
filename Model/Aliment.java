package Model;

import java.util.HashMap;
import java.util.Map;

public class Aliment {
    private int id;
    private String nomAliment;
    private Double prixParKilos;
    // Map de nutrimentId -> taux (en %)
    private Map<Integer, Double> tauxNutriments = new HashMap<>();

    public Aliment(String nomAliment, Double prixParKilos) {
        this.nomAliment = nomAliment;
        this.prixParKilos = prixParKilos;
    }

    public Aliment(int id, String nomAliment, Double prixParKilos) {
        this.id = id;
        this.nomAliment = nomAliment;
        this.prixParKilos = prixParKilos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomAliment() {
        return nomAliment;
    }

    public void setNomAliment(String nomAliment) {
        this.nomAliment = nomAliment;
    }

    public Double getPrixParKilos() {
        return prixParKilos;
    }

    public void setPrixParKilos(Double prixParKilos) {
        this.prixParKilos = prixParKilos;
    }

    public Map<Integer, Double> getTauxNutriments() {
        return tauxNutriments;
    }

    public void setTauxNutriments(Map<Integer, Double> tauxNutriments) {
        this.tauxNutriments = tauxNutriments;
    }

    /**
     * Retourne le taux (%) d'un nutriment donné dans cet aliment.
     */
    public Double getTauxParNutriment(int nutrimentId) {
        return tauxNutriments.getOrDefault(nutrimentId, 0.0);
    }
}
