package ejercicio1b;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class HiloCliente extends Thread {

    private Socket socket;
    private BufferedReader entrada;

    public HiloCliente(Socket s) throws IOException {
        this.socket = s;
        this.entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    @Override
    public void run() {
        try {
            String linea;
            while ((linea = entrada.readLine()) != null) {
                //MUESTRA LO QUE ENVIA EL SERVIDOR
                System.out.println(linea);
                
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}