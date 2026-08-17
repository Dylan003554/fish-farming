package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

import services.DoboService;

/**
 * Servlet pour gérer le déplacement des poissons ayant atteint le seuil de poids.
 */
public class DeplacementServlet extends HttpServlet {
    private DoboService doboService;

    @Override
    public void init() throws ServletException {
        doboService = new DoboService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("deplacer".equals(action)) {
            int doboId = Integer.parseInt(request.getParameter("doboId"));
            
            // Déplacer les poissons ayant atteint le seuil
            String resultat = doboService.deplacerPoissonsAuSeuil(doboId);
            
            request.setAttribute("messageDeplacement", resultat);
            request.setAttribute("success", true);
            
            // Rediriger vers la page de détail du bassin
            response.sendRedirect("dobo?action=detail&id=" + doboId + "&deplacement=success");
        } else {
            response.sendRedirect("dobo");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Rediriger vers la liste des dobos
        response.sendRedirect("dobo");
    }
}
