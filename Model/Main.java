package Model;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import DAO.PoissonDAO;
import DAO.RaceDAO;
import services.FisakafoananaService;

public class Main {
    public static void main(String[] args) throws Exception {
        // Créer des nutriments simulés
        Nutriment proteines = new Nutriment(1, "Protéines");
        Nutriment glucides = new Nutriment(2, "Glucides");

        // Créer les races avec nutriments dynamiques
        Race r = new Race(1, "Tilapia", 100.0, 1200.0, 1000.0, 10.0);
        r.getNutriments().add(new RaceNutriment(1, 1, proteines, 5.0));
        r.getNutriments().add(new RaceNutriment(2, 1, glucides, 5.0));

        Race r1 = new Race("Gogo", 100.0, 1200.0, 1000.0, 10.0);
        r1.setId(2);
        r1.getNutriments().add(new RaceNutriment(3, 2, proteines, 5.0));
        r1.getNutriments().add(new RaceNutriment(4, 2, glucides, 5.0));

        Poisson p = new Poisson(1, r, "koto");
        Poisson p2 = new Poisson(r1, "koto1");
        p2.setId(2);

        List<Poisson> listePoisson = List.of(p, p2);

        Dobo dobo1 = new Dobo(1, "Bassin Principal", listePoisson);

        // Créer les aliments avec taux dynamiques
        Aliment a = new Aliment("kakana", 5000.0);
        a.setId(1);
        a.getTauxNutriments().put(proteines.getId(), 50.0);
        a.getTauxNutriments().put(glucides.getId(), 50.0);

        Aliment carotte = new Aliment("carotte", 5000.0);
        carotte.setId(2);
        carotte.getTauxNutriments().put(proteines.getId(), 50.0);
        carotte.getTauxNutriments().put(glucides.getId(), 50.0);

        Sakafo kakana1 = new Sakafo(1, a, 200.0);
        Sakafo kakana2 = new Sakafo(2, carotte, 20.0);

        List<Sakafo> sakafos = new ArrayList<>();
        sakafos.add(kakana1);
        sakafos.add(kakana2);

        // Utiliser le nouveau service
        Fisakafoanana f = new Fisakafoanana(dobo1, sakafos);
        FisakafoananaService service = new FisakafoananaService();
        
        // Nourrir les poissons
        Map<Poisson, Double> resultats = service.nourrir(f);
        
        System.out.println("\n=== RÉSUMÉ ===");
        for (Map.Entry<Poisson, Double> entry : resultats.entrySet()) {
            System.out.println(entry.getKey().getNom() + " a gagné " + entry.getValue() + "g");
        }

        // PoissonDAO poissonDAO = new PoissonDAO();
        // RaceDAO raceDAO = new RaceDAO();
        // raceDAO.insert(r);

        // poissonDAO.insert(p);
    }
}
