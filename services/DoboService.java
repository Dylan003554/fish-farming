package services;

import DAO.DoboDAO;
import DAO.DoboPoissonDAO;
import DAO.PoissonDAO;
import DAO.DoboSakafoDAO;
import DAO.SeuilDAO;
import Model.Dobo;
import Model.Poisson;
import Model.Seuil;

import java.util.ArrayList;
import java.util.List;

/**
 * Service pour gérer les opérations sur les Dobos (bassins).
 */
public class DoboService {
    private DoboDAO doboDAO;
    private DoboPoissonDAO doboPoissonDAO;
    private PoissonDAO poissonDAO;
    private DoboSakafoDAO doboSakafoDAO;
    private SeuilDAO seuilDAO;

    public DoboService() {
        this.doboDAO = new DoboDAO();
        this.doboPoissonDAO = new DoboPoissonDAO();
        this.poissonDAO = new PoissonDAO();
        this.doboSakafoDAO = new DoboSakafoDAO();
        this.seuilDAO = new SeuilDAO();
    }

    /**
     * Crée un nouveau Dobo.
     * 
     * @param dobo Le Dobo à créer
     * @return L'id du Dobo créé
     */
    public int creerDobo(Dobo dobo) {
        return doboDAO.insert(dobo);
    }

    /**
     * Récupère un Dobo par son id avec ses poissons.
     * 
     * @param id L'id du Dobo
     * @return Le Dobo avec ses poissons
     */
    public Dobo getDoboById(int id) {
        return doboDAO.getById(id);
    }

    /**
     * Récupère tous les Dobos.
     * 
     * @return Liste de tous les Dobos
     */
    public List<Dobo> getAllDobos() {
        return doboDAO.getAll();
    }

    /**
     * Ajoute un poisson dans un Dobo.
     * 
     * @param doboId L'id du Dobo
     * @param poissonId L'id du poisson
     */
    public void ajouterPoissonDansDobo(int doboId, int poissonId) {
        doboPoissonDAO.insert(doboId, poissonId);
        System.out.println("Poisson " + poissonId + " ajouté au Dobo " + doboId);
    }

    /**
     * Retire un poisson d'un Dobo (pour vente par exemple).
     * 
     * @param doboPoissonId L'id de la relation Dobo_Poisson
     */
    public void retirerPoissonDuDobo(int doboPoissonId) {
        doboPoissonDAO.delete(doboPoissonId);
    }

    /**
     * Récupère le nombre de poissons dans un Dobo.
     * 
     * @param doboId L'id du Dobo
     * @return Le nombre de poissons
     */
    public int getNombrePoissons(int doboId) {
        return doboPoissonDAO.getPoissonsByDobo(doboId).size();
    }

    /**
     * Récupère les poissons d'un Dobo avec leur poids actuel.
     * 
     * @param doboId L'id du Dobo
     * @return Liste des poissons avec poids mis à jour
     */
    public List<Poisson> getPoissonsAvecPoids(int doboId) {
        Dobo dobo = doboDAO.getById(doboId);
        if (dobo == null) {
            return new ArrayList<>();
        }
        
        List<Poisson> poissons = dobo.getPoissons();
        for (Poisson poisson : poissons) {
            Double poidsActuel = doboSakafoDAO.getPoidsActuel(poisson.getId());
            poisson.setPoidsActuel(poidsActuel);
        }
        return poissons;
    }

    /**
     * Affiche les statistiques d'un Dobo.
     * 
     * @param doboId L'id du Dobo
     */
    public void afficherStatistiques(int doboId) {
        Dobo dobo = doboDAO.getById(doboId);
        if (dobo == null) {
            System.out.println("Dobo non trouvé");
            return;
        }

        System.out.println("=== STATISTIQUES DU DOBO: " + dobo.getNomDobo() + " ===");
        System.out.println("Nombre de poissons: " + dobo.getPoissons().size());
        
        Double poidsTotal = 0.0;
        int pretsPourVente = 0;
        
        for (Poisson poisson : dobo.getPoissons()) {
            Double poids = doboSakafoDAO.getPoidsActuel(poisson.getId());
            poidsTotal += poids;
            
            if (poids >= poisson.getRace().getPoidsMax()) {
                pretsPourVente++;
            }
            
            System.out.println("  - " + poisson.getNom() + " (" + poisson.getRace().getNom() + "): " 
                + poids + "g / " + poisson.getRace().getPoidsMax() + "g");
        }
        
        System.out.println("Poids total: " + poidsTotal + "g");
        System.out.println("Prêts pour vente: " + pretsPourVente);
    }

