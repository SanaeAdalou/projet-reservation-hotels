package com.gestionhotel.controller;

import java.io.IOException;
import com.gestionhotel.dao.ChambreDAO;
import com.gestionhotel.model.Chambre;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/chambres")
public class ChambreServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession().getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        try {
            request.setAttribute("chambres",
                new ChambreDAO().lister());

            request.getRequestDispatcher("/chambres.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            if ("delete".equals(request.getParameter("action"))) {

                new ChambreDAO().supprimer(
                    Integer.parseInt(request.getParameter("id"))
                );

            } else {

                Chambre c = new Chambre();

                c.setNumero(request.getParameter("numero"));
                c.setType(request.getParameter("type"));
                c.setPrix(Double.parseDouble(request.getParameter("prix")));
                c.setCapacite(Integer.parseInt(request.getParameter("capacite")));
                c.setStatut(request.getParameter("statut"));

                new ChambreDAO().ajouter(c);
            }

            response.sendRedirect("chambres");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}