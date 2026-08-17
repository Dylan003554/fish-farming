package Model;

public class Nutriment {
    private int id;
    private String nutrimentNom;

    public Nutriment(String nutrimentNom) {
        this.nutrimentNom = nutrimentNom;
    }

    public Nutriment(int id, String nutrimentNom) {
        this.id = id;
        this.nutrimentNom = nutrimentNom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNutrimentNom() {
        return nutrimentNom;
    }

    public void setNutrimentNom(String nutrimentNom) {
        this.nutrimentNom = nutrimentNom;
    }
}
