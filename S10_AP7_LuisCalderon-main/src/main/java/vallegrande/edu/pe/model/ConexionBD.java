package vallegrande.edu.pe.model;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    public static Connection getConexion() {
        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3307/agromercado";
            String usuario = "root";
            String password = "123456";

            con = DriverManager.getConnection(url, usuario, password);

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }

        return con;
    }
}