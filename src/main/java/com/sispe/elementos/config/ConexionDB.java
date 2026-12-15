package com.sispe.elementos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestor de conexión JDBC hacia el motor de base de datos MySQL.
 * Configura las credenciales y el pool básico para la base sispe_jdbc.
 */
public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/sispe_jdbc?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&characterEncoding=UTF-8";
    private static final String USER = "root";
    private static final String PASSWORD = "misionTic2022";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    static {
        try {
            // Carga explícita del driver en entornos Servlet / Tomcat
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("Error fatal: No se encontró el driver de MySQL: " + e.getMessage());
        }
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

