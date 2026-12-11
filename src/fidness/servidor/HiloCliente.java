package fidness.servidor;

import fidness.conexion.Conexion;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class HiloCliente implements Runnable {

    private Socket cliente;

    public HiloCliente(Socket cliente) {
        this.cliente = cliente;
    }

    @Override
    public void run() {

        try {
            DataInputStream entrada
                    = new DataInputStream(cliente.getInputStream());

            DataOutputStream salida
                    = new DataOutputStream(cliente.getOutputStream());

            String solicitud = entrada.readUTF();

            if (solicitud.equals("LOGIN")) {

                String usuario = entrada.readUTF();
                String contrasena = entrada.readUTF();

                String sql = "SELECT id_usuario FROM usuarios "
                        + "WHERE usuario = ? "
                        + "AND contrasena = SHA2(?, 256)";

                try (Connection conexion = Conexion.conectar(); PreparedStatement consulta
                        = conexion.prepareStatement(sql)) {

                    consulta.setString(1, usuario);
                    consulta.setString(2, contrasena);

                    ResultSet resultado = consulta.executeQuery();

                    if (resultado.next()) {

                        salida.writeUTF("ACCESO_CORRECTO");
                        salida.writeInt(resultado.getInt("id_usuario"));

                        System.out.println("Acceso autorizado: "
                                + usuario);
                    } else {
                        salida.writeUTF("ACCESO_DENEGADO");
                        System.out.println("Acceso denegado.");
                    }

                    resultado.close();

                } catch (SQLException e) {
                    salida.writeUTF("ERROR_BD");
                    System.out.println("Error de base de datos: "
                            + e.getMessage());
                }

            } else if (solicitud.equals("CREAR_RUTINA")) {

                int idUsuario = entrada.readInt();

                String nombreRutina = entrada.readUTF();
                String sql = "INSERT INTO rutinas (nombre, id_usuario) VALUES (?, ?)";

                try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS)) {

                    consulta.setString(1, nombreRutina);
                    consulta.setInt(2, idUsuario);

                    consulta.executeUpdate();

                    ResultSet resultado = consulta.getGeneratedKeys();

                    if (resultado.next()) {
                        salida.writeUTF("RUTINA_CREADA");
                        salida.writeInt(resultado.getInt(1));
                    } else {
                        salida.writeUTF("ERROR_RUTINA");
                    }

                    resultado.close();

                } catch (SQLException e) {
                    salida.writeUTF("ERROR_BD");
                    System.out.println("Error al crear rutina: " + e.getMessage());
                }
            } else if (solicitud.equals("AGREGAR_EJERCICIO")) {

                int idUsuario = entrada.readInt();
                int idRutina = entrada.readInt();
                String nombreEjercicio = entrada.readUTF();

                String sql = "INSERT INTO detalle_rutina (id_rutina, id_ejercicio) "
                        + "SELECT r.id_rutina, e.id_ejercicio "
                        + "FROM rutinas r, ejercicios e "
                        + "WHERE r.id_rutina = ? "
                        + "AND r.id_usuario = ? "
                        + "AND e.nombre = ?";

                try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

                    consulta.setInt(1, idRutina);
                    consulta.setInt(2, idUsuario);
                    consulta.setString(3, nombreEjercicio);

                    int filas = consulta.executeUpdate();

                    if (filas > 0) {
                        salida.writeUTF("EJERCICIO_AGREGADO");
                    } else {
                        salida.writeUTF("ERROR_EJERCICIO");
                    }

                } catch (SQLException e) {
                    salida.writeUTF("ERROR_BD");
                    System.out.println("Error al agregar ejercicio: " + e.getMessage());
                }
            } else if (solicitud.equals("CONSULTAR_RUTINAS")) {

                int idUsuario = entrada.readInt();

                String sql = "SELECT id_rutina, nombre FROM rutinas "
                        + "WHERE id_usuario = ? ORDER BY id_rutina";

                try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

                    consulta.setInt(1, idUsuario);

                    ResultSet resultado = consulta.executeQuery();

                    String rutinas = "";

                    while (resultado.next()) {

                        rutinas += resultado.getInt("id_rutina") + " - "
                                + resultado.getString("nombre") + "\n";
                    }

                    if (rutinas.isEmpty()) {
                        salida.writeUTF("No tiene rutinas guardadas.");
                    } else {
                        salida.writeUTF(rutinas);
                    }

                    resultado.close();

                } catch (SQLException e) {
                    salida.writeUTF("ERROR_BD");
                    System.out.println("Error al consultar rutinas: "
                            + e.getMessage());
                }
            } else if (solicitud.equals("CONSULTAR_EJERCICIOS")) {

                int idUsuario = entrada.readInt();
                int idRutina = entrada.readInt();

                String sql = "SELECT e.nombre FROM rutinas r "
                        + "LEFT JOIN detalle_rutina d "
                        + "ON r.id_rutina = d.id_rutina "
                        + "LEFT JOIN ejercicios e "
                        + "ON d.id_ejercicio = e.id_ejercicio "
                        + "WHERE r.id_rutina = ? "
                        + "AND r.id_usuario = ? "
                        + "ORDER BY d.id_detalle";

                try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

                    consulta.setInt(1, idRutina);
                    consulta.setInt(2, idUsuario);

                    ResultSet resultado = consulta.executeQuery();

                    String ejercicios = "";
                    boolean existeRutina = false;

                    while (resultado.next()) {

                        existeRutina = true;

                        String nombre = resultado.getString("nombre");

                        if (nombre != null) {
                            ejercicios += nombre + "\n";
                        }
                    }

                    if (!existeRutina) {

                        salida.writeUTF("RUTINA_NO_ENCONTRADA");

                    } else if (ejercicios.isEmpty()) {

                        salida.writeUTF("No hay ejercicios disponibles.");

                    } else {

                        salida.writeUTF(ejercicios);
                    }

                    resultado.close();

                } catch (SQLException e) {
                    salida.writeUTF("ERROR_BD");
                    System.out.println("Error al consultar ejercicios: "
                            + e.getMessage());
                }

            } else if (solicitud.equals("ELIMINAR_EJERCICIO")) {

                int idUsuario = entrada.readInt();
                int idRutina = entrada.readInt();
                String nombreEjercicio = entrada.readUTF();

                String sql = "DELETE FROM detalle_rutina "
                        + "WHERE id_rutina = ? "
                        + "AND id_rutina IN "
                        + "(SELECT id_rutina FROM rutinas WHERE id_usuario = ?) "
                        + "AND id_ejercicio IN "
                        + "(SELECT id_ejercicio FROM ejercicios WHERE nombre = ?) "
                        + "LIMIT 1";

                try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

                    consulta.setInt(1, idRutina);
                    consulta.setInt(2, idUsuario);
                    consulta.setString(3, nombreEjercicio);

                    int filas = consulta.executeUpdate();

                    if (filas > 0) {
                        salida.writeUTF("EJERCICIO_ELIMINADO");
                    } else {
                        salida.writeUTF("ERROR_EJERCICIO");
                    }

                } catch (SQLException e) {

                    salida.writeUTF("ERROR_BD");
                    System.out.println("Error al eliminar ejercicio: "
                            + e.getMessage());
                }
            } else {
                salida.writeUTF("SOLICITUD_INVALIDA");
            }

        } catch (IOException e) {
            System.out.println("Error del cliente: "
                    + e.getMessage());
        } finally {
            try {
                cliente.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar conexion.");
            }
        }
    }
}
