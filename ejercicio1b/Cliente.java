package ejercicio1b;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {

    public static void main(String[] args) {

        String host = "localhost";
        int puerto = 5000;

        try (
                Socket socket = new Socket(host, puerto);
                PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
            ) {
                HiloCliente listener = new HiloCliente(socket);
                listener.start();
                String mensaje;
                System.out.println("CONECTADO CON EL SERVIDOR. ESCRIBE 'QUIT' PARA SALIR");
                System.out.println("Introduce el nombre de usuario: ");
                String nombreUsuario = teclado.readLine();
                //PRIMERA LINEA QUE VE EL SERVIDOR
                salida.println(nombreUsuario);

                while((mensaje = teclado.readLine()) != null) {
                    //MENSAJE ENVIADO AL SERVIDOR
                    salida.println(mensaje);
                    //SALIR DEL BUCLE
                    if(mensaje.trim().equalsIgnoreCase("quit")){
                        break;
                    }
                }

        } catch (IOException e) {
            e.printStackTrace();
            ;
        }
    }
}