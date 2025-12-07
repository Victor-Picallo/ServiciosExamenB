package ejercicio4b;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class ServerCasa {

    public static void main(String[] args) throws IOException {

        int puerto = 5000;

        ServerSocket server = new ServerSocket(puerto);
        Scanner sc = new Scanner(System.in);

        System.out.println("Servidor iniciado en el puerto: " + puerto);

        Socket cliente = server.accept();
        System.out.println("Se ha conectado el cliente");

        ObjectInputStream oEntrada = new ObjectInputStream(cliente.getInputStream());
        DataOutputStream dSalida = new DataOutputStream(cliente.getOutputStream());

        try {
            @SuppressWarnings("unchecked")
            ArrayList<Casa> casas = (ArrayList<Casa>) oEntrada.readObject();

            int totalCasas = casas.size();

            for (Casa c : casas) {
                String valor = valorarCasa(c);
                dSalida.writeUTF(valor);
            }

            dSalida.writeUTF("Total de casas valoradas: " + totalCasas);

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        oEntrada.close();
        dSalida.close();
        cliente.close();
        server.close();
        sc.close();
    }

    private static String valorarCasa(Casa c) {
        int habitaciones = c.getnHabitaciones();
        int banos = c.getnBanos();
        boolean trastero = c.istTrastero();

        int precio = 75 * habitaciones + 50 * banos;
        if (trastero) {
            precio += 100;
        }

        String txtTrastero;
        if (trastero) {
            txtTrastero = "con trastero";
        } else {
            txtTrastero = "sin trastero";
        }

        return "El alquiler de la casa con " +
                habitaciones + " habitaciones, " +
                banos + " baño(s) y " + txtTrastero +
                " vale: " + precio + " EUR";
    }

}