    /**
     * Récupère le seuil de poids actuel.
     * @return Le poids seuil en grammes
     */
    public Double getSeuil() {
        return seuilDAO.getPoidsSeuil();
    }

    /**
     * Récupère les poissons qui ont atteint le seuil de poids ET qui n'ont pas encore été déplacés.
     * Les poissons déjà déplacés (estDeplace = true) sont exclus.
     * @param doboId L'ID du bassin
     * @return Liste des poissons ayant dépassé le seuil et non déplacés
     */
    public List<Poisson> getPoissonsAuSeuil(int doboId) {
        List<Poisson> poissonsAuSeuil = new ArrayList<>();
        Double seuil = seuilDAO.getPoidsSeuil();
        
        List<Poisson> poissons = getPoissonsAvecPoids(doboId);
        for (Poisson poisson : poissons) {
            // Exclure les poissons déjà déplacés
            if (poisson.getEstDeplace() != null && poisson.getEstDeplace()) {
                continue;
            }
            if (poisson.getPoidsActuel() != null && poisson.getPoidsActuel() >= seuil) {
                poissonsAuSeuil.add(poisson);
            }
        }
        return poissonsAuSeuil;
    }

    /**
     * Déplace les poissons ayant atteint le seuil vers un autre bassin.
     * - Un poisson déjà déplacé ne peut plus être re-déplacé
     * - On ne déplace que vers des bassins vides ou ne contenant que des poissons déplacés
     * - Sinon on crée un nouveau bassin avec tailleMax = 15
     * 
     * @param doboIdSource L'ID du bassin source
     * @return Un message décrivant l'action effectuée
     */
    public String deplacerPoissonsAuSeuil(int doboIdSource) {
        List<Poisson> poissonsADeplacer = getPoissonsAuSeuil(doboIdSource);
        
        if (poissonsADeplacer.isEmpty()) {
            return "Aucun poisson à déplacer (aucun n'a atteint le seuil ou tous ont déjà été déplacés)";
        }

        StringBuilder resultat = new StringBuilder();
        int nombreDeplaces = 0;
        
        for (Poisson poisson : poissonsADeplacer) {
            // Trouver un bassin avec de la place (vide ou que des poissons déplacés)
            Dobo bassinDestination = doboDAO.findBassinAvecPlace(doboIdSource);
            
            if (bassinDestination == null) {
                // Créer un nouveau bassin
                int nouveauBassinId = doboDAO.creerBassinPourDeplacement(
                    "Bassin déplacement " + System.currentTimeMillis() % 10000);
                bassinDestination = doboDAO.getById(nouveauBassinId);
                resultat.append("Nouveau bassin créé: ").append(bassinDestination.getNomDobo()).append("\n");
            }
            
            // Vérifier que le bassin a encore de la place
            if (bassinDestination.aDelaPlace()) {
                // Déplacer le poisson
                doboPoissonDAO.deplacerPoisson(poisson.getId(), bassinDestination.getId());
                
                // Marquer le poisson comme déplacé pour éviter les va-et-vient
                poissonDAO.marquerCommeDeplace(poisson.getId());
                
                nombreDeplaces++;
                resultat.append("Poisson '").append(poisson.getNom())
                        .append("' (").append(poisson.getPoidsActuel()).append("g) déplacé vers ")
                        .append(bassinDestination.getNomDobo()).append("\n");
            }
        }
        
        resultat.append("\nTotal: ").append(nombreDeplaces).append(" poisson(s) déplacé(s)");
        return resultat.toString();
    }

    /**
     * Vérifie si un bassin peut accueillir plus de poissons.
     * @param doboId L'ID du bassin
     * @return true si le bassin a de la place
     */
    public boolean bassinADelaPlace(int doboId) {
        Dobo dobo = doboDAO.getById(doboId);
        return dobo != null && dobo.aDelaPlace();
    }

    /**
     * Compte le nombre de poissons ayant atteint le seuil dans un bassin.
     * @param doboId L'ID du bassin
     * @return Le nombre de poissons au seuil
     */
    public int compterPoissonsAuSeuil(int doboId) {
        return getPoissonsAuSeuil(doboId).size();
    }
}
