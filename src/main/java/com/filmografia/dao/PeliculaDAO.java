package com.filmografia.dao;

import com.filmografia.model.Pelicula;
import com.filmografia.util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la gestión de películas en la base de datos.
 * 
 * @author Fernando Rodriguez Caro
 */
public class PeliculaDAO {

    /**
     * Busca películas por el nombre del director.
     * Recibe un texto (String) y nos devuelve una lista de objetos Pelicula.
     */
    public List<Pelicula> buscarPorDirector(String director) throws SQLException {
        List<Pelicula> lista = new ArrayList<>();
        // El "?" es un hueco que rellenaremos después por seguridad (evita hackeos)
        String sql = "SELECT * FROM pelicula WHERE director LIKE ?";
        
        // Abrimos la conexión automáticamente usando el "try-with-resources"
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Rellenamos el "?" con el nombre del director rodeado de % para buscar coincidencias
            ps.setString(1, "%" + director + "%");
            
            // Ejecutamos la consulta y recibimos los datos en un "ResultSet" (una tabla virtual)
            try (ResultSet resultSet = ps.executeQuery()) {
                // Vamos fila por fila sacando la información
                while (resultSet.next()) {
                    Pelicula p = new Pelicula();
                    p.setId(resultSet.getInt("id"));
                    p.setDirector(resultSet.getString("director"));
                    p.setTitulo(resultSet.getString("titulo"));
                    // Convertimos la fecha de la base de datos al formato moderno de Java
                    p.setFecha(resultSet.getTimestamp("fecha").toLocalDateTime());
                    lista.add(p); // Añadimos la peli a nuestra lista
                }
            }
        }
        return lista;
    }

    /**
     * Obtiene todas las películas.
     */
    public List<Pelicula> listarTodas() throws SQLException {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM pelicula";
        
        try (Connection conn = Conexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                Pelicula p = new Pelicula();
                p.setId(rs.getInt("id"));
                p.setDirector(rs.getString("director"));
                p.setTitulo(rs.getString("titulo"));
                p.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                lista.add(p);
            }
        }
        return lista;
    }

    /**
     * Inserta una nueva película.
     */
    public void insertar(Pelicula p) throws SQLException {
        String sql = "INSERT INTO pelicula (director, titulo, fecha) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getDirector());
            ps.setString(2, p.getTitulo());
            ps.setTimestamp(3, Timestamp.valueOf(p.getFecha()));
            ps.executeUpdate();
        }
    }

    /**
     * Elimina una película por ID.
     */
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pelicula WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
