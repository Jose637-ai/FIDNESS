package fidness.servidor;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;



public class Servidor {
    
    

    public static void main(String[] args) {

        try {
            ServerSocket servidor = new ServerSocket(5000);

            System.out.println("Servidor FIDNESS iniciado.");

            while (true) {
                Socket cliente = servidor.accept();

                System.out.println("Cliente conectado.");

                HiloCliente hilo = new HiloCliente(cliente);
                Thread thread = new Thread(hilo);
                thread.start();
            }

        } catch (IOException e) {
            System.out.println("Error del servidor: "
                    + e.getMessage());
        }
    }
}