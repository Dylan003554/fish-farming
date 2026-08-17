package Model;

public class Poisson {

    private int id;
    private Race race;
    private String nom;
    private Double poidsDepart;
    private Double poidsActuel;
    private Boolean estRassasie = false;
    private Boolean estDeplace = false; // true si le poisson a déjà été déplacé
    

    public Poisson(Race race, String nom) {
        this.race = race;
        this.nom = nom;
    }

    public Poisson(int id, Race race, String nom) {
        this.id = id;
        this.race = race;
        this.nom = nom;
    }

    

    public Boolean getEstRassasie() {
        return estRassasie;
    }

    public void setEstRassasie(Boolean estRassasie) {
        this.estRassasie = estRassasie;
    }

    public Race getRace() {
        return race;
    }

    public void setRace(Race race) {
        this.race = race;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void calculerPoids(Sakafo s) {
        // La logique de calcul a été déplacée dans FisakafoananaService
        // avec la nouvelle formule basée sur les nutriments dynamiques
    }

    public Double getPoidsDepart() {
        return poidsDepart;
    }

    public void setPoidsDepart(Double poidsDepart) {
        this.poidsDepart = poidsDepart;
    }

    public Double getPoidsActuel() {
        return poidsActuel;
    }

    public void setPoidsActuel(Double poidsActuel) {
        this.poidsActuel = poidsActuel;
    }



    public int getId() {
        return id;
    }



    public void setId(int id) {
        this.id = id;
    }

    public Boolean getEstDeplace() {
        return estDeplace;
    }

    public void setEstDeplace(Boolean estDeplace) {
        this.estDeplace = estDeplace;
    }

}

/*
 * augmentationPoids : 5
 * proteine : 2g
 * glucide : 4g
 * 20
 * 40
 * 
 * 
 * 
 * 
 */
