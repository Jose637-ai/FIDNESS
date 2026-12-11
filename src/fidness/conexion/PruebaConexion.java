package fidness.conexion;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try {
            Connection conexion = Conexion.conectar();

            System.out.println("Conexion exitosa a MySQL.");

            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error de conexion: "
                    + e.getMessage());
        }
    }
}