package services;

import DAO.DoboSakafoDAO;
import DAO.DoboPoissonDAO;
import DAO.PoissonDAO;
import Model.Dobo;
import Model.Fisakafoanana;
import Model.Poisson;
import Model.Race;
import Model.RaceNutriment;
import Model.Sakafo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FisakafoananaService {
    private DoboSakafoDAO doboSakafoDAO;
    private PoissonDAO poissonDAO;

    public FisakafoananaService() {
        this.doboSakafoDAO = new DoboSakafoDAO();
        this.poissonDAO = new PoissonDAO();
    }

    public Map<Poisson, Double> nourrir(Fisakafoanana fisakafoanana) {
        Dobo dobo = fisakafoanana.getDobo();
        List<Sakafo> sakafos = fisakafoanana.getSakafos();
        List<Poisson> poissons = dobo.getPoissons();
        LocalDateTime dateNourrissage = fisakafoanana.getDateNourrissage();
        double poidsTotaleDeTousLesPoissons = poissonDAO.getPoidsTotalDansBassin(dobo.getId());

        //sujet ako
        //reste a faire
        //apres boucle pour avoir le poid total des poissons
        //chaque poisson mange par rapport a sond poids 
        //exemple de simulation : dobo 1 (poisson1 100g , poisson2 300g)
        //poidsTotaleDeTousLesPoissons et de 400g du coup pour chaque nutriment le poisson1 mange 25% et le poisson2 mange 75%


        if (poissons == null || poissons.isEmpty()) {
            System.out.println("Aucun poisson dans ce Dobo");
            return new HashMap<>();
        }

        // Calculer la quantité totale par nutriment (tous sakafos combinés)
        Map<Integer, Double> totalParNutriment = new HashMap<>();
        for (Sakafo sakafo : sakafos) {
            for (Map.Entry<Integer, Double> entry : sakafo.getQuantitesParNutriment().entrySet()) {
                totalParNutriment.merge(entry.getKey(), entry.getValue(), Double::sum);
            }
        }

        // Diviser par le nombre de poissons
        // Map<Integer, Double> parPoisson = new HashMap<>();
        // for (Map.Entry<Integer, Double> entry : totalParNutriment.entrySet()) {
        //     parPoisson.put(entry.getKey(), entry.getValue() / poissons.size());
        // }

        System.out.println("=== NOURRISSAGE DU DOBO: " + dobo.getNomDobo() + " ===");
        System.out.println("Nombre de poissons: " + poissons.size());
        for (Map.Entry<Integer, Double> entry : totalParNutriment.entrySet()) {
            System.out.println("Total nutriment " + entry.getKey() + ": " + entry.getValue() + "g");
        }
        System.out.println("---");

        Map<Poisson, Double> resultats = new HashMap<>();

        // Pour chaque poisson, calculer le gain de poids
        for (Poisson poisson : poissons) {
            Double poidsAvant = getPoidsActuel(poisson);
            Double poidsGagne = calculerGainPoids(poisson, totalParNutriment, poidsTotaleDeTousLesPoissons);
            Double poidsApres = poidsAvant + poidsGagne;

            // Vérifier le poids max
            Double poidsMax = poisson.getRace().getPoidsMax();
            if (poidsApres > poidsMax) {
                poidsApres = poidsMax;
                poidsGagne = poidsApres - poidsAvant;
            }

            // Enregistrer dans Dobo_Sakafo pour chaque Sakafo utilisé
            for (Sakafo sakafo : sakafos) {
                doboSakafoDAO.insert(
                    dobo.getId(),
                    sakafo.getId(),
                    poisson.getId(),
                    poidsAvant,
                    poidsApres,
                    dateNourrissage
                );
            }

            resultats.put(poisson, poidsGagne);

            System.out.println("Poisson " + poisson.getNom() + " (" + poisson.getRace().getNom() + ")");
            System.out.println("   Poids avant: " + poidsAvant + "g");
            System.out.println("   Poids gagne: " + poidsGagne + "g");
            System.out.println("   Poids apres: " + poidsApres + "g");
            System.out.println("   Poids max: " + poidsMax + "g");
        }

        return resultats;
    }

    /**
     * Nouvelle formule généralisée :
     * Pour chaque nutriment de la race, on calcule le ratio = quantitéReçue / besoin.
     * Puis poidsGagné = (somme des ratios / nombre de nutriments) * capacitéAugmentation.
     *
     * Exemple: 3 nutriments (protéines:5g, glucides:10g, calcium:10g), capacité=15g
     * Le poisson reçoit 5g protéines, 0g glucides, 0g calcium
     * ratios: 5/5=1, 0/10=0, 0/10=0 → (1+0+0)/3 * 15 = 5g
     */
    public Double calculerGainPoids(Poisson poisson, Map<Integer, Double> nutrimentsRecus, double poidsTotaleDeTousLesPoissons) {
        Race race = poisson.getRace();
        List<RaceNutriment> raceNutriments = race.getNutriments();
        
        if (raceNutriments == null || raceNutriments.isEmpty()) {
            return 0.0;
        }

        int nbNutriments = raceNutriments.size();
        Double sommeRatios = 0.0;

        for (RaceNutriment rn : raceNutriments) {
            int nutrimentId = rn.getNutriment().getId();
            Double besoin = rn.getQuantite();
            Double recu = nutrimentsRecus.getOrDefault(nutrimentId, 0.0);
            recu = recu * (poisson.getPoidsActuel() / poidsTotaleDeTousLesPoissons);
            
            if (besoin > 0) {
                Double ratio = recu / besoin;
                sommeRatios += ratio;
            }
        }

        Double poidsGagne = (sommeRatios / nbNutriments) * race.getCapaciteAugmentation();
        return poidsGagne;
    }

    public Double getPoidsActuel(Poisson poisson) {
        Double poidsFromHistory = doboSakafoDAO.getPoidsActuel(poisson.getId());
        // Si 0.0 (jamais nourri), utiliser le poids initial du poisson
        if (poidsFromHistory == 0.0 && poisson.getPoidsActuel() != null) {
            return poisson.getPoidsActuel();
        }
        return poidsFromHistory;
    }

    public boolean estPretPourVente(Poisson poisson) {
        Double poidsActuel = getPoidsActuel(poisson);
        Double poidsMax = poisson.getRace().getPoidsMax();
        return poidsActuel >= poidsMax;
    }

    public List<Poisson> getPoissonsPretsPourVente(Dobo dobo) {
        List<Poisson> prets = new ArrayList<>();
        for (Poisson poisson : dobo.getPoissons()) {
            if (estPretPourVente(poisson)) {
                prets.add(poisson);
            }
        }
        return prets;
    }

    public Double calculerPrixVenteTotal(Dobo dobo) {
        Double total = 0.0;
        for (Poisson poisson : getPoissonsPretsPourVente(dobo)) {
            total += poisson.getRace().getPrixVente();
        }
        return total;
    }
}
