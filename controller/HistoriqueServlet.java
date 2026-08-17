package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DAO.DoboDAO;
import DAO.DoboSakafoDAO;
import DAO.DoboPoissonDAO;
import DAO.PoissonDAO;
import DAO.SakafoDAO;
import Model.Dobo;
import Model.Poisson;
import Model.Race;
import Model.Sakafo;

/**
 * Servlet pour consulter la situation des poissons à une date donnée.
 */
public class HistoriqueServlet extends HttpServlet {
    private DoboDAO doboDAO;
    private DoboPoissonDAO doboPoissonDAO;
    private DoboSakafoDAO doboSakafoDAO;
    private PoissonDAO poissonDAO;
    private SakafoDAO sakafoDAO;

    @Override
    public void init() throws ServletException {
        doboDAO = new DoboDAO();
        doboPoissonDAO = new DoboPoissonDAO();
        doboSakafoDAO = new DoboSakafoDAO();
        poissonDAO = new PoissonDAO();
        sakafoDAO = new SakafoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<Dobo> dobos = doboDAO.getAll();
        request.setAttribute("dobos", dobos);
        
        request.getRequestDispatcher("/view/historique.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            String dateStr = request.getParameter("date");
            int doboId = Integer.parseInt(request.getParameter("doboId"));
            
            if (dateStr == null || dateStr.isEmpty()) {
                request.setAttribute("error", "Veuillez sélectionner une date");
                doGet(request, response);
                return;
            }
            
            // Convertir la date
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(dateStr);
            // Ajouter 23:59:59 pour inclure toute la journée
            Timestamp dateTime = new Timestamp(date.getTime() + 86399000L);
            
            Dobo dobo = doboDAO.getById(doboId);
            if (dobo == null) {
                request.setAttribute("error", "Dobo non trouvé");
                doGet(request, response);
                return;
            }
            
            // Récupérer les poissons du dobo
            List<Integer> poissonIds = doboPoissonDAO.getPoissonsByDobo(doboId);
            List<Poisson> poissons = new ArrayList<>();
            for (Integer id : poissonIds) {
                Poisson p = poissonDAO.getById(id);
                if (p != null) {
                    poissons.add(p);
                }
            }
            
            // Calculer le poids de chaque poisson à cette date
            List<Map<String, Object>> situation = new ArrayList<>();
            double totalPoids = 0;
            int prets = 0;
            
            // Calcul des dépenses
            double depensePoissons = 0;
            double depenseNourriture = 0;
            
            // Prix d'achat des poissons
            for (Poisson poisson : poissons) {
                depensePoissons += poisson.getRace().getPrixAchat();
            }
            
            // Prix de la nourriture utilisée ce jour
            List<Integer> sakafosDuJour = doboSakafoDAO.getSakafosByDoboAndDate(doboId, new Timestamp(date.getTime()));
            for (Integer sakafoId : sakafosDuJour) {
                Sakafo sakafo = sakafoDAO.getById(sakafoId);
                if (sakafo != null) {
                    // quantite en grammes, prixParKilos, donc diviser par 1000
                    depenseNourriture += (sakafo.getQuantite() / 1000.0) * sakafo.getAliment().getPrixParKilos();
                }
            }
            
            // Recette = poids actuel × prix par kg pour chaque poisson
            double recette = 0;
            
            for (Poisson poisson : poissons) {
                Double poidsActuel = doboSakafoDAO.getPoidsAtDate(poisson.getId(), dateTime);
                Race race = poisson.getRace();
                
                boolean estPret = poidsActuel >= race.getPoidsMax();
                if (estPret) {
                    prets++;
                }
                totalPoids += poidsActuel;
                
                // Recette = poids en kg × prix de vente par kg
                double poidsEnKg = poidsActuel / 1000.0;
                recette += poidsEnKg * race.getPrixVente();
                
                double progression = (poidsActuel / race.getPoidsMax()) * 100;
                
                Map<String, Object> item = new HashMap<>();
                item.put("poisson", poisson);
                item.put("poids", poidsActuel);
                item.put("poidsKg", poidsEnKg);
                item.put("prixVenteKg", race.getPrixVente());
                item.put("recettePoisson", poidsEnKg * race.getPrixVente());
                item.put("progression", Math.min(progression, 100.0));
                item.put("estPret", estPret);
                
                situation.add(item);
            }
            
            double benefice = recette - (depensePoissons + depenseNourriture);
            
            request.setAttribute("dobo", dobo);
            request.setAttribute("date", dateStr);
            request.setAttribute("situation", situation);
            request.setAttribute("totalPoids", String.format("%.2f", totalPoids));
            request.setAttribute("prets", prets);
            request.setAttribute("depensePoissons", String.format("%.2f", depensePoissons));
            request.setAttribute("depenseNourriture", String.format("%.2f", depenseNourriture));
            request.setAttribute("depenseTotal", String.format("%.2f", depensePoissons + depenseNourriture));
            request.setAttribute("recette", String.format("%.2f", recette));
            request.setAttribute("benefice", benefice);
            request.setAttribute("beneficeFormate", String.format("%.2f", benefice));
            request.setAttribute("dobos", doboDAO.getAll());
            
            request.getRequestDispatcher("/view/historique.jsp").forward(request, response);
            
        } catch (Exception e) {
            request.setAttribute("error", "Erreur: " + e.getMessage());
            doGet(request, response);
        }
    }
}
