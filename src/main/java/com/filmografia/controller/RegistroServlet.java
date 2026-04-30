package com.filmografia.controller;

import com.filmografia.dao.UsuarioDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Servlet opcional para registrar nuevos administradores.
 */
@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String login = request.getParameter("login");
        String clave = request.getParameter("clave");

        try {
            boolean exito = usuarioDAO.registrar(login, clave);
            if (exito) {
                request.setAttribute("mensaje", "Usuario registrado con éxito.");
                request.getRequestDispatcher("/WEB-INF/views/login-exito.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "El nombre de usuario ya existe.");
                request.getRequestDispatcher("/WEB-INF/views/registro.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
