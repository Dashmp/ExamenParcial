package com.example.api.examenparcial.Utils;
/* Autor: Dilan Salazar
Fecha: 2025-06-12
Descripción: Clase para gestionar la conexión JDBC con la base de datos MySQL.
*/
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/ExamenParcial?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Método estático para obtener la conexión
    /**
     * Establece y retorna una conexión activa a la base de datos.
     * @return Objeto Connection de Java SQL.
     * @throws SQLException Si hay errores de conexión o credenciales.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Cargar el driver explícitamente
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el Driver de MySQL", e);
        }
    }
}