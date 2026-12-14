package com.gestionhotel.controller;

import java.io.IOException;
import java.sql.Date;

import com.gestionhotel.dao.ReservationDAO;
import com.gestionhotel.model.Reservation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/reservations")
public class ReservationServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession().getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        try {
            request.setAttribute("reservations",
                new ReservationDAO().lister());

            request.getRequestDispatcher("/reservations.jsp")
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

                new ReservationDAO().supprimer(
                    Integer.parseInt(request.getParameter("id"))
                );

            } else {

                Reservation r = new Reservation();

                r.setClientId(Integer.parseInt(
                    request.getParameter("clientId")));

                r.setChambreId(Integer.parseInt(
                    request.getParameter("chambreId")));

                r.setDateDebut(Date.valueOf(
                    request.getParameter("dateDebut")));

                r.setDateFin(Date.valueOf(
                    request.getParameter("dateFin")));

                r.setStatut("CONFIRMEE");

                new ReservationDAO().ajouter(r);
            }

            response.sendRedirect("reservations");

        } catch (Exception e) {

            request.setAttribute("error", e.getMessage());

            try {
                request.setAttribute("reservations",
                    new ReservationDAO().lister());
            } catch (Exception ex) {
                throw new ServletException(ex);
            }

            request.getRequestDispatcher("/reservations.jsp")
                   .forward(request, response);
        }
    }
}