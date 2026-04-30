package com.filmografia.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet que finaliza la sesión actual y muestra el historial de consultas.
 */
@WebServlet("/finalizar")
public class FinalizarServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Mostramos la lista de directores consultados (guardada en sesión)
        request.getRequestDispatcher("/WEB-INF/views/directores-consultados.jsp").forward(request, response);
    }
}
