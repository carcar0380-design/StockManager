package com.stockmanager.configuracion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBaseDatos {

    private static final String URL = "jdbc:mysql://localhost:3306/stockmanager";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = System.getenv("DB_PASSWORD");

    // Establecemos la conexión con MySQL.
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}


