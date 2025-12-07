//Clase hilo

package ejercicio1b;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

//PARA QUE SEA UN HILO TIENE QUE EXTENDER THREAD!
public class HiloServidor extends Thread {

    private BufferedReader entrada;
    private PrintWriter salida;
    private Socket socket = null;
    private List<PrintWriter> usuarios;

    public HiloServidor(Socket s, List<PrintWriter> usuarios) throws IOException {
        this.socket = s;
        this.salida = new PrintWriter(socket.getOutputStream(), true);
        this.entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.usuarios = usuarios;
        // Añadimos al nuevo usuario a la lista de usuarios
        this.usuarios.add(salida);
    }

    public void run() {
        try {
            // primera línea = nombre de usuario
            String nombre = entrada.readLine();
            System.out.println("Se ha conectado: " + nombre);
            String cadena;
            // sale si el cliente se desconecta
            while ((cadena = entrada.readLine()) != null) {
                System.out.println("SERVIDOR COMUNICANDOSE CON: " + socket);
                System.out.println("Mensaje recibido: " + cadena);

                // el cliente quiere terminar
                if (cadena.trim().equalsIgnoreCase("quit")) {
                    System.out.println("SERVIDOR DESCONECTANDOSE DE: " + socket);
                    break;
                }

                for (PrintWriter usuario : usuarios) {
                    usuario.println(nombre + ": " + cadena);
                }
            }

            salida.close();
            entrada.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}