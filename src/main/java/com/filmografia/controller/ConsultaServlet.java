package com.filmografia.controller;

import com.filmografia.dao.PeliculaDAO;
import com.filmografia.model.Pelicula;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet que gestiona la consulta de películas por director.
 * 
 * @author Fernando Rodriguez Caro
 */
@WebServlet("/consultar")
public class ConsultaServlet extends HttpServlet {

    private PeliculaDAO peliculaDAO = new PeliculaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Cuando entramos por la URL sin enviar datos, simplemente mostramos el formulario
        // La carpeta WEB-INF es privada, el usuario no puede entrar directamente por URL,
        // por eso usamos el dispatcher para "saltar" allí desde el servidor.
        request.getRequestDispatcher("/WEB-INF/views/consulta.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Aquí llegamos cuando el usuario pulsa el botón de enviar en el formulario
        String director = request.getParameter("director");
        HttpSession session = request.getSession();

        // Validación básica por si el campo viene vacío
        if (director == null || director.trim().isEmpty()) {
            request.setAttribute("error", "¡Eh! Debes escribir el nombre de un director.");
            request.getRequestDispatcher("/WEB-INF/views/consulta.jsp").forward(request, response);
            return;
        }

        try {
            // Llamamos al DAO para que haga el trabajo sucio de buscar en la base de datos
            List<Pelicula> peliculas = peliculaDAO.buscarPorDirector(director);

            if (peliculas.isEmpty()) {
                // Si la lista está vacía, avisamos al usuario
                request.setAttribute("error", "Lo sentimos, no hay películas de: " + director);
                request.getRequestDispatcher("/WEB-INF/views/consulta.jsp").forward(request, response);
            } else {
                // --- GESTIÓN DEL HISTORIAL (MEJORA) ---
                // Recuperamos la lista de la sesión, si no existe la creamos
                List<String> historial = (List<String>) session.getAttribute("historial");
                if (historial == null) {
                    historial = new ArrayList<>();
                }
                // Si el director no estaba ya en la lista, lo añadimos
                if (!historial.contains(director)) {
                    historial.add(director);
                }
                // Guardamos la lista actualizada en la sesión para que no se pierda al navegar
                session.setAttribute("historial", historial);

                // Mandamos los datos a la página de resultados
                request.setAttribute("director", director);
                request.setAttribute("peliculas", peliculas);
                request.getRequestDispatcher("/WEB-INF/views/resultados.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            // Si algo falla con la base de datos, lanzamos una excepción
            throw new ServletException("Error grave al consultar la base de datos", e);
        }
    }
}
