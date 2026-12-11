package fidness.cliente;

import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class Cliente {

    private static int idUsuario;

    public static int getIdUsuario() {
        return idUsuario;
    }

    public static String iniciarSesion(String usuario,
            String contrasena) {

        try (Socket cliente = new Socket("localhost", 5000)) {

            cliente.setSoTimeout(5000);

            DataOutputStream salida
                    = new DataOutputStream(cliente.getOutputStream());

            DataInputStream entrada
                    = new DataInputStream(cliente.getInputStream());

            salida.writeUTF("LOGIN");
            salida.writeUTF(usuario);
            salida.writeUTF(contrasena);

            salida.flush();

            String respuesta = entrada.readUTF();

            idUsuario = 0;

            if (respuesta.equals("ACCESO_CORRECTO")) {
                idUsuario = entrada.readInt();
            }
            return respuesta;

        } catch (IOException e) {
            return "ERROR_CONEXION";
        }
    }

    public static int crearRutina(String nombreRutina) {

        if (idUsuario <= 0) {
            return -1;
        }

        try (Socket cliente = new Socket("localhost", 5000)) {

            cliente.setSoTimeout(5000);

            DataOutputStream salida
                    = new DataOutputStream(cliente.getOutputStream());

            DataInputStream entrada
                    = new DataInputStream(cliente.getInputStream());

            salida.writeUTF("CREAR_RUTINA");
            salida.writeInt(idUsuario);
            salida.writeUTF(nombreRutina);

            salida.flush();

            String respuesta = entrada.readUTF();

            if (respuesta.equals("RUTINA_CREADA")) {
                return entrada.readInt();
            }

            return -1;

        } catch (IOException e) {
            return -1;
        }
    }

    public static boolean agregarEjercicio(int idRutina,
            String nombreEjercicio) {

        if (idUsuario <= 0 || idRutina <= 0) {
            return false;
        }

        try (Socket cliente = new Socket("localhost", 5000)) {

            cliente.setSoTimeout(5000);

            DataOutputStream salida
                    = new DataOutputStream(cliente.getOutputStream());

            DataInputStream entrada
                    = new DataInputStream(cliente.getInputStream());

            salida.writeUTF("AGREGAR_EJERCICIO");
            salida.writeInt(idUsuario);
            salida.writeInt(idRutina);
            salida.writeUTF(nombreEjercicio);

            salida.flush();

            String respuesta = entrada.readUTF();

            return respuesta.equals("EJERCICIO_AGREGADO");

        } catch (IOException e) {
            return false;
        }
    }

    public static String consultarRutinas() {

        if (idUsuario <= 0) {
            return "Debe iniciar sesión.";
        }

        try (Socket cliente = new Socket("localhost", 5000)) {

            cliente.setSoTimeout(5000);

            DataOutputStream salida
                    = new DataOutputStream(cliente.getOutputStream());

            DataInputStream entrada
                    = new DataInputStream(cliente.getInputStream());

            salida.writeUTF("CONSULTAR_RUTINAS");
            salida.writeInt(idUsuario);

            salida.flush();

            return entrada.readUTF();

        } catch (IOException e) {
            return "ERROR_CONEXION";
        }
    }

    public static String consultarEjercicios(int idRutina) {

        if (idUsuario <= 0 || idRutina <= 0) {
            return "ERROR_RUTINA";
        }

        try (Socket cliente = new Socket("localhost", 5000)) {

            cliente.setSoTimeout(5000);

            DataOutputStream salida
                    = new DataOutputStream(cliente.getOutputStream());

            DataInputStream entrada
                    = new DataInputStream(cliente.getInputStream());

            salida.writeUTF("CONSULTAR_EJERCICIOS");
            salida.writeInt(idUsuario);
            salida.writeInt(idRutina);

            salida.flush();

            return entrada.readUTF();

        } catch (IOException e) {
            return "ERROR_CONEXION";
        }
    }
    public static boolean eliminarEjercicio(int idRutina,
        String nombreEjercicio) {

    if (idUsuario <= 0 || idRutina <= 0) {
        return false;
    }

    try (Socket cliente = new Socket("localhost", 5000)) {

        cliente.setSoTimeout(5000);

        DataOutputStream salida =
                new DataOutputStream(cliente.getOutputStream());

        DataInputStream entrada =
                new DataInputStream(cliente.getInputStream());

        salida.writeUTF("ELIMINAR_EJERCICIO");
        salida.writeInt(idUsuario);
        salida.writeInt(idRutina);
        salida.writeUTF(nombreEjercicio);

        salida.flush();

        String respuesta = entrada.readUTF();

        return respuesta.equals("EJERCICIO_ELIMINADO");

    } catch (IOException e) {
        return false;
    }
}
}
