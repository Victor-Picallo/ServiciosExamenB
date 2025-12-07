package ejercicio3b;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/* 
Prepare un Servidor TCP que comprobará SI DOS NÚMEROS SON AMIGOS enviando la respuesta apropiada al cliente. 
El Cliente pedirá introducir 2 números, ambos ENTEROS Y POSITIVOS (apropiadamente filtrados) que se envían al servidor. 
Una vez mostrada la respuesta, se pedirá al usuario si desea preguntar por un nuevo par de números. 
Si la respuesta es afirmativa se repite el proceso, pero si es negativa se finaliza la aplicación. 
La lógica del servidor se encontrará en su propio método. 
El par más pequeño de números amigos es (220, 284), y son amigos porque los divisores propios de 220 son 1, 2, 4, 5, 10, 11, 20, 22, 44, 55 y 110, de los cuales la suma es 284; 
y los divisores propios de 284 son 1, 2, 4, 71 y 142, de los cuales la suma es 220 
(un divisor propio de un número es un factor positivo de ese número que no sea el propio número.
 */

public class ServerAmigos {

    public static void main(String[] args) throws IOException {

        int puerto = 5000;
        ServerSocket server = new ServerSocket(puerto);
        Scanner sc = new Scanner(System.in);

        System.out.println("Servidor inicado en el puerto: " + puerto);

        Socket cliente = server.accept();
        System.out.println("Se ha conectado el cliente");

        DataInputStream mEntrada = new DataInputStream(cliente.getInputStream());
        DataOutputStream mSalida = new DataOutputStream(cliente.getOutputStream());

        boolean sigue = true;

        try {
            while (sigue) {
                int a = mEntrada.readInt();
                int b = mEntrada.readInt();
                System.out.println("Numero: " + a + " recibido - Numero: " + b + " recibido.");

                String respuesta = respuestaAmigos(a, b);
                mSalida.writeUTF(respuesta);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        mEntrada.close();
        mSalida.close();
        cliente.close();
        server.close();
        sc.close();
    }

    private static int sumaDivisoresPropios(int n) {
        int suma = 0;
        // divisores propios: hasta n/2
        for (int i = 1; i <= n / 2; i++) { 
            if (n % i == 0) {
                suma += i;
            }
        }
        return suma;
    }

    private static boolean sonAmigos(int a, int b) {
        int sumaA = sumaDivisoresPropios(a);
        int sumaB = sumaDivisoresPropios(b);
        return sumaA == b && sumaB == a;
    }

    private static String respuestaAmigos(int a, int b) {
        if (sonAmigos(a, b)) {
            return a + " y " + b + " son numeros amigos";
        } else {
            return a + " y " + b + " NO son numeros amigos";
        }
    }

}
