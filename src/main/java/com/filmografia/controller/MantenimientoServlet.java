package com.filmografia.controller;

import com.filmografia.dao.PeliculaDAO;
import com.filmografia.model.Pelicula;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;

/**
 * Servlet que gestiona el mantenimiento (CRUD) de películas.
 * 
 * @author Fernando Rodriguez Caro
 */
@WebServlet("/mantenimiento")
public class MantenimientoServlet extends HttpServlet {

    private PeliculaDAO peliculaDAO = new PeliculaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        if (request.getSession().getAttribute("usuarioLogado") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        try {
            switch (accion) {
                case "listar":
                    request.setAttribute("peliculas", peliculaDAO.listarTodas());
                    request.getRequestDispatcher("/WEB-INF/views/mantenimiento.jsp").forward(request, response);
                    break;
                case "eliminar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    peliculaDAO.eliminar(id);
                    response.sendRedirect(request.getContextPath() + "/mantenimiento");
                    break;
                case "nueva":
                    request.setAttribute("titulo", "Nueva Película");
                    request.getRequestDispatcher("/WEB-INF/views/formulario-pelicula.jsp").forward(request, response);
                    break;
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String director = request.getParameter("director");
        String titulo = request.getParameter("titulo");
        String fechaStr = request.getParameter("fecha");

        try {
            Pelicula p = new Pelicula(director, titulo, LocalDateTime.parse(fechaStr));
            peliculaDAO.insertar(p);
            response.sendRedirect(request.getContextPath() + "/mantenimiento");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
