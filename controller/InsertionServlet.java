package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import DAO.RaceDAO;
import DAO.PoissonDAO;
import DAO.DoboDAO;
import DAO.DoboPoissonDAO;
import DAO.AlimentDAO;
import DAO.SakafoDAO;
import DAO.NutrimentDAO;
import DAO.RaceNutrimentDAO;
import Model.Race;
import Model.Poisson;
import Model.Dobo;
import Model.Aliment;
import Model.Sakafo;
import Model.Nutriment;
import Model.RaceNutriment;

/**
 * Servlet pour gérer les insertions (Race, Poisson, Dobo, Aliment, Sakafo).
 */
public class InsertionServlet extends HttpServlet {
    private RaceDAO raceDAO;
    private PoissonDAO poissonDAO;
    private DoboDAO doboDAO;
    private DoboPoissonDAO doboPoissonDAO;
    private AlimentDAO alimentDAO;
    private SakafoDAO sakafoDAO;
    private NutrimentDAO nutrimentDAO;

    @Override
    public void init() throws ServletException {
        raceDAO = new RaceDAO();
        poissonDAO = new PoissonDAO();
        doboDAO = new DoboDAO();
        doboPoissonDAO = new DoboPoissonDAO();
        alimentDAO = new AlimentDAO();
        sakafoDAO = new SakafoDAO();
        nutrimentDAO = new NutrimentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Charger les données pour les listes déroulantes
        List<Race> races = raceDAO.getAll();
        List<Poisson> poissons = poissonDAO.getAll();
        List<Dobo> dobos = doboDAO.getAll();
        List<Aliment> aliments = alimentDAO.getAll();
        List<Nutriment> nutriments = nutrimentDAO.getAll();

        request.setAttribute("races", races);
        request.setAttribute("poissons", poissons);
        request.setAttribute("dobos", dobos);
        request.setAttribute("aliments", aliments);
        request.setAttribute("nutriments", nutriments);

        request.getRequestDispatcher("/view/insertion.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        String message = "";
        String messageType = "success";

        try {
            switch (action) {
                case "addRace":
                    message = addRace(request);
                    break;
                case "addPoisson":
                    message = addPoisson(request);
                    break;
                case "addDobo":
                    message = addDobo(request);
                    break;
                case "addPoissonToDobo":
                    message = addPoissonToDobo(request);
                    break;
                case "addAliment":
                    message = addAliment(request);
                    break;
                case "addSakafo":
                    message = addSakafo(request);
                    break;
                case "addNutriment":
                    message = addNutriment(request);
                    break;
                default:
                    message = "Action non reconnue";
                    messageType = "error";
            }
        } catch (Exception e) {
            message = "Erreur: " + e.getMessage();
            messageType = "error";
            e.printStackTrace();
        }

        request.setAttribute("message", message);
        request.setAttribute("messageType", messageType);
        doGet(request, response);
    }

    private String addRace(HttpServletRequest request) {
        String nom = request.getParameter("nomRace");
        Double prixAchat = Double.parseDouble(request.getParameter("prixAchat"));
        Double prixVente = Double.parseDouble(request.getParameter("prixVente"));
        Double poidsMax = Double.parseDouble(request.getParameter("poidsMax"));
        Double capaciteAugmentation = Double.parseDouble(request.getParameter("capaciteAugmentation"));

        Race race = new Race(nom, prixAchat, prixVente, poidsMax, capaciteAugmentation);

        // Récupérer les nutriments dynamiques
        List<Nutriment> allNutriments = nutrimentDAO.getAll();
        List<RaceNutriment> raceNutriments = new java.util.ArrayList<>();
        for (Nutriment n : allNutriments) {
            String paramName = "besoinNutriment_" + n.getId();
            String value = request.getParameter(paramName);
            if (value != null && !value.isEmpty()) {
                Double quantite = Double.parseDouble(value);
                if (quantite > 0) {
                    raceNutriments.add(new RaceNutriment(0, n, quantite));
                }
            }
        }
        race.setNutriments(raceNutriments);

        raceDAO.insert(race);
        return "Race '" + nom + "' ajoutée avec succès!";
    }

    private String addPoisson(HttpServletRequest request) {
        String nom = request.getParameter("nomPoisson");
        int raceId = Integer.parseInt(request.getParameter("raceId"));
        Double poidsDepart = Double.parseDouble(request.getParameter("poidsDepart"));
        
        Race race = raceDAO.getById(raceId);
        if (race == null) {
            throw new RuntimeException("Race non trouvée");
        }
        
        Poisson poisson = new Poisson(race, nom);
        poisson.setPoidsDepart(poidsDepart);
        poisson.setPoidsActuel(poidsDepart);
        poissonDAO.insert(poisson);
        return "Poisson '" + nom + "' (" + poidsDepart + "g) ajouté avec succès!";
    }

    private String addDobo(HttpServletRequest request) {
        String nom = request.getParameter("nomDobo");
        
        Dobo dobo = new Dobo(null);
        dobo.setNomDobo(nom);
        int id = doboDAO.insert(dobo);
        return "Dobo '" + nom + "' créé avec l'ID: " + id;
    }

    private String addPoissonToDobo(HttpServletRequest request) {
        int doboId = Integer.parseInt(request.getParameter("doboIdForPoisson"));
        int poissonId = Integer.parseInt(request.getParameter("poissonIdForDobo"));
        
        doboPoissonDAO.insert(doboId, poissonId);
        return "Poisson ajouté au Dobo avec succès!";
    }

    private String addAliment(HttpServletRequest request) throws Exception {
        String nom = request.getParameter("nomAliment");
        Double prixParKilo = Double.parseDouble(request.getParameter("prixParKilo"));

        Aliment aliment = new Aliment(nom, prixParKilo);

        // Récupérer les taux de nutriments dynamiques
        List<Nutriment> allNutriments = nutrimentDAO.getAll();
        java.util.Map<Integer, Double> tauxMap = new java.util.HashMap<>();
        for (Nutriment n : allNutriments) {
            String paramName = "tauxNutriment_" + n.getId();
            String value = request.getParameter(paramName);
            if (value != null && !value.isEmpty()) {
                Double taux = Double.parseDouble(value);
                if (taux > 0) {
                    tauxMap.put(n.getId(), taux);
                }
            }
        }
        aliment.setTauxNutriments(tauxMap);

        alimentDAO.insert(aliment);
        return "Aliment '" + nom + "' ajouté avec succès!";
    }

    private String addNutriment(HttpServletRequest request) {
        String nom = request.getParameter("nutrimentNom");
        Nutriment nutriment = new Nutriment(nom);
        int id = nutrimentDAO.insert(nutriment);
        return "Nutriment '" + nom + "' ajouté avec l'ID: " + id;
    }

    private String addSakafo(HttpServletRequest request) {
        int alimentId = Integer.parseInt(request.getParameter("alimentId"));
        Double quantite = Double.parseDouble(request.getParameter("quantiteSakafo"));
        
        Aliment aliment = alimentDAO.getById(alimentId);
        if (aliment == null) {
            throw new RuntimeException("Aliment non trouvé");
        }
        
        Sakafo sakafo = new Sakafo(aliment, quantite);
        int id = sakafoDAO.insert(sakafo);
        return "Sakafo créé avec l'ID: " + id + " (" + quantite + "g de " + aliment.getNomAliment() + ")";
    }
}
