package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import DAO.PoissonDAO;
import Model.Poisson;
import services.PoissonService;

/**
 * Servlet pour gérer les Poissons.
 */
public class PoissonServlet extends HttpServlet {
    private PoissonDAO poissonDAO;
    private PoissonService poissonService;

    @Override
    public void init() throws ServletException {
        poissonDAO = new PoissonDAO();
        poissonService = new PoissonService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("prets".equals(action)) {
            // Afficher les poissons prêts pour la vente
            List<Poisson> poissonsPrets = poissonService.getPoissonsPretsPourVente();
            request.setAttribute("poissons", poissonsPrets);
            request.setAttribute("titre", "Poissons prêts pour la vente");
        } else {
            // Afficher tous les poissons
            List<Poisson> poissons = poissonDAO.getAll();
            request.setAttribute("poissons", poissons);
            request.setAttribute("titre", "Tous les poissons");
        }
        
        request.getRequestDispatcher("/view/poisson-list.jsp").forward(request, response);
    }
}
