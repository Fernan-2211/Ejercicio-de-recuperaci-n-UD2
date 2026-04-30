package com.filmografia.dao;

import com.filmografia.model.Usuario;
import com.filmografia.util.Conexion;
import java.sql.*;

/**
 * DAO para la gestión de usuarios administradores.
 * 
 * @author Fernando Rodriguez Caro
 */
public class UsuarioDAO {

    /**
     * Este método comprueba si existe un usuario con ese nombre y clave.
     * Si lo encuentra, nos devuelve el objeto Usuario con sus datos.
     */
    public Usuario validar(String login, String clave) throws SQLException {
        // Buscamos en la tabla usuario donde el login y la clave coincidan exactamente
        String sql = "SELECT * FROM usuario WHERE login = ? AND clave = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Ponemos los valores reales en los "?" por orden
            ps.setString(1, login);
            ps.setString(2, clave);
            
            try (ResultSet rs = ps.executeQuery()) {
                // Si hay un resultado (rs.next() es verdadero), es que el login es correcto
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setLogin(rs.getString("login"));
                    u.setClave(rs.getString("clave"));
                    return u; // Devolvemos el usuario logueado
                }
            }
        }
        return null; // Si no lo encuentra, devolvemos null (login fallido)
    }

    /**
     * Registra un nuevo administrador.
     */
    public boolean registrar(String login, String clave) throws SQLException {
        String sql = "INSERT INTO usuario (login, clave) VALUES (?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, clave);
            return ps.executeUpdate() > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            return false; // El login ya existe
        }
    }
}
