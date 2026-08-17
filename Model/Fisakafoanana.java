package Model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Modèle représentant l'action de nourrir un Dobo avec des Sakafo.
 * La logique métier est dans FisakafoananaService.
 */
public class Fisakafoanana {
    private int id;
    private Dobo dobo;
    private List<Sakafo> sakafos;
    private LocalDateTime dateNourrissage;

    public Fisakafoanana(Dobo dobo, List<Sakafo> sakafos) {
        this.dobo = dobo;
        this.sakafos = sakafos;
    }

    public Fisakafoanana(Dobo dobo, List<Sakafo> sakafos, LocalDateTime dateNourrissage) {
        this.dobo = dobo;
        this.sakafos = sakafos;
        this.dateNourrissage = dateNourrissage;
    }

    public Fisakafoanana(int id, Dobo dobo, List<Sakafo> sakafos) {
        this.id = id;
        this.dobo = dobo;
        this.sakafos = sakafos;
    }

    public Fisakafoanana(int id, Dobo dobo, List<Sakafo> sakafos, LocalDateTime dateNourrissage) {
        this.id = id;
        this.dobo = dobo;
        this.sakafos = sakafos;
        this.dateNourrissage = dateNourrissage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Dobo getDobo() {
        return dobo;
    }

    public void setDobo(Dobo dobo) {
        this.dobo = dobo;
    }

    public List<Sakafo> getSakafos() {
        return sakafos;
    }

    public void setSakafos(List<Sakafo> sakafos) {
        this.sakafos = sakafos;
    }

    public LocalDateTime getDateNourrissage() {
        return dateNourrissage;
    }

    public void setDateNourrissage(LocalDateTime dateNourrissage) {
        this.dateNourrissage = dateNourrissage;
    }
}
