package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import DAO.DoboDAO;
import DAO.SakafoDAO;
import Model.Dobo;
import Model.Fisakafoanana;
import Model.Poisson;
import Model.Sakafo;
import services.FisakafoananaService;

/**
 * Servlet pour gérer le nourrissage des poissons.
 */
public class NourrissageServlet extends HttpServlet {
    private DoboDAO doboDAO;
    private SakafoDAO sakafoDAO;
    private FisakafoananaService fisakafoananaService;

    @Override
    public void init() throws ServletException {
        doboDAO = new DoboDAO();
        sakafoDAO = new SakafoDAO();
        fisakafoananaService = new FisakafoananaService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Récupérer les listes pour les dropdowns
        List<Dobo> dobos = doboDAO.getAll();
        List<Sakafo> sakafos = sakafoDAO.getAll();

        request.setAttribute("dobos", dobos);
        request.setAttribute("sakafos", sakafos);

        // Forward vers la page JSP
        request.getRequestDispatcher("/view/nourrissage.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Récupérer les paramètres
            int doboId = Integer.parseInt(request.getParameter("doboId"));
            String[] sakafoIds = request.getParameterValues("sakafoIds");
            String dateNourrissageStr = request.getParameter("dateNourrissage");

            if (sakafoIds == null || sakafoIds.length == 0) {
                request.setAttribute("error", "Veuillez sélectionner au moins un Sakafo");
                doGet(request, response);
                return;
            }

            // Parser la date
            LocalDateTime dateNourrissage = null;
            if (dateNourrissageStr != null && !dateNourrissageStr.isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                dateNourrissage = LocalDateTime.parse(dateNourrissageStr, formatter);
            } else {
                request.setAttribute("error", "Veuillez sélectionner une date de nourrissage");
                doGet(request, response);
                return;
            }

            // Récupérer le Dobo
            Dobo dobo = doboDAO.getById(doboId);
            if (dobo == null) {
                request.setAttribute("error", "Dobo non trouvé");
                doGet(request, response);
                return;
            }

            System.out.println("DEBUG SERVLET: Dobo ID = " + dobo.getId() + ", Nom = " + dobo.getNomDobo());
            System.out.println("DEBUG SERVLET: Nombre de poissons = " + (dobo.getPoissons() != null ? dobo.getPoissons().size() : "null"));
            if (dobo.getPoissons() != null) {
                for (Poisson p : dobo.getPoissons()) {
                    System.out.println("  - Poisson: " + p.getId() + " - " + p.getNom());
                }
            }

            if (dobo.getPoissons() == null || dobo.getPoissons().isEmpty()) {
                request.setAttribute("error", "Ce Dobo ne contient aucun poisson");
                doGet(request, response);
                return;
            }

            // Récupérer les Sakafos sélectionnés
            List<Sakafo> sakafosSelectionnes = new ArrayList<>();
            for (String id : sakafoIds) {
                Sakafo sakafo = sakafoDAO.getById(Integer.parseInt(id));
                if (sakafo != null) {
                    sakafosSelectionnes.add(sakafo);
                }
            }

            // Créer l'objet Fisakafoanana
            Fisakafoanana fisakafoanana = new Fisakafoanana(dobo, sakafosSelectionnes, dateNourrissage);

            // Nourrir les poissons
            Map<Poisson, Double> resultats = fisakafoananaService.nourrir(fisakafoanana);

            // Préparer les résultats pour l'affichage
            request.setAttribute("success", true);
            request.setAttribute("dobo", dobo);
            request.setAttribute("resultats", resultats);
            request.setAttribute("poissonsPrets", fisakafoananaService.getPoissonsPretsPourVente(dobo));

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Paramètres invalides");
        } catch (Exception e) {
            request.setAttribute("error", "Erreur: " + e.getMessage());
            e.printStackTrace();
        }

        doGet(request, response);
    }
}
