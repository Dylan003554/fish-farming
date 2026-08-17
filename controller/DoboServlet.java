package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import DAO.DoboDAO;
import DAO.SeuilDAO;
import Model.Dobo;
import Model.Poisson;
import services.DoboService;

/**
 * Servlet pour gérer les Dobos (bassins).
 */
public class DoboServlet extends HttpServlet {
    private DoboDAO doboDAO;
    private DoboService doboService;
    private SeuilDAO seuilDAO;

    @Override
    public void init() throws ServletException {
        doboDAO = new DoboDAO();
        doboService = new DoboService();
        seuilDAO = new SeuilDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("detail".equals(action)) {
            // Afficher le détail d'un Dobo
            int doboId = Integer.parseInt(request.getParameter("id"));
            Dobo dobo = doboDAO.getById(doboId);
            List<Poisson> poissonsAvecPoids = doboService.getPoissonsAvecPoids(doboId);
            
            // Récupérer le seuil pour l'affichage
            Double seuil = seuilDAO.getPoidsSeuil();
            int nombrePoissonsAuSeuil = doboService.compterPoissonsAuSeuil(doboId);
            
            // Vérifier si un déplacement vient d'être effectué
            String deplacement = request.getParameter("deplacement");
            if ("success".equals(deplacement)) {
                request.setAttribute("messageSuccess", "Déplacement des poissons effectué avec succès!");
            }
            
            request.setAttribute("dobo", dobo);
            request.setAttribute("poissonsAvecPoids", poissonsAvecPoids);
            request.setAttribute("seuil", seuil);
            request.setAttribute("nombrePoissonsAuSeuil", nombrePoissonsAuSeuil);
            request.getRequestDispatcher("/view/dobo-detail.jsp").forward(request, response);
        } else {
            // Afficher la liste des Dobos
            List<Dobo> dobos = doboDAO.getAll();
            request.setAttribute("dobos", dobos);
            request.getRequestDispatcher("/view/dobo-list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("create".equals(action)) {
            String nomDobo = request.getParameter("nomDobo");
            Dobo dobo = new Dobo(null);
            dobo.setNomDobo(nomDobo);
            int id = doboService.creerDobo(dobo);
            request.setAttribute("success", "Dobo créé avec l'id: " + id);
        }
        
        doGet(request, response);
    }
}
