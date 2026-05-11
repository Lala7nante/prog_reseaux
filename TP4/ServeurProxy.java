// ============================================================
// ServeurProxy.java — Serveur proxy local (port 1026)
// Reçoit les requêtes des clients
// Fait les requêtes aux machines distantes (port 1027)
// Retransmet les réponses aux clients
// Compilation : javac TP4/ServeurProxy.java
// Exécution   : java TP4.ServeurProxy
// ============================================================

package TP4;

import java.net.*;
import java.io.*;

public class ServeurProxy {
    public static void main(String[] args) throws IOException {

        // Écouter sur le port 1026
        try (ServerSocket serverSocket = new ServerSocket(1026)) {
            System.out.println("Serveur Proxy démarré sur le port 1026...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connecté : "
                    + clientSocket.getInetAddress().getHostAddress());

                // Un thread par client
                new Thread(() -> gererClient(clientSocket)).start();
            }
        }
    }

    static void gererClient(Socket clientSocket) {
        try {
            BufferedReader clientReader = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
            );
            PrintStream clientOut = new PrintStream(
                clientSocket.getOutputStream()
            );

            String requete;

            // Lire les requêtes du client (format: GET <adresse_ip>)
            while ((requete = clientReader.readLine()) != null) {

                if (requete.startsWith("GET ")) {

                    // Extraire l'adresse IP de la requête
                    String adresse = requete.substring(4).trim();
                    System.out.println("Proxy: requête pour " + adresse);

                    // Faire la requête à la machine distante (port 1027)
                    String reponse = interrogerMachine(adresse);

                    // Retransmettre la réponse au client
                    clientOut.println(reponse);
                }
            }

        } catch (IOException e) {
            System.out.println("Client déconnecté.");
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.err.println("Erreur : " + e.getMessage());
            }
        }
    }

    // Interroger une machine distante sur le port 1027
    static String interrogerMachine(String adresse) {
        try {
            Socket socket = new Socket();
            socket.connect(new InetSocketAddress(adresse, 1027), 2000);

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            String message = reader.readLine();
            socket.close();

            return "ACTIVE " + adresse + " " + message;

        } catch (IOException e) {
            return "INACTIVE " + adresse;
        }
    }
}