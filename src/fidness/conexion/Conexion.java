package fidness.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection conectar() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/fidness";
        String usuario = "root";
        String contrasena = System.getenv("FIDNESS_DB_PASSWORD");

        return DriverManager.getConnection(url, usuario, contrasena);
    }
}
