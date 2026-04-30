package com.filmografia.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de utilidad para gestionar la conexión a la base de datos MySQL mediante JDBC.
 * 
 * @author Fernando Rodriguez Caro
 */
public class Conexion {
    
    // Configuración de la base de datos (según enunciado)
    private static final String URL = "jdbc:mysql://localhost:3306/cine?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = ""; // Cambiar si tienes contraseña en MySQL
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    /**
     * Este método es el corazón de la conexión. 
     * Se encarga de cargar el driver de MySQL y devolvernos un objeto "Connection"
     * que es como el cable que nos une a la base de datos para mandarle órdenes SQL.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Esta línea "despierta" al conector de MySQL para que Java sepa hablar con él
            Class.forName(DRIVER);
            // Aquí le pasamos la dirección (URL), el usuario y la clave para entrar
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            // Si el driver no está en el pom.xml, saltará este error
            throw new SQLException("Error crítico: ¡No se encuentra el Driver de MySQL en el proyecto!", e);
        }
    }
}
