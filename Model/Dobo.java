package Model;
import java.util.List;

public class Dobo {
    private int id;
    private String nomDobo;
    private List<Poisson> poissons;
    private int tailleMax = 15; // Capacité maximale du bassin (par défaut 15)

    public Dobo(List<Poisson> poissons) {
        this.poissons = poissons;
    }

    public Dobo(int id, String nomDobo, List<Poisson> poissons) {
        this.id = id;
        this.nomDobo = nomDobo;
        this.poissons = poissons;
    }

    public Dobo(int id, String nomDobo, List<Poisson> poissons, int tailleMax) {
        this.id = id;
        this.nomDobo = nomDobo;
        this.poissons = poissons;
        this.tailleMax = tailleMax;
    }

    public int getTailleMax() {
        return tailleMax;
    }

    public void setTailleMax(int tailleMax) {
        this.tailleMax = tailleMax;
    }

    /**
     * Vérifie si le bassin a de la place pour accueillir plus de poissons.
     * @return true si le nombre de poissons < tailleMax
     */
    public boolean aDelaPlace() {
        return poissons == null || poissons.size() < tailleMax;
    }

    /**
     * Retourne le nombre de places disponibles dans le bassin.
     * @return nombre de places restantes
     */
    public int getPlacesDisponibles() {
        if (poissons == null) return tailleMax;
        return tailleMax - poissons.size();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomDobo() {
        return nomDobo;
    }

    public void setNomDobo(String nomDobo) {
        this.nomDobo = nomDobo;
    }

    public List<Poisson> getPoissons() {
        return poissons;
    }

    public void setPoissons(List<Poisson> poissons) {
        this.poissons = poissons;
    }
}
