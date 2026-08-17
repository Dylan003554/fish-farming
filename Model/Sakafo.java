package Model;

import java.util.HashMap;
import java.util.Map;

public class Sakafo {
    private int id;
    private Aliment aliment;
    private Double quantite;
    // Map nutrimentId -> quantité en grammes de ce nutriment dans ce sakafo
    private Map<Integer, Double> quantitesParNutriment = new HashMap<>();

    public Sakafo(Aliment aliment, Double quantite) {
        this.aliment = aliment;
        this.quantite = quantite;
        calculerQuantitesNutriments();
    }

    public Sakafo(int id, Aliment aliment, Double quantite) {
        this.id = id;
        this.aliment = aliment;
        this.quantite = quantite;
        calculerQuantitesNutriments();
    }

    /**
     * Pour chaque nutriment de l'aliment, calcule la quantité en grammes :
     * quantite * taux / 100
     */
    private void calculerQuantitesNutriments() {
        quantitesParNutriment.clear();
        for (Map.Entry<Integer, Double> entry : aliment.getTauxNutriments().entrySet()) {
            int nutrimentId = entry.getKey();
            Double taux = entry.getValue();
            quantitesParNutriment.put(nutrimentId, quantite * taux / 100);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Aliment getAliment() {
        return aliment;
    }

    public void setAliment(Aliment aliment) {
        this.aliment = aliment;
    }

    public Double getQuantite() {
        return quantite;
    }

    public void setQuantite(Double quantite) {
        this.quantite = quantite;
    }

    public Map<Integer, Double> getQuantitesParNutriment() {
        return quantitesParNutriment;
    }

    /**
     * Retourne la quantité en grammes d'un nutriment donné dans ce sakafo.
     */
    public Double getQuantiteParNutriment(int nutrimentId) {
        return quantitesParNutriment.getOrDefault(nutrimentId, 0.0);
    }
}
