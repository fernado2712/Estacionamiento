package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/estacionamientoDB";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Si tu XAMPP tiene contraseña, cámbiala

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println(" Error de conexión: " + e.getMessage());
        }
        return conn;
    }
}

