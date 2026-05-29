package com.sena.inventory.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase encargada de manejar la conexion a la base de datos SQLite.
 * Utiliza el patron Singleton basico (clase estatica) para reutilizar codigo.
 */
public class DatabaseConnection {

    // Ruta de la base de datos local SQLite (se creara en la raiz del proyecto)
    private static final String URL = "jdbc:sqlite:inventory.db";

    /**
     * Metodo para obtener la conexion a la base de datos.
     * @return Connection objeto de conexion JDBC.
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Carga el driver y establece la conexion
            conn = DriverManager.getConnection(URL);
            createTableIfNotExists(conn);
        } catch (SQLException e) {
            System.out.println("Error de conexion a la base de datos: " + e.getMessage());
        }
        return conn;
    }

    /**
     * Metodo auxiliar para crear la tabla de productos si no existe al arrancar.
     */
    private static void createTableIfNotExists(Connection conn) {
        String sql = "CREATE TABLE IF NOT EXISTS products ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "name TEXT NOT NULL,"
                   + "price REAL NOT NULL,"
                   + "stock INTEGER NOT NULL"
                   + ");";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla: " + e.getMessage());
        }
    }
}
