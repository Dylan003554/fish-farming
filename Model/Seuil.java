package Model;

/**
 * Modèle représentant le seuil de poids global pour le déplacement des poissons.
 * Ce seuil s'applique à tous les poissons, peu importe leur race.
 */
public class Seuil {
    private int id;
    private Double poidsSeuil;
    private String description;

    public Seuil() {
    }

    public Seuil(int id, Double poidsSeuil, String description) {
        this.id = id;
        this.poidsSeuil = poidsSeuil;
        this.description = description;
    }

    public Seuil(Double poidsSeuil, String description) {
        this.poidsSeuil = poidsSeuil;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Double getPoidsSeuil() {
        return poidsSeuil;
    }

    public void setPoidsSeuil(Double poidsSeuil) {
        this.poidsSeuil = poidsSeuil;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
