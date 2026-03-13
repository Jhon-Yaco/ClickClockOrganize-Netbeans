package com.mycompany.clickclockorganize;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDAO {

    // --- DATOS DE LA CONEXIÓN ---
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/clickclock_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASS = "";

    /**
     * Devuelve una conexión activa a la base de datos.
     * Lanza SQLException si falla la conexión (así el DAO/servlets pueden manejarlo).
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException("Driver MySQL no encontrado", ex);
        }
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
    }
}