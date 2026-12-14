package com.gestionhotel.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.gestionhotel.dao.AuthDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            AuthDAO dao = new AuthDAO();

            if (dao.connecter(email, password)) {

                request.getSession().setAttribute("user", email);

                response.sendRedirect("dashboard");

            } else {

                request.setAttribute("error", "Email ou mot de passe incorrect");
                doGet(request, response);
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}