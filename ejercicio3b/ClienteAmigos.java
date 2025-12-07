package ejercicio3b;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class ClienteAmigos {

    public static void main(String[] args) throws IOException {

        String servidor = "localhost";
        int puerto = 5000;

        try (Socket socket = new Socket(servidor, puerto);
                DataInputStream mEntrada = new DataInputStream(socket.getInputStream());
                DataOutputStream mSalida = new DataOutputStream(socket.getOutputStream());
                Scanner sc = new Scanner(System.in);) {
            System.out.println("Conectado al servido: " + servidor + " en el puerto: " + puerto);

            boolean sigue = true;
            while (sigue) {
                // pedir y validar primer número
                int a;
                while (true) {
                    System.out.print("Introduce el primer número (entero positivo): ");
                    // lee como String para que no pete al escribir letras
                    String linea = sc.next().trim(); 
                    try {
                        a = Integer.parseInt(linea);
                        if (a <= 0) {
                            System.out.println("Error: el número debe ser entero positivo.");
                            continue;
                        }
                        break; // número válido
                    } catch (NumberFormatException e) {
                        System.out.println("Error: debes introducir un número entero.");
                    }
                }
                // pedir y validar segundo número
                int b;
                while (true) {
                    System.out.print("Introduce el primer número (entero positivo): ");
                    // lee como String para que no pete al escribir letras
                    String linea = sc.next().trim();
                    try {
                        b = Integer.parseInt(linea);
                        if (b <= 0) {
                            System.out.println("Error: el número debe ser entero positivo.");
                            continue;
                        }
                        break;
                        // número válido
                    } catch (NumberFormatException e) {
                        System.out.println("Error: debes introducir un número entero.");
                    }
                }
                // enviar al servidor
                mSalida.writeInt(a);
                mSalida.writeInt(b);

                // recibir respuesta
                String respuesta = mEntrada.readUTF();
                System.out.println("Respuesta del servidor: " + respuesta);

                // preguntar si quiere repetir
                System.out.print("¿Quieres comprobar otra pareja? (s/n): ");
                String opcion = sc.next().trim().toLowerCase();
                if (!opcion.equals("s")) {
                    sigue = false;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
