package services;

import java.util.ArrayList;
import java.util.List;

import DAO.DoboSakafoDAO;
import DAO.PoissonDAO;
import Model.Poisson;

/**
 * Service pour gérer les opérations sur les Poissons.
 */
public class PoissonService {
    private PoissonDAO poissonDAO;
    private DoboSakafoDAO doboSakafoDAO;

    public PoissonService() {
        this.poissonDAO = new PoissonDAO();
        this.doboSakafoDAO = new DoboSakafoDAO();
    }

    /**
     * Récupère les poissons non rassasiés.
     * 
     * @param poissons Liste de poissons à filtrer
     * @return Liste des poissons non rassasiés
     */
    public List<Poisson> getPoissonNotRassasie(List<Poisson> poissons) {
        return poissons.stream()
                .filter(poisson -> !poisson.getEstRassasie())
                .toList();
    }

    /**
     * Récupère tous les poissons.
     * 
     * @return Liste de tous les poissons
     */
    public List<Poisson> getAllPoissons() {
        return poissonDAO.getAll();
    }

    /**
     * Récupère un poisson par son id.
     * 
     * @param id L'id du poisson
     * @return Le poisson
     */
    public Poisson getPoissonById(int id) {
        return poissonDAO.getById(id);
    }

    /**
     * Crée un nouveau poisson.
     * 
     * @param poisson Le poisson à créer
     */
    public void creerPoisson(Poisson poisson) {
        poissonDAO.insert(poisson);
    }

    /**
     * Récupère le poids actuel d'un poisson.
     * 
     * @param poissonId L'id du poisson
     * @return Le poids actuel
     */
    public Double getPoidsActuel(int poissonId) {
        return doboSakafoDAO.getPoidsActuel(poissonId);
    }

    /**
     * Vérifie si un poisson est prêt pour la vente (poids >= poidsMax).
     * 
     * @param poisson Le poisson
     * @return true si prêt pour la vente
     */
    public boolean estPretPourVente(Poisson poisson) {
        Double poidsActuel = doboSakafoDAO.getPoidsActuel(poisson.getId());
        return poidsActuel >= poisson.getRace().getPoidsMax();
    }

    /**
     * Récupère tous les poissons prêts pour la vente.
     * 
     * @return Liste des poissons prêts
     */
    public List<Poisson> getPoissonsPretsPourVente() {
        List<Poisson> prets = new ArrayList<>();
        List<Poisson> tous = poissonDAO.getAll();
        
        for (Poisson poisson : tous) {
            if (estPretPourVente(poisson)) {
                prets.add(poisson);
            }
        }
        return prets;
    }

    /**
     * Affiche les informations d'un poisson.
     * 
     * @param poissonId L'id du poisson
     */
    public void afficherInfos(int poissonId) {
        Poisson poisson = poissonDAO.getById(poissonId);
        if (poisson == null) {
            System.out.println("Poisson non trouvé");
            return;
        }

        Double poidsActuel = doboSakafoDAO.getPoidsActuel(poissonId);
        Double poidsMax = poisson.getRace().getPoidsMax();
        Double progression = (poidsActuel / poidsMax) * 100;

        System.out.println("=== POISSON: " + poisson.getNom() + " ===");
        System.out.println("Race: " + poisson.getRace().getNom());
        System.out.println("Poids actuel: " + poidsActuel + "g");
        System.out.println("Poids max: " + poidsMax + "g");
        System.out.println("Progression: " + String.format("%.1f", progression) + "%");
        System.out.println("Prêt pour vente: " + (poidsActuel >= poidsMax ? "OUI ✓" : "NON"));
        System.out.println("Prix de vente: " + poisson.getRace().getPrixVente() + " Ar");
    }
}
