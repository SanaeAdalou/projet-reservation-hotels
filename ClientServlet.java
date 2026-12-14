package com.gestionhotel.controller;

import java.io.IOException;
import com.gestionhotel.dao.ClientDAO;
import com.gestionhotel.model.Client;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/clients")
public class ClientServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession().getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        try {
            request.setAttribute("clients", new ClientDAO().lister());

            request.getRequestDispatcher("/clients.jsp")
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

                new ClientDAO().supprimer(
                    Integer.parseInt(request.getParameter("id"))
                );

            } else {

                Client c = new Client();

                c.setNom(request.getParameter("nom"));
                c.setPrenom(request.getParameter("prenom"));
                c.setTelephone(request.getParameter("telephone"));
                c.setEmail(request.getParameter("email"));

                new ClientDAO().ajouter(c);
            }

            response.sendRedirect("clients");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}