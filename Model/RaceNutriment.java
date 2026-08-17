package Model;

public class RaceNutriment {
    private int id;
    private int raceId;
    private Nutriment nutriment;
    private Double quantite;

    public RaceNutriment(int raceId, Nutriment nutriment, Double quantite) {
        this.raceId = raceId;
        this.nutriment = nutriment;
        this.quantite = quantite;
    }

    public RaceNutriment(int id, int raceId, Nutriment nutriment, Double quantite) {
        this.id = id;
        this.raceId = raceId;
        this.nutriment = nutriment;
        this.quantite = quantite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRaceId() {
        return raceId;
    }

    public void setRaceId(int raceId) {
        this.raceId = raceId;
    }

    public Nutriment getNutriment() {
        return nutriment;
    }

    public void setNutriment(Nutriment nutriment) {
        this.nutriment = nutriment;
    }

    public Double getQuantite() {
        return quantite;
    }

    public void setQuantite(Double quantite) {
        this.quantite = quantite;
    }
}
