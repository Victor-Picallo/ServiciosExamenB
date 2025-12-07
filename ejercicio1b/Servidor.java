// *
// Crear un servidor multihilo para implementar un chat SIN INTERFAZ GRÁFICA,
// donde los mensajes se mostrarán directamente en consola. El servidor
// proporcionará un hilo para atender a cada uno de los clientes que se
// identificaran mediante un nombre de usuario. Ante la imposibilidad de probar
// dos clientes contra su propio servidor en modo local, el programa cliente
// TAMBIÉN proporcionará un hilo para chatear con el servidor, de modo que podrá
// correr cuantas veces desee el programa cliente. */

package ejercicio1b;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Servidor {

   public static List<PrintWriter> usuarios = new ArrayList<>();

   public static void IniciarServer() {
      int puerto = 5000;
      
      try (ServerSocket server = new ServerSocket(puerto)) {
         System.out.println("Servidor iniciado en el puerto: " + puerto);

         while (true) {
            Socket socket = server.accept();
            System.out.println("Cliente conectado");
            HiloServidor hilo = new HiloServidor(socket, usuarios);
            hilo.start();
         }

      } catch (IOException e) {
         e.printStackTrace();
      }

   }

   public static void main(String[] args) {
      IniciarServer();
   }
}